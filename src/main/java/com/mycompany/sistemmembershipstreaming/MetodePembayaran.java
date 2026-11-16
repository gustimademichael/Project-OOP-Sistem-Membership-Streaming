package com.mycompany.sistemmembershipstreaming;
import java.io.Serializable;

public class MetodePembayaran implements Serializable {
    private static final long serialVersionUID = 1L;
    private String namaMetode;
    private String nomorPenyedia;

    public MetodePembayaran(String namaMetode, String nomorPenyedia) {
        this.namaMetode = namaMetode;
        this.nomorPenyedia = nomorPenyedia;
    }

    public String getDetailPembayaran() {
        return namaMetode + " (" + nomorPenyedia + ")";
    }
}