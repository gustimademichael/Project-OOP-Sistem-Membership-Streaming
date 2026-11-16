package com.mycompany.sistemmembershipstreaming;

import java.io.Serializable;

public class KontenStreaming implements Serializable {
    private static final long serialVersionUID = 1L;
    private String judul;
    private String genre;

    public KontenStreaming(String judul, String genre) {
        this.judul = judul;
        this.genre = genre;
    }

    public String getInfoKonten() {
        return judul + " [" + genre + "]";
    }
}