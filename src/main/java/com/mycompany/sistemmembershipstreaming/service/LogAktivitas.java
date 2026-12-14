package com.mycompany.sistemmembershipstreaming.service;

import com.mycompany.sistemmembershipstreaming.model.AkunMember;
import com.mycompany.sistemmembershipstreaming.model.KontenStreaming;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class LogAktivitas {
    private static final DateTimeFormatter FORMAT_WAKTU = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final String namaFile;

    public LogAktivitas() {
        this("log_streaming.txt");
    }

    public LogAktivitas(String namaFile) {
        this.namaFile = namaFile;
    }

    public String getNamaFile() {
        return namaFile;
    }

    public boolean catatPendaftaran(AkunMember member) {
        return tulis("Pendaftaran Member: " + member.getNamaPengguna()
                + " | Paket: " + member.getClass().getSimpleName()
                + " | Tagihan: " + FormatTeks.formatRupiah(member.hitungBiayaBulanan()));
    }

    public boolean catatPerubahanFitur(AkunMember member, String keteranganFitur) {
        return tulis("Update Fitur: " + member.getNamaPengguna() + " | Keterangan: " + keteranganFitur);
    }

    public boolean catatTontonan(AkunMember member, KontenStreaming konten) {
        return tulis("Tontonan: " + member.getNamaPengguna() + " | Konten: " + konten.getInfoKonten());
    }

    private boolean tulis(String isiLog) {
        String baris = "[" + LocalDateTime.now().format(FORMAT_WAKTU) + "] " + isiLog + "\n";
        try (FileWriter pipaTulis = new FileWriter(namaFile, true)) {
            pipaTulis.write(baris);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public String bacaIsiLog() {
        File fileLog = new File(namaFile);
        if (!fileLog.exists()) {
            return "Belum ada log aktivitas layanan streaming.";
        }

        StringBuilder sb = new StringBuilder();
        try (Scanner mesinBaca = new Scanner(fileLog)) {
            while (mesinBaca.hasNextLine()) {
                sb.append(mesinBaca.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "Gagal membuka file log: File tidak ditemukan di komputer!";
        }
        return sb.toString();
    }
}
