package SIBANK;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Rekening> daftarRekening = new ArrayList<>();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\n=== MENU REKENING BANK MINI ===");
            System.out.println("1. Tambah Data Rekening");
            System.out.println("2. Tampilkan Semua Rekening");
            System.out.println("3. Cari Rekening");
            System.out.println("4. Ubah Data Rekening");
            System.out.println("5. Cek Status Rekening (Setor/Tarik/Bunga/Admin)");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = input.nextInt();

            switch (pilih) {
                case 1:
                    tambahRekening();
                    break;
                case 2:
                    tampilkanRekening();
                    break;
                case 3:
                    cariRekening();
                    break;
                case 4:
                    ubahRekening();
                    break;
                case 5:
                    cekStatusRekening();
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 0);
    }

    static void tambahRekening() {
        Scanner in = new Scanner(System.in);
        System.out.print("Nama Pemilik: ");
        String nama = in.nextLine();
        System.out.print("Nomor Rekening: ");
        String norek = in.nextLine();
        System.out.print("Saldo Awal: ");
        double saldo = in.nextDouble();
        System.out.print("Jenis (1=Tabungan, 2=Giro): ");
        int jenis = in.nextInt();

        if (jenis == 1)
            daftarRekening.add(new RekeningTabungan(nama, norek, saldo));
        else
            daftarRekening.add(new RekeningGiro(nama, norek, saldo));

        System.out.println("Rekening berhasil ditambahkan!");
    }

    static void tampilkanRekening() {
        for (Rekening r : daftarRekening) {
            r.infoRekening();
            System.out.println("----------------------");
        }
    }

    static Rekening cari(String norek) {
        for (Rekening r : daftarRekening) {
            if (r.getNomorRekening().equals(norek)) return r;
        }
        return null;
    }

    static void cariRekening() {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan nomor rekening: ");
        Rekening hasil = cari(in.nextLine());

        if (hasil != null) hasil.infoRekening();
        else System.out.println("Rekening tidak ditemukan!");
    }

    static void ubahRekening() {
        Scanner in = new Scanner(System.in);
        System.out.print("Nomor Rekening: ");
        Rekening r = cari(in.nextLine());

        if (r != null) {
            System.out.print("Masukkan nama baru: ");
            r.setNamaPemilik(in.nextLine());
            System.out.println("Data berhasil diperbarui.");
        } else System.out.println("Rekening tidak ditemukan.");
    }

    static void cekStatusRekening() {
        Scanner in = new Scanner(System.in);
        System.out.print("Nomor Rekening: ");
        Rekening r = cari(in.nextLine());

        if (r == null) {
            System.out.println("Rekening tidak ditemukan.");
            return;
        }

        Transaksi trx = new Transaksi(r);
        int pilih;

        do {
            System.out.println("\n-- Menu Status Rekening --");
            System.out.println("1. Setor");
            System.out.println("2. Tarik");
            System.out.println("3. Tambah Bunga (Tabungan)");
            System.out.println("4. Potong Administrasi (Giro)");
            System.out.println("5. Tampilkan Informasi");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");
            pilih = in.nextInt();

            switch (pilih) {
                case 1:
                    System.out.print("Jumlah setor: ");
                    trx.setor(in.nextDouble());
                    break;
                case 2:
                    System.out.print("Jumlah tarik: ");
                    trx.tarik(in.nextDouble());
                    break;
                case 3:
                    if (r instanceof RekeningTabungan)
                        ((RekeningTabungan) r).tambahBunga();
                    else
                        System.out.println("Bukan rekening tabungan!");
                    break;
                case 4:
                    if (r instanceof RekeningGiro)
                        ((RekeningGiro) r).potongAdministrasi();
                    else
                        System.out.println("Bukan rekening giro!");
                    break;
                case 5:
                    trx.cek();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilih != 0);
    }
}
