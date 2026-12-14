package com.mycompany.sistemmembershipstreaming.model;

import java.io.Serializable;

public class KontenStreaming implements Serializable {
    private static final long serialVersionUID = 2L;
    private String judul;
    private String genre;
    private int levelMinimum;

    public KontenStreaming(String judul, String genre, int levelMinimum) {
        this.judul = judul;
        this.genre = genre;
        this.levelMinimum = levelMinimum;
    }

    public String getJudul() {
        return judul;
    }

    public String getGenre() {
        return genre;
    }

    public int getLevelMinimum() {
        return levelMinimum;
    }

    public String getLabelLevelMinimum() {
        switch (levelMinimum) {
            case 1:
                return "Basic";
            case 2:
                return "Premium";
            default:
                return "VIP";
        }
    }

    public String getInfoKonten() {
        return judul + " [" + genre + "]";
    }

    public String getInfoKontenLengkap() {
        return getInfoKonten() + " - min. " + getLabelLevelMinimum();
    }
}
