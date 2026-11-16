package com.mycompany.sistemmembershipstreaming;
import java.io.FileWriter;
import java.io.IOException;

public class TransaksiLangganan {

    public static void prosesPendaftaran(AkunMember member) {
        System.out.println("\n===== STRUK PENDAFTARAN MEMBER =====");
        System.out.println("Nama Member : " + member.getNamaPengguna());
        System.out.println("Paket       : " + member.getClass().getSimpleName());
        System.out.println("Tagihan     : Rp" + member.hitungBiayaBulanan());
        System.out.println("Status      : Berhasil dicatat di sistem.");
        System.out.println("====================================");

        String catatan = "Pendaftaran Member: " + member.getNamaPengguna()
                + " | Paket: " + member.getClass().getSimpleName()
                + " | Tagihan: Rp" + member.hitungBiayaBulanan() + "\n";
        tulisLogKeFile(catatan);
    }

    public static void catatPerubahanFitur(AkunMember member, String keteranganFitur) {
        String catatan = "Update Fitur: " + member.getNamaPengguna()
                + " | Keterangan: " + keteranganFitur + "\n";
        tulisLogKeFile(catatan);
    }

    private static void tulisLogKeFile(String log) {
        try {
            FileWriter pipaTulis = new FileWriter("log_streaming.txt", true);
            pipaTulis.write(log);
            pipaTulis.close();
        } catch (IOException e) {
            System.out.println("Peringatan: Gagal menulis log transaksi ke file. " + e.getMessage());
        }
    }
}