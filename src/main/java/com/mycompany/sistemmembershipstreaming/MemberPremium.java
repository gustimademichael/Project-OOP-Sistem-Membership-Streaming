package com.mycompany.sistemmembershipstreaming;

public class MemberPremium extends AkunMember implements FasilitasEksklusif {
    private double biayaUltraHD;

    public MemberPremium(String namaPengguna, double hargaDasar, double biayaUltraHD) {
        super(namaPengguna, hargaDasar);
        this.biayaUltraHD = biayaUltraHD;
    }

    @Override
    public double hitungBiayaBulanan() {
        return hargaDasar + biayaUltraHD;
    }

    @Override
    public void cetakFasilitasEksklusif() {
        System.out.println("Fasilitas  : Streaming Ultra HD 4K & Multi-Device");
    }

    @Override
    public double hitungBonusPoin() {
        return hargaDasar * 0.05;
    }
}
