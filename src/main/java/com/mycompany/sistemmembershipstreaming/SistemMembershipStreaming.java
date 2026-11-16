package com.mycompany.sistemmembershipstreaming;

import java.util.Scanner;

public class SistemMembershipStreaming {

    public static AkunMember buatMember(int pilihan, String nama, double hargaDasar, MetodePembayaran metode, Scanner scanner) throws PaketStreamingException {
        if (pilihan < 1 || pilihan > 3) {
            throw new PaketStreamingException("Pilihan tipe paket (" + pilihan + ") tidak valid! Harus antara 1-3.");
        }

        switch (pilihan) {
            case 1:
                return new MemberBasic(nama, hargaDasar, metode);
            case 2:
                System.out.print("Masukkan Biaya Tambahan Ultra HD: Rp");
                double biayaUltraHD = scanner.nextDouble();
                scanner.nextLine();
                return new MemberPremium(nama, hargaDasar, biayaUltraHD, metode);
            case 3:
                System.out.print("Masukkan Biaya Tambahan Akses VIP: Rp");
                double biayaVIP = scanner.nextDouble();
                scanner.nextLine();
                return new MemberVIP(nama, hargaDasar, biayaVIP, metode);
            default:
                throw new PaketStreamingException("Jenis paket tidak dikenali.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LayananStreaming layanan = new LayananStreaming("StreamFlix Nusantara");
        layanan.bukaPlatform();

        KontenStreaming film1 = new KontenStreaming("Inception", "Sci-Fi");
        KontenStreaming film2 = new KontenStreaming("Stranger Things", "Horror/Drama");
        KontenStreaming film3 = new KontenStreaming("The Avengers", "Action");

        layanan.muatDataDariFile();

        boolean isRunning = true;

        try {
            while (isRunning) {
                System.out.println("\nMenu Utama:");
                System.out.println("1. Tambah Member Baru");
                System.out.println("2. Lihat Daftar Tagihan Member");
                System.out.println("3. Cari Member");
                System.out.println("4. Perbarui Fitur Member");
                System.out.println("5. Baca File Log Aktivitas (Demo File I/O Teks)");
                System.out.println("6. Simpan & Keluar");
                System.out.print("Pilih Menu (1-6): ");

                try {
                    int menu = scanner.nextInt();
                    scanner.nextLine();

                    switch (menu) {
                        case 1:
                            System.out.print("Masukkan Nama Pengguna: ");
                            String nama = scanner.nextLine();

                            if (layanan.cekNamaTerdaftar(nama)) {
                                throw new PaketStreamingException("Nama pengguna '" + nama + "' sudah terdaftar!");
                            }

                            System.out.print("Masukkan Harga Dasar Paket: Rp");
                            double hargaDasar = scanner.nextDouble();
                            scanner.nextLine();

                            System.out.print("Masukkan Metode Pembayaran (E-Wallet / Kartu Kredit): ");
                            String namaMetode = scanner.nextLine();
                            System.out.print("Masukkan Nomor Akun/Rekening: ");
                            String nomorMetode = scanner.nextLine();
                            MetodePembayaran metode = new MetodePembayaran(namaMetode, nomorMetode);

                            System.out.println("Pilih Tipe Member (1. Basic | 2. Premium | 3. VIP): ");
                            int pilihan = scanner.nextInt();
                            scanner.nextLine();

                            AkunMember memberBaru = buatMember(pilihan, nama, hargaDasar, metode, scanner);

                            System.out.print("Tambah profil kedua? (y/n): ");
                            if (scanner.nextLine().equalsIgnoreCase("y")) {
                                System.out.print("Nama Profil Kedua: ");
                                String namaProfil2 = scanner.nextLine();
                                System.out.print("Mode Anak? (true/false): ");
                                boolean modeAnak = scanner.nextBoolean();
                                scanner.nextLine();
                                memberBaru.tambahProfilTambahan(namaProfil2, modeAnak);
                            }

                            memberBaru.tambahKeDaftarTontonan(film1);
                            if (pilihan > 1) {
                                memberBaru.tambahKeDaftarTontonan(film2);
                            }
                            if (pilihan == 3) {
                                memberBaru.tambahKeDaftarTontonan(film3);
                            }

                            layanan.tambahMember(memberBaru);
                            break;

                        case 2:
                            layanan.tampilkanSemuaTagihan();
                            break;

                        case 3:
                            System.out.print("Masukkan Nama Pengguna yang dicari: ");
                            String cariNama = scanner.nextLine();
                            AkunMember ditemukan = layanan.cariMember(cariNama);

                            if (ditemukan != null) {
                                layanan.cetakFakturBulanan(ditemukan);
                            } else {
                                throw new PaketStreamingException("Member '" + cariNama + "' tidak ditemukan!");
                            }
                            break;

                        case 4:
                            System.out.print("Masukkan Nama Pengguna yang akan diupdate fiturnya: ");
                            String targetNama = scanner.nextLine();
                            AkunMember targetMember = layanan.cariMember(targetNama);

                            if (targetMember == null) {
                                throw new PaketStreamingException("Member '" + targetNama + "' tidak ditemukan!");
                            }

                            System.out.print("Masukkan Nama Fitur: ");
                            String namaFitur = scanner.nextLine();
                            System.out.print("Ubah status akses secara spesifik? (y/n): ");
                            String ubahStatus = scanner.nextLine();

                            if (ubahStatus.equalsIgnoreCase("y")) {
                                System.out.print("Aktifkan fitur? (true/false): ");
                                boolean statusAkses = scanner.nextBoolean();
                                scanner.nextLine();
                                targetMember.perbaruiFitur(namaFitur, statusAkses);
                                TransaksiLangganan.catatPerubahanFitur(targetMember, namaFitur + " (" + (statusAkses ? "AKTIF" : "NONAKTIF") + ")");
                            } else {
                                targetMember.perbaruiFitur(namaFitur);
                                TransaksiLangganan.catatPerubahanFitur(targetMember, namaFitur + " (DIPERBARUI)");
                            }
                            break;

                        case 5:
                            layanan.bacaLogAktivitas();
                            break;

                        case 6:
                            System.out.println("Menyimpan sesi ke database internal...");
                            layanan.simpanDataKeFile();
                            System.out.println("Terima kasih telah menggunakan StreamFlix Nusantara!");
                            isRunning = false;
                            break;

                        default:
                            System.out.println("Pilihan menu tidak valid (1-6).");
                            break;
                    }
                } catch (PaketStreamingException e) {
                    System.out.println("\n[KESALAHAN BISNIS]: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("\n[KESALAHAN INPUT]: Format data yang dimasukkan tidak valid!");
                    scanner.nextLine();
                }
            }
        } finally {
            scanner.close();
        }
    }
}