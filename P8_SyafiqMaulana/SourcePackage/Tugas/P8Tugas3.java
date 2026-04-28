//Tugas pertemuan 8(Online)
package SourcePackage.Tugas;
import java.util.Scanner;

public class P8Tugas3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double totalNilai = 0;
        int jumlahData = 0;
        char ulang;

        do {
            System.out.print("Masukkan nilai mahasiswa: ");
            double nilai = input.nextDouble();
            
            totalNilai += nilai; // Menjumlahkan nilai
            jumlahData++;        // Menghitung berapa kali input dilakukan

            System.out.print("Input nilai lagi? (y/t): ");
            ulang = input.next().charAt(0);

        } while (ulang == 'y' || ulang == 'Y');

        // Menghitung rata-rata
        double rataRata = totalNilai / jumlahData;

        System.out.println("---------------------------");
        System.out.println("Rata-rata nilai: " + rataRata);
    }
}