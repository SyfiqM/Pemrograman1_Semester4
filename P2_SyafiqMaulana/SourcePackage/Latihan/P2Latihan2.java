//Program Tambahan Untuk Pelajaran di Pertemuan 2

package SourcePackage.Latihan;

import java.util.Scanner;

public class P2Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama, nim;
        int nilaiTugas;

        System.out.println("=== Form Input Nilai Mahasiswa ===");

        // Input Nama
        System.out.print("Masukkan Nama : ");
        nama = input.nextLine();

        // Input NIM
        System.out.print("Masukkan NIM  : ");
        nim = input.nextLine();

        // Input Nilai
        System.out.print("Masukkan Nilai Tugas : ");
        nilaiTugas = input.nextInt();

        System.out.println("\n--- Hasil Data ---");
        System.out.println("Mahasiswa bernama " + nama + " dengan NIM " + nim);
        System.out.println("Mendapatkan nilai tugas: " + nilaiTugas);

        input.close();
    }
}