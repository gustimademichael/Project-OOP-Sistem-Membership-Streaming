package com.mycompany.sistemmembershipstreaming;

public class MemberBasic extends AkunMember {
    private static final long serialVersionUID = 1L;

    public MemberBasic(String namaPengguna, double hargaDasar, MetodePembayaran metodePembayaran) throws PaketStreamingException {
        super(namaPengguna, hargaDasar, metodePembayaran);
    }

    @Override
    public double hitungBiayaBulanan() {
        return hargaDasar;
    }
}