package com.mycompany.sistemmembershipstreaming.model;

import java.io.Serializable;

public class MetodePembayaran implements Serializable {
    private static final long serialVersionUID = 1L;
    private String namaMetode;
    private String nomorPenyedia;

    public MetodePembayaran(String namaMetode, String nomorPenyedia) throws PaketStreamingException {
        if (namaMetode == null || namaMetode.trim().isEmpty()) {
            throw new PaketStreamingException("Nama metode pembayaran tidak boleh kosong!");
        }
        if (nomorPenyedia == null || !nomorPenyedia.matches("\\d{8,20}")) {
            throw new PaketStreamingException("Nomor akun pembayaran harus berupa angka (8 hingga 20 digit)!");
        }
        this.namaMetode = namaMetode.trim();
        this.nomorPenyedia = nomorPenyedia;
    }

    public String getDetailPembayaran() {
        return namaMetode + " (" + nomorPenyedia + ")";
    }
}
