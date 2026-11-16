package com.mycompany.sistemmembershipstreaming;

public class MemberPremium extends AkunMember implements FasilitasEksklusif {
    private static final long serialVersionUID = 1L;
    private double biayaUltraHD;

    public MemberPremium(String namaPengguna, double hargaDasar, double biayaUltraHD, MetodePembayaran metodePembayaran) throws PaketStreamingException {
        super(namaPengguna, hargaDasar, metodePembayaran);
        if (biayaUltraHD < 0) {
            throw new PaketStreamingException("Biaya Ultra HD tidak boleh bernilai negatif!");
        }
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