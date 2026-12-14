package com.mycompany.sistemmembershipstreaming.controller;

import com.mycompany.sistemmembershipstreaming.model.AkunMember;
import com.mycompany.sistemmembershipstreaming.model.KontenStreaming;
import com.mycompany.sistemmembershipstreaming.model.LayananStreaming;
import com.mycompany.sistemmembershipstreaming.model.MetodePembayaran;
import com.mycompany.sistemmembershipstreaming.model.PaketStreamingException;
import com.mycompany.sistemmembershipstreaming.service.FabrikMember;
import com.mycompany.sistemmembershipstreaming.service.FormatTeks;
import com.mycompany.sistemmembershipstreaming.service.LogAktivitas;
import com.mycompany.sistemmembershipstreaming.service.PembuatFaktur;
import com.mycompany.sistemmembershipstreaming.service.PenyimpananData;
import com.mycompany.sistemmembershipstreaming.view.MainView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MembershipController {
    private final LayananStreaming layanan;
    private final MainView view;
    private final PenyimpananData penyimpanan;
    private final LogAktivitas log;

    public MembershipController(LayananStreaming layanan, MainView view, PenyimpananData penyimpanan, LogAktivitas log) {
        this.layanan = layanan;
        this.view = view;
        this.penyimpanan = penyimpanan;
        this.log = log;
    }

    public void mulai() {
        layanan.isiKatalogBawaan();
        String statusAwal = muatData();

        List<String> infoKonten = new ArrayList<>();
        for (KontenStreaming konten : layanan.getKatalogKonten()) {
            infoKonten.add(konten.getInfoKontenLengkap());
        }
        view.isiKatalog(infoKonten);
        perbaruiHargaPaket();
        view.setStatus(statusAwal);

        pasangAksi();
    }

    private void pasangAksi() {
        view.setOnDaftar(this::prosesDaftar);
        view.setOnResetForm(this::prosesResetForm);
        view.setOnTipeMemberBerubah(this::perbaruiHargaPaket);
        view.setOnTonton(this::prosesTonton);
        view.setOnUpdateFitur(this::prosesUpdateFitur);
        view.setOnCari(this::prosesCari);
        view.setOnTampilSemua(this::prosesTampilSemua);
        view.setOnLimaTerbaru(this::prosesLimaTerbaru);
        view.setOnBacaLog(this::prosesBacaLog);
        view.setOnSimpan(this::prosesSimpan);
        view.setOnTutupJendela(this::prosesTutup);
    }

    private String muatData() {
        try {
            penyimpanan.muat(layanan);
            return "Status: Siap. Data dimuat dari penyimpanan (" + layanan.getDaftarPengguna().size() + " member).";
        } catch (IOException | ClassNotFoundException e) {
            return "Status: Gagal memuat '" + penyimpanan.getNamaFile() + "' (" + e.getMessage()
                    + "). Hapus file tersebut jika berasal dari versi lama.";
        }
    }

    private boolean simpanData() {
        try {
            penyimpanan.simpan(layanan);
            return true;
        } catch (IOException e) {
            view.tampilkanError("Penyimpanan Gagal", "Gagal menyimpan data: " + e.getMessage());
            return false;
        }
    }

    private void periksaLog(boolean berhasil) {
        if (!berhasil) {
            view.tampilkanPeringatan("Log Gagal", "Gagal menulis log aktivitas ke file '" + log.getNamaFile() + "'.");
        }
    }

    private void perbaruiHargaPaket() {
        double harga = FabrikMember.hargaPaket(view.getTipeMember());
        view.setHargaPaket(FormatTeks.formatRupiah(harga) + " / bulan");
    }

    private void prosesDaftar() {
        try {
            String nama = view.getNama();
            String metodeStr = view.getMetodeBayar();
            String nomorStr = view.getNomorBayar();

            if (nama.isEmpty() || metodeStr == null || nomorStr.isEmpty()) {
                throw new PaketStreamingException("Semua kolom wajib diisi (Nama, Metode Bayar, dan Nomor Akun)!");
            }
            if (layanan.cekNamaTerdaftar(nama)) {
                throw new PaketStreamingException("Nama pengguna '" + nama + "' sudah terdaftar dalam sistem!");
            }

            MetodePembayaran metode = new MetodePembayaran(metodeStr, nomorStr);
            AkunMember memberBaru = FabrikMember.buat(view.getTipeMember(), nama, metode);

            if (view.isProfilKeduaDipilih()) {
                memberBaru.tambahProfilTambahan(view.getNamaProfilKedua(), view.isModeAnak());
            }

            layanan.tambahMember(memberBaru);
            periksaLog(log.catatPendaftaran(memberBaru));

            view.tampilkanHasil(PembuatFaktur.buatFaktur(memberBaru));
            view.setStatus("Status: Member '" + nama + "' berhasil didaftarkan.");
            view.tampilkanInfo("Registrasi Berhasil", "Member '" + nama + "' (" + memberBaru.getClass().getSimpleName()
                    + ") berhasil didaftarkan dan dicatat ke log!");
            view.resetFormRegistrasi();
            perbaruiHargaPaket();
        } catch (PaketStreamingException ex) {
            view.tampilkanPeringatan("Validasi Input Gagal", ex.getMessage());
            view.setStatus("Status: Gagal mendaftarkan member - " + ex.getMessage());
        }
    }

    private void prosesResetForm() {
        if (view.tampilkanKonfirmasi("Konfirmasi Reset", "Apakah Anda yakin ingin mengosongkan seluruh kolom input?")) {
            view.resetFormRegistrasi();
            perbaruiHargaPaket();
            view.setStatus("Status: Form input telah direset.");
        }
    }

    private void prosesTonton() {
        try {
            String namaPenonton = view.getNamaPenonton();
            int indeksKonten = view.getIndeksKonten();

            if (namaPenonton.isEmpty() || indeksKonten < 0) {
                throw new PaketStreamingException("Nama member dan konten yang ditonton wajib diisi!");
            }

            AkunMember penonton = layanan.cariMember(namaPenonton);
            if (penonton == null) {
                throw new PaketStreamingException("Member dengan nama '" + namaPenonton + "' tidak ditemukan!");
            }

            KontenStreaming konten = layanan.getKatalogKonten().get(indeksKonten);
            penonton.tontonKonten(konten);
            periksaLog(log.catatTontonan(penonton, konten));

            view.tampilkanHasil(PembuatFaktur.buatFaktur(penonton));
            view.setStatus("Status: " + namaPenonton + " menonton " + konten.getJudul() + ".");
            view.tampilkanInfo("Tontonan Dicatat", namaPenonton + " sekarang menonton " + konten.getInfoKonten() + ".");
            view.resetFormTonton();
        } catch (PaketStreamingException ex) {
            view.tampilkanPeringatan("Akses Konten Ditolak", ex.getMessage());
            view.setStatus("Status: " + ex.getMessage());
        }
    }

    private void prosesUpdateFitur() {
        try {
            String targetNama = view.getTargetMember();
            String namaFitur = view.getNamaFitur();

            if (targetNama.isEmpty() || namaFitur.isEmpty()) {
                throw new PaketStreamingException("Nama Target Member dan Nama Fitur tidak boleh kosong!");
            }

            AkunMember targetMember = layanan.cariMember(targetNama);
            if (targetMember == null) {
                throw new PaketStreamingException("Member dengan nama '" + targetNama + "' tidak ditemukan!");
            }

            String infoStatus;
            if (view.isStatusSpesifik()) {
                boolean aktif = view.isFiturAktif();
                targetMember.perbaruiFitur(namaFitur, aktif);
                infoStatus = namaFitur + " (" + (aktif ? "DIAKTIFKAN" : "DINONAKTIFKAN") + ")";
            } else {
                targetMember.perbaruiFitur(namaFitur);
                infoStatus = namaFitur + " (DIPERBARUI)";
            }

            periksaLog(log.catatPerubahanFitur(targetMember, infoStatus));
            view.tampilkanHasil("PEMBARUAN FITUR BERHASIL\n----------------------------------\n"
                    + "Member : " + targetMember.getNamaPengguna() + "\n"
                    + "Fitur  : " + infoStatus + "\n"
                    + "Status : Tercatat di " + log.getNamaFile());
            view.setStatus("Status: Fitur '" + namaFitur + "' berhasil diperbarui untuk " + targetNama + ".");
            view.tampilkanInfo("Pembaruan Fitur Sukses", "Fitur '" + infoStatus + "' berhasil diterapkan pada akun " + targetNama + ".");
            view.resetFormFitur();
        } catch (PaketStreamingException ex) {
            view.tampilkanPeringatan("Validasi Pembaruan Gagal", ex.getMessage());
        }
    }

    private void prosesCari() {
        try {
            String kataKunci = view.getKataKunci();
            if (kataKunci.isEmpty()) {
                throw new PaketStreamingException("Masukkan nama pengguna pada kolom pencarian terlebih dahulu!");
            }

            AkunMember hasil = layanan.cariMember(kataKunci);
            if (hasil == null) {
                throw new PaketStreamingException("Member dengan nama '" + kataKunci + "' tidak ditemukan dalam sistem!");
            }

            view.tampilkanHasil(PembuatFaktur.buatFaktur(hasil));
            view.setStatus("Status: Member '" + kataKunci + "' ditemukan.");
        } catch (PaketStreamingException ex) {
            view.tampilkanPeringatan("Pencarian Tidak Ditemukan", ex.getMessage());
            view.setStatus("Status: Pencarian gagal.");
        }
    }

    private void prosesTampilSemua() {
        if (layanan.getDaftarPengguna().isEmpty()) {
            view.tampilkanHasil("Belum ada data member yang terdaftar.");
            view.tampilkanInfo("Data Kosong", "Saat ini belum ada member yang terdaftar di sistem.");
            return;
        }
        StringBuilder semuaFaktur = new StringBuilder();
        for (AkunMember member : layanan.getDaftarPengguna()) {
            semuaFaktur.append(PembuatFaktur.buatFaktur(member)).append("\n\n");
        }
        view.tampilkanHasil(semuaFaktur.toString());
        view.setStatus("Status: Menampilkan total " + layanan.getDaftarPengguna().size() + " tagihan member.");
    }

    private void prosesLimaTerbaru() {
        view.tampilkanHasil(PembuatFaktur.buatRingkasanLimaMember(layanan.getLimaMemberTerbaru()));
        view.setStatus("Status: Menampilkan 5 member terbaru.");
    }

    private void prosesBacaLog() {
        view.tampilkanHasil("--- RIWAYAT LOG AKTIVITAS (" + log.getNamaFile() + ") ---\n\n" + log.bacaIsiLog());
        view.setStatus("Status: Berhasil membaca file " + log.getNamaFile() + ".");
    }

    private void prosesSimpan() {
        if (simpanData()) {
            view.setStatus("Status: Seluruh data berhasil disimpan ke " + penyimpanan.getNamaFile() + ".");
            view.tampilkanInfo("Penyimpanan Berhasil", "Seluruh objek data member berhasil diserialisasi ke file '" + penyimpanan.getNamaFile() + "'.");
        }
    }

    private void prosesTutup() {
        if (view.tampilkanKonfirmasi("Simpan & Keluar Aplikasi", "Simpan seluruh perubahan data member ke file sebelum menutup aplikasi?")) {
            if (simpanData()) {
                view.tutup();
            }
        }
    }
}
