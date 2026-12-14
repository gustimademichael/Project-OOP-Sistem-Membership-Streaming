package com.mycompany.sistemmembershipstreaming.service;

import com.mycompany.sistemmembershipstreaming.model.AkunMember;
import com.mycompany.sistemmembershipstreaming.model.FasilitasEksklusif;
import com.mycompany.sistemmembershipstreaming.model.KontenStreaming;
import com.mycompany.sistemmembershipstreaming.model.ProfilPengguna;
import java.util.Map;

public class PembuatFaktur {

    public static String buatFaktur(AkunMember member) {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Faktur Bulanan ---\n");
        sb.append("Nama Pengguna   : ").append(member.getNamaPengguna()).append("\n");
        sb.append("Tipe Paket      : ").append(member.getClass().getSimpleName()).append("\n");
        sb.append("Metode Bayar    : ").append(member.getMetodePembayaran().getDetailPembayaran()).append("\n");
        sb.append("Total Tagihan   : ").append(FormatTeks.formatRupiah(member.hitungBiayaBulanan())).append("\n");

        sb.append("Daftar Profil   : ");
        for (ProfilPengguna p : member.getDaftarProfil()) {
            sb.append("[").append(p.getInfoProfil()).append("] ");
        }
        sb.append("(").append(member.getDaftarProfil().size()).append("/").append(member.getBatasProfil()).append(")\n");

        sb.append("Daftar Tontonan : ");
        if (member.getDaftarTontonan().isEmpty()) {
            sb.append("Belum ada konten.");
        } else {
            for (KontenStreaming k : member.getDaftarTontonan()) {
                sb.append("<").append(k.getInfoKonten()).append("> ");
            }
        }
        sb.append("\n");

        if (!member.getPengaturanFitur().isEmpty()) {
            sb.append("Pengaturan Fitur: ");
            for (Map.Entry<String, Boolean> fitur : member.getPengaturanFitur().entrySet()) {
                sb.append("[").append(fitur.getKey()).append(": ").append(fitur.getValue() ? "AKTIF" : "NONAKTIF").append("] ");
            }
            sb.append("\n");
        }

        if (member instanceof FasilitasEksklusif) {
            FasilitasEksklusif eksklusif = (FasilitasEksklusif) member;
            sb.append("Fasilitas       : ").append(eksklusif.getDeskripsiFasilitas()).append("\n");
            sb.append("Bonus Poin      : ").append(FormatTeks.formatPoin(eksklusif.hitungBonusPoin())).append(" poin\n");
        }
        sb.append("----------------------");
        return sb.toString();
    }

    public static String buatRingkasanLimaMember(AkunMember[] terbaru) {
        StringBuilder sb = new StringBuilder("=== 5 MEMBER TERBARU ===\n");
        boolean adaData = false;
        for (int i = 0; i < terbaru.length; i++) {
            if (terbaru[i] != null) {
                adaData = true;
                sb.append(i + 1).append(". ").append(terbaru[i].getNamaPengguna())
                        .append(" | ").append(terbaru[i].getClass().getSimpleName())
                        .append(" | ").append(FormatTeks.formatRupiah(terbaru[i].hitungBiayaBulanan()))
                        .append("\n");
            }
        }
        if (!adaData) {
            sb.append("Belum ada data member yang terdaftar.\n");
        }
        return sb.toString();
    }

    public static String buatStrukPendaftaran(AkunMember member) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== STRUK PENDAFTARAN MEMBER =====\n");
        sb.append("Nama Member : ").append(member.getNamaPengguna()).append("\n");
        sb.append("Paket       : ").append(member.getClass().getSimpleName()).append("\n");
        sb.append("Tagihan     : ").append(FormatTeks.formatRupiah(member.hitungBiayaBulanan())).append("\n");
        sb.append("Status      : Berhasil dicatat di sistem.\n");
        sb.append("====================================");
        return sb.toString();
    }
}
