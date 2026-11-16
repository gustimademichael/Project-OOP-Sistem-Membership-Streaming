package com.mycompany.sistemmembershipstreaming;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class LayananStreaming {
    private String namaPlatform;
    private ArrayList<AkunMember> daftarPengguna;
    private HashMap<String, AkunMember> petaPengguna;

    public LayananStreaming(String namaPlatform) {
        this.namaPlatform = namaPlatform;
        this.daftarPengguna = new ArrayList<>();
        this.petaPengguna = new HashMap<>();
    }

    public void bukaPlatform() {
        System.out.println("==========================================");
        System.out.println("   SELAMAT DATANG DI " + namaPlatform.toUpperCase());
        System.out.println("==========================================");
    }

    public boolean cekNamaTerdaftar(String nama) {
        return petaPengguna.containsKey(nama);
    }

    public void tambahMember(AkunMember member) {
        daftarPengguna.add(member);
        petaPengguna.put(member.getNamaPengguna(), member);
        TransaksiLangganan.prosesPendaftaran(member);
    }

    public AkunMember cariMember(String nama) {
        return petaPengguna.get(nama);
    }

    public void cetakFakturBulanan(AkunMember member) {
        System.out.println("\n--- Faktur Bulanan ---");
        System.out.println("Nama Pengguna   : " + member.getNamaPengguna());
        System.out.println("Tipe Paket      : " + member.getClass().getSimpleName());

        if (member.getMetodePembayaran() != null) {
            System.out.println("Metode Bayar    : " + member.getMetodePembayaran().getDetailPembayaran());
        }

        System.out.println("Total Tagihan   : Rp" + member.hitungBiayaBulanan());

        System.out.print("Daftar Profil   : ");
        for (ProfilPengguna p : member.getDaftarProfil()) {
            System.out.print("[" + p.getInfoProfil() + "] ");
        }
        System.out.println();

        System.out.print("Daftar Tontonan : ");
        if (member.getDaftarTontonan().isEmpty()) {
            System.out.print("Belum ada konten.");
        } else {
            for (KontenStreaming k : member.getDaftarTontonan()) {
                System.out.print("<" + k.getInfoKonten() + "> ");
            }
        }
        System.out.println();

        if (member instanceof FasilitasEksklusif) {
            FasilitasEksklusif eksklusif = (FasilitasEksklusif) member;
            eksklusif.cetakFasilitasEksklusif();
            System.out.println("Bonus Poin      : " + eksklusif.hitungBonusPoin() + " poin");
        }
        System.out.println("----------------------");
    }

    public void tampilkanSemuaTagihan() {
        if (daftarPengguna.isEmpty()) {
            System.out.println("\nBelum ada data member yang terdaftar.");
            return;
        }
        System.out.println("\n=== DAFTAR TAGIHAN PENGGUNA ===");
        for (AkunMember member : daftarPengguna) {
            cetakFakturBulanan(member);
        }
    }

    public void simpanDataKeFile() {
        try {
            FileOutputStream fileKeluar = new FileOutputStream("data_streaming.dat");
            ObjectOutputStream mesinPembeku = new ObjectOutputStream(fileKeluar);

            mesinPembeku.writeObject(this.daftarPengguna);
            mesinPembeku.writeObject(this.petaPengguna);

            mesinPembeku.close();
            System.out.println("-> [SYSTEM LOG] Seluruh data member berhasil disimpan (Serialization) ke Harddisk!");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal menyimpan data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void muatDataDariFile() {
        try {
            File cekFile = new File("data_streaming.dat");
            if (!cekFile.exists()) {
                return;
            }

            FileInputStream fileMasuk = new FileInputStream(cekFile);
            ObjectInputStream mesinPembangkit = new ObjectInputStream(fileMasuk);

            this.daftarPengguna = (ArrayList<AkunMember>) mesinPembangkit.readObject();
            this.petaPengguna = (HashMap<String, AkunMember>) mesinPembangkit.readObject();

            mesinPembangkit.close();
            System.out.println("-> [SYSTEM LOG] Data sistem berhasil dimuat ulang dari penyimpanan (" + daftarPengguna.size() + " member).");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal memuat data: " + e.getMessage());
        }
    }

    public void bacaLogAktivitas() {
        System.out.println("\n--- Riwayat Log Aktivitas Streaming ---");
        try {
            File fileLog = new File("log_streaming.txt");
            if (!fileLog.exists()) {
                System.out.println("Belum ada log aktivitas layanan streaming.");
                return;
            }

            Scanner mesinBaca = new Scanner(fileLog);
            while (mesinBaca.hasNextLine()) {
                System.out.println(mesinBaca.nextLine());
            }
            mesinBaca.close();
        } catch (FileNotFoundException e) {
            System.out.println("Gagal membuka file log: File tidak ditemukan di komputer!");
        }
    }
}