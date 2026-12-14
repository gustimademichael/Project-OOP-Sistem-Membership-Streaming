package com.mycompany.sistemmembershipstreaming.model;

public class MemberBasic extends AkunMember {
    private static final long serialVersionUID = 2L;

    public MemberBasic(String namaPengguna, MetodePembayaran metodePembayaran) throws PaketStreamingException {
        super(namaPengguna, HARGA_DASAR_STANDAR, metodePembayaran);
    }

    @Override
    public double hitungBiayaBulanan() {
        return hargaDasar;
    }

    @Override
    public int getLevelAkses() {
        return 1;
    }

    @Override
    public int getBatasProfil() {
        return 2;
    }
}
