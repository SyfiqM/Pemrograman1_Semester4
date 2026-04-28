//Program Tambahan dari pelajaran E-Learning Pertemuan 3

package SourcePackage.Latihan;

import java.util.Scanner;
import java.text.NumberFormat;
import java.util.Locale;

public class P3Latihan6 {
    public static void main(String[] args) {
        // Inisialisasi Scanner untuk input (Alternatif dari BufferedReader) 
        Scanner input = new Scanner(System.in);
        
        // Deklarasi variabel
        String nama;
        int nilaiTeori, nilaiPraktek;
        double rataRata;

        System.out.println("=== Program Hitung Nilai Mahasiswa ===");

        // Input data
        System.out.print("Masukkan Nama : ");
        nama = input.nextLine();

        System.out.print("Nilai Teori   : ");
        nilaiTeori = input.nextInt();

        System.out.print("Nilai Praktek : ");
        nilaiPraktek = input.nextInt();

        // Implementasi Casting (Konversi Tipe manual) [cite: 21, 25]
        // Mengubah int ke double agar hasil pembagian memiliki presisi desimal [cite: 32]
        rataRata = (double) (nilaiTeori + nilaiPraktek) / 2;

        // Implementasi Format Keluaran menggunakan NumberFormat [cite: 209, 210]
        NumberFormat nf = NumberFormat.getNumberInstance(Locale.GERMANY); // Menggunakan format lokal [cite: 273]
        nf.setMaximumFractionDigits(2); // Mengeset maks 2 angka di belakang koma [cite: 215]
        nf.setMinimumFractionDigits(2);

        // Output hasil
        System.out.println("\n--- Hasil Akhir ---");
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("Rata-rata Nilai: " + nf.format(rataRata));

        // Contoh pengecekan casting ke int (Truncation/Pemotongan) [cite: 46]
        System.out.println("Pembulatan kebawah (Casting ke int): " + (int) rataRata);

        input.close();
    }
}