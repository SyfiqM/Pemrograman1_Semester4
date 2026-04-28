//Program Tambahan dari pelajaran online ppt pertemuan 8
package SourcePackage.Latihan;
import java.util.Scanner;

public class P8Latihan3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double nilai, totalNilai = 0, rataRata;
        int jumlahData = 0;
        char ulang;

        System.out.println("=== Program Input dan Hitung Rata-rata Nilai ===");

        do {
            System.out.print("Masukkan nilai mahasiswa: ");
            nilai = input.nextDouble();
            
            System.out.println("Nilai yang diinput: " + nilai);
            
            totalNilai += nilai;
            jumlahData++;

            System.out.print("Ulangi? (y/t): ");
            ulang = input.next().charAt(0);
            System.out.println("----------------------------------");

        } while (ulang == 'y' || ulang == 'Y'); 

        System.out.println("Total Semua Nilai : " + totalNilai);

        if (jumlahData > 0) {
            rataRata = totalNilai / jumlahData;
            System.out.println("Rata-rata Nilai   : " + rataRata);
        }

        System.out.println("Selesai. Terima kasih.");
        input.close();
    }
}