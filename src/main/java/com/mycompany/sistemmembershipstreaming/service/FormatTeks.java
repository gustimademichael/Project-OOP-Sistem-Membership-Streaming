package com.mycompany.sistemmembershipstreaming.service;

import java.util.Locale;

public class FormatTeks {
    private static final Locale LOKAL_INDONESIA = Locale.forLanguageTag("id-ID");

    public static String formatRupiah(double nilai) {
        return String.format(LOKAL_INDONESIA, "Rp%,.0f", nilai);
    }

    public static String formatPoin(double poin) {
        return String.format(LOKAL_INDONESIA, "%,.0f", poin);
    }
}
