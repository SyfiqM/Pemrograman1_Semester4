//Tugas pertemuan 8(Online)
package SourcePackage.Tugas;
import java.util.Scanner;

public class P8Tugas2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int totalNilai = 0;
        char ulang;

        do {
            System.out.print("Masukkan nilai mahasiswa: ");
            int nilai = input.nextInt();
            
            // Menambahkan nilai yang diinput ke variabel total
            totalNilai += nilai; 

            System.out.print("Input nilai lagi? (y/t): ");
            ulang = input.next().charAt(0);

        } while (ulang == 'y' || ulang == 'Y');

        System.out.println("---------------------------");
        System.out.println("Total nilai keseluruhan: " + totalNilai);
    }
}