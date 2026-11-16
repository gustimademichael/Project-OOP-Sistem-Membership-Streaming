package com.mycompany.sistemmembershipstreaming;

public class MemberVIP extends AkunMember implements FasilitasEksklusif {
    private static final long serialVersionUID = 1L;
    private double biayaVIP;

    public MemberVIP(String namaPengguna, double hargaDasar, double biayaVIP, MetodePembayaran metodePembayaran) throws PaketStreamingException {
        super(namaPengguna, hargaDasar, metodePembayaran);
        if (biayaVIP < 0) {
            throw new PaketStreamingException("Biaya VIP tidak boleh bernilai negatif!");
        }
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