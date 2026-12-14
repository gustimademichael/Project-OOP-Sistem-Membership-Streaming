package com.mycompany.sistemmembershipstreaming.service;

import com.mycompany.sistemmembershipstreaming.model.AkunMember;
import com.mycompany.sistemmembershipstreaming.model.LayananStreaming;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;

public class PenyimpananData {
    private final String namaFile;

    public PenyimpananData() {
        this("data_streaming.dat");
    }

    public PenyimpananData(String namaFile) {
        this.namaFile = namaFile;
    }

    public String getNamaFile() {
        return namaFile;
    }

    public void simpan(LayananStreaming layanan) throws IOException {
        try (ObjectOutputStream mesinPembeku = new ObjectOutputStream(new FileOutputStream(namaFile))) {
            mesinPembeku.writeObject(layanan.getDaftarPengguna());
            mesinPembeku.writeObject(layanan.getPetaPengguna());
        }
    }

    @SuppressWarnings("unchecked")
    public boolean muat(LayananStreaming layanan) throws IOException, ClassNotFoundException {
        File cekFile = new File(namaFile);
        if (!cekFile.exists()) {
            return false;
        }

        try (ObjectInputStream mesinPembangkit = new ObjectInputStream(new FileInputStream(cekFile))) {
            ArrayList<AkunMember> daftar = (ArrayList<AkunMember>) mesinPembangkit.readObject();
            HashMap<String, AkunMember> peta = (HashMap<String, AkunMember>) mesinPembangkit.readObject();
            layanan.setDataPengguna(daftar, peta);
        }
        return true;
    }
}
