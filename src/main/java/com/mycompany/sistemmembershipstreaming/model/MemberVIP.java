package com.mycompany.sistemmembershipstreaming.model;

public class MemberVIP extends AkunMember implements FasilitasEksklusif {
    private static final long serialVersionUID = 2L;
    public static final double BIAYA_VIP = 70000;

    public MemberVIP(String namaPengguna, MetodePembayaran metodePembayaran) throws PaketStreamingException {
        super(namaPengguna, HARGA_DASAR_STANDAR, metodePembayaran);
    }

    @Override
    public double hitungBiayaBulanan() {
        return hargaDasar + BIAYA_VIP;
    }

    @Override
    public int getLevelAkses() {
        return 3;
    }

    @Override
    public int getBatasProfil() {
        return 5;
    }

    @Override
    public String getDeskripsiFasilitas() {
        return "Bebas Iklan, Akses Konten Eksklusif, Download Tanpa Batas";
    }

    @Override
    public double hitungBonusPoin() {
        return hargaDasar * 0.10;
    }
}
