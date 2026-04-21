package SourcePackage.Latihan;

import java.util.Scanner;

public class P7Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nama = "", kursus = "", level = "";
        int pilih_level = 0;
        int pilih;

        System.out.println("--- Sistem Pendaftaran Kursus ---");
        System.out.println("Input Pilihan (1 untuk Daftar):");
        pilih = input.nextInt();
        input.nextLine(); 

        if (pilih == 1) {
            System.out.println("Masukkan Nama Peserta:");
            nama = input.nextLine();
            
            // Variabel kursus diatur otomatis seperti "jurusan" di kode kamu
            kursus = "Java Programming"; 

            System.out.println("Pilih Level Kursus:");
            System.out.println("1 = Beginner");
            System.out.println("2 = Intermediate");
            System.out.println("3 = Advanced");
            System.out.println("4 = Expert");
            System.out.println("default = Beginner");

            pilih_level = input.nextInt();

            // Logika switch-case yang sama dengan kode asli
            switch (pilih_level) {
                case 1:
                    level = "Beginner";
                    break;
                case 2:
                    level = "Intermediate";
                    break;
                case 3:
                    level = "Advanced";
                    break;
                case 4:
                    level = "Expert";
                    break;
                default:
                    level = "Beginner";
                    break;
            }

        } else {
            System.out.println("Proses Tidak Berhasil / Pendaftaran Dibatalkan");
            return;
        }

        // Menampilkan output akhir
        System.out.println("\n--- Ringkasan Pendaftaran ---");
        System.out.println("Nama Peserta    : " + nama);
        System.out.println("Kursus Diambil  : " + kursus);
        System.out.println("Level Program   : " + level);
        System.out.println("Status: Proses Selesai");
    }
}