package com.mycompany.sistemmembershipstreaming;

public class MemberVIP extends AkunMember implements FasilitasEksklusif {
    private double biayaVIP;

    public MemberVIP(String namaPengguna, double hargaDasar, double biayaVIP) {
        super(namaPengguna, hargaDasar);
        this.biayaVIP = biayaVIP;
    }

    @Override
    public double hitungBiayaBulanan() {
        return hargaDasar + biayaVIP;
    }

    @Override
    public void cetakFasilitasEksklusif() {
        System.out.println("Fasilitas  : Bebas Iklan, Akses Konten Eksklusif, Download Tanpa Batas");
    }

    @Override
    public double hitungBonusPoin() {
        return hargaDasar * 0.10;
    }
}
