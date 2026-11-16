package com.mycompany.sistemmembershipstreaming;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class AkunMember implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String namaPengguna;
    protected double hargaDasar;
    protected MetodePembayaran metodePembayaran;
    protected List<KontenStreaming> daftarTontonan;
    protected List<ProfilPengguna> daftarProfil;

    public AkunMember(String namaPengguna, double hargaDasar, MetodePembayaran metodePembayaran) throws PaketStreamingException {
        if (hargaDasar < 0) {
            throw new PaketStreamingException("Harga dasar paket tidak boleh bernilai negatif!");
        }
        this.namaPengguna = namaPengguna;
        this.hargaDasar = hargaDasar;
        this.metodePembayaran = metodePembayaran;
        this.daftarTontonan = new ArrayList<>();
        this.daftarProfil = new ArrayList<>();
        tambahProfilUtama();
    }

    private void tambahProfilUtama() {
        this.daftarProfil.add(new ProfilPengguna(this.namaPengguna + " (Utama)", false));
    }

    public void tambahProfilTambahan(String namaProfil, boolean modeAnak) {
        this.daftarProfil.add(new ProfilPengguna(namaProfil, modeAnak));
    }

    public void tambahKeDaftarTontonan(KontenStreaming konten) {
        this.daftarTontonan.add(konten);
    }

    public abstract double hitungBiayaBulanan();

    public void perbaruiFitur(String namaFitur) {
        System.out.println("Sistem: Fitur '" + namaFitur + "' telah diperbarui untuk " + namaPengguna + ".");
    }

    public void perbaruiFitur(String namaFitur, boolean statusAkses) {
        String status = statusAkses ? "DIAKTIFKAN" : "DINONAKTIFKAN";
        System.out.println("Sistem: Fitur '" + namaFitur + "' telah " + status + " untuk " + namaPengguna + ".");
    }

    public String getNamaPengguna() {
        return namaPengguna;
    }

    public MetodePembayaran getMetodePembayaran() {
        return metodePembayaran;
    }

    public List<KontenStreaming> getDaftarTontonan() {
        return daftarTontonan;
    }

    public List<ProfilPengguna> getDaftarProfil() {
        return daftarProfil;
    }
}