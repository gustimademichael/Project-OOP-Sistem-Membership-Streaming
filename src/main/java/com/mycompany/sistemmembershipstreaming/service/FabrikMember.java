package com.mycompany.sistemmembershipstreaming.service;

import com.mycompany.sistemmembershipstreaming.model.AkunMember;
import com.mycompany.sistemmembershipstreaming.model.MemberBasic;
import com.mycompany.sistemmembershipstreaming.model.MemberPremium;
import com.mycompany.sistemmembershipstreaming.model.MemberVIP;
import com.mycompany.sistemmembershipstreaming.model.MetodePembayaran;
import com.mycompany.sistemmembershipstreaming.model.PaketStreamingException;

public class FabrikMember {
    public static final int BASIC = 1;
    public static final int PREMIUM = 2;
    public static final int VIP = 3;

    public static AkunMember buat(int tipe, String nama, MetodePembayaran metode) throws PaketStreamingException {
        switch (tipe) {
            case BASIC:
                return new MemberBasic(nama, metode);
            case PREMIUM:
                return new MemberPremium(nama, metode);
            case VIP:
                return new MemberVIP(nama, metode);
            default:
                throw new PaketStreamingException("Pilihan tipe paket (" + tipe + ") tidak valid! Harus antara 1-3.");
        }
    }

    public static double hargaPaket(int tipe) {
        switch (tipe) {
            case BASIC:
                return AkunMember.HARGA_DASAR_STANDAR;
            case PREMIUM:
                return AkunMember.HARGA_DASAR_STANDAR + MemberPremium.BIAYA_ULTRA_HD;
            case VIP:
                return AkunMember.HARGA_DASAR_STANDAR + MemberVIP.BIAYA_VIP;
            default:
                return 0;
        }
    }
}
