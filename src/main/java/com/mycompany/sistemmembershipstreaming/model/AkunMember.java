package com.mycompany.sistemmembershipstreaming.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public abstract class AkunMember implements Serializable {
    private static final long serialVersionUID = 3L;
    public static final double HARGA_DASAR_STANDAR = 50000;

    protected String namaPengguna;
    protected double hargaDasar;
    protected MetodePembayaran metodePembayaran;
    protected List<KontenStreaming> daftarTontonan;
    protected List<ProfilPengguna> daftarProfil;
    protected HashMap<String, Boolean> pengaturanFitur;

    public AkunMember(String namaPengguna, double hargaDasar, MetodePembayaran metodePembayaran) throws PaketStreamingException {
        if (namaPengguna == null || namaPengguna.trim().isEmpty()) {
            throw new PaketStreamingException("Nama pengguna tidak boleh kosong!");
        }
        String namaBersih = namaPengguna.trim();
        if (namaBersih.length() < 3) {
            throw new PaketStreamingException("Nama pengguna minimal harus terdiri dari 3 karakter!");
        }
        if (!namaBersih.matches("[a-zA-Z0-9_ ]+")) {
            throw new PaketStreamingException("Nama pengguna hanya boleh berisi huruf, angka, spasi, atau underscore!");
        }
        if (hargaDasar < 0) {
            throw new PaketStreamingException("Harga dasar paket tidak boleh bernilai negatif!");
        }
        if (metodePembayaran == null) {
            throw new PaketStreamingException("Metode pembayaran wajib diisi!");
        }
        this.namaPengguna = namaBersih;
        this.hargaDasar = hargaDasar;
        this.metodePembayaran = metodePembayaran;
        this.daftarTontonan = new ArrayList<>();
        this.daftarProfil = new ArrayList<>();
        this.pengaturanFitur = new LinkedHashMap<>();
        tambahProfilUtama();
    }

    private void tambahProfilUtama() {
        this.daftarProfil.add(new ProfilPengguna(this.namaPengguna + " (Utama)", false));
    }

    public void tambahProfilTambahan(String namaProfil, boolean modeAnak) throws PaketStreamingException {
        if (namaProfil == null || namaProfil.trim().isEmpty()) {
            throw new PaketStreamingException("Nama profil tidak boleh kosong!");
        }
        if (daftarProfil.size() >= getBatasProfil()) {
            throw new PaketStreamingException("Paket " + getClass().getSimpleName() + " hanya mendukung maksimal " + getBatasProfil() + " profil!");
        }
        this.daftarProfil.add(new ProfilPengguna(namaProfil.trim(), modeAnak));
    }

    public void tontonKonten(KontenStreaming konten) throws PaketStreamingException {
        if (konten == null) {
            throw new PaketStreamingException("Konten yang dipilih tidak valid!");
        }
        if (getLevelAkses() < konten.getLevelMinimum()) {
            throw new PaketStreamingException("Konten '" + konten.getJudul() + "' membutuhkan paket minimal "
                    + konten.getLabelLevelMinimum() + ". Paket " + getClass().getSimpleName() + " belum mencukupi!");
        }
        this.daftarTontonan.add(konten);
    }

    public abstract double hitungBiayaBulanan();

    public abstract int getLevelAkses();

    public abstract int getBatasProfil();

    public String perbaruiFitur(String namaFitur) throws PaketStreamingException {
        validasiNamaFitur(namaFitur);
        pengaturanFitur.put(namaFitur.trim(), true);
        return "Fitur '" + namaFitur.trim() + "' telah diperbarui dan diaktifkan untuk " + namaPengguna + ".";
    }

    public String perbaruiFitur(String namaFitur, boolean statusAkses) throws PaketStreamingException {
        validasiNamaFitur(namaFitur);
        pengaturanFitur.put(namaFitur.trim(), statusAkses);
        String status = statusAkses ? "DIAKTIFKAN" : "DINONAKTIFKAN";
        return "Fitur '" + namaFitur.trim() + "' telah " + status + " untuk " + namaPengguna + ".";
    }

    private void validasiNamaFitur(String namaFitur) throws PaketStreamingException {
        if (namaFitur == null || namaFitur.trim().isEmpty()) {
            throw new PaketStreamingException("Nama fitur tidak boleh kosong!");
        }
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

    public Map<String, Boolean> getPengaturanFitur() {
        return pengaturanFitur;
    }
}
