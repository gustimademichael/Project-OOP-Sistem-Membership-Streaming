package com.mycompany.sistemmembershipstreaming.model;

public class MemberPremium extends AkunMember implements FasilitasEksklusif {
    private static final long serialVersionUID = 2L;
    public static final double BIAYA_ULTRA_HD = 30000;

    public MemberPremium(String namaPengguna, MetodePembayaran metodePembayaran) throws PaketStreamingException {
        super(namaPengguna, HARGA_DASAR_STANDAR, metodePembayaran);
    }

    @Override
    public double hitungBiayaBulanan() {
        return hargaDasar + BIAYA_ULTRA_HD;
    }

    @Override
    public int getLevelAkses() {
        return 2;
    }

    @Override
    public int getBatasProfil() {
        return 4;
    }

    @Override
    public String getDeskripsiFasilitas() {
        return "Streaming Ultra HD 4K & Multi-Device";
    }

    @Override
    public double hitungBonusPoin() {
        return hargaDasar * 0.05;
    }
}
