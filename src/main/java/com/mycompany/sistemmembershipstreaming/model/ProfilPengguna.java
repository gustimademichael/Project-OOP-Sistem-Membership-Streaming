package com.mycompany.sistemmembershipstreaming.model;

import java.io.Serializable;

public class ProfilPengguna implements Serializable {
    private static final long serialVersionUID = 1L;
    private String namaProfil;
    private boolean modeAnak;

    public ProfilPengguna(String namaProfil, boolean modeAnak) {
        this.namaProfil = namaProfil;
        this.modeAnak = modeAnak;
    }

    public String getInfoProfil() {
        return namaProfil + (modeAnak ? " (Mode Anak)" : " (Umum)");
    }
}
