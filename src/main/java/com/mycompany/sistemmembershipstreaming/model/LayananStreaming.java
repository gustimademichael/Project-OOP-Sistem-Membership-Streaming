package com.mycompany.sistemmembershipstreaming.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class LayananStreaming {
    private String namaPlatform;
    private ArrayList<AkunMember> daftarPengguna;
    private HashMap<String, AkunMember> petaPengguna;
    private ArrayList<KontenStreaming> katalogKonten;

    public LayananStreaming(String namaPlatform) {
        this.namaPlatform = namaPlatform;
        this.daftarPengguna = new ArrayList<>();
        this.petaPengguna = new HashMap<>();
        this.katalogKonten = new ArrayList<>();
    }

    public String getNamaPlatform() {
        return namaPlatform;
    }

    public ArrayList<AkunMember> getDaftarPengguna() {
        return daftarPengguna;
    }

    public HashMap<String, AkunMember> getPetaPengguna() {
        return petaPengguna;
    }

    public void setDataPengguna(ArrayList<AkunMember> daftarPengguna, HashMap<String, AkunMember> petaPengguna) {
        this.daftarPengguna = daftarPengguna;
        this.petaPengguna = petaPengguna;
    }

    public List<KontenStreaming> getKatalogKonten() {
        return katalogKonten;
    }

    public void tambahKonten(KontenStreaming konten) {
        katalogKonten.add(konten);
    }

    public void isiKatalogBawaan() {
        if (!katalogKonten.isEmpty()) {
            return;
        }
        tambahKonten(new KontenStreaming("Inception", "Sci-Fi", 1));
        tambahKonten(new KontenStreaming("Stranger Things", "Horror/Drama", 2));
        tambahKonten(new KontenStreaming("The Avengers", "Action", 3));
    }

    public boolean cekNamaTerdaftar(String nama) {
        return petaPengguna.containsKey(nama);
    }

    public void tambahMember(AkunMember member) throws PaketStreamingException {
        if (cekNamaTerdaftar(member.getNamaPengguna())) {
            throw new PaketStreamingException("Nama pengguna '" + member.getNamaPengguna() + "' sudah terdaftar!");
        }
        daftarPengguna.add(member);
        petaPengguna.put(member.getNamaPengguna(), member);
    }

    public AkunMember cariMember(String nama) {
        return petaPengguna.get(nama);
    }

    public AkunMember[] getLimaMemberTerbaru() {
        AkunMember[] terbaru = new AkunMember[5];
        int jumlah = Math.min(terbaru.length, daftarPengguna.size());
        for (int i = 0; i < jumlah; i++) {
            terbaru[i] = daftarPengguna.get(daftarPengguna.size() - 1 - i);
        }
        return terbaru;
    }
}
