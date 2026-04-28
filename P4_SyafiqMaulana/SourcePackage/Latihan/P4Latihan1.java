//Latihan Pertemuan 4 (Di kampus)

package SourcePackage.Latihan;

import java.util.Scanner;
public class P4Latihan1{
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        float Kehadiran, B_Kehadiran;
        float Tugas, B_Tugas;
        float UTS, B_UTS ;
        float UAS, B_UAS ;
        float Total;
        int Real;

        System.out.println("Input Realisasi Kehadiran :");
        Real = input.nextInt();
        System.out.println("Input Kehadiran :");
        Kehadiran = input.nextFloat();
        System.out.println("Input Tugas :");
        Tugas = input.nextFloat();
        System.out.println("Input UTS :");
        UTS = input.nextFloat();
        System.out.println("Input UAS :");
        UAS = input.nextFloat();

        B_Kehadiran = Kehadiran/Real * 10;
        B_Tugas = Tugas * 20 / 100;
        B_UTS = UTS * 30 / 100;
        B_UAS = UAS * 40 / 100;

        Total = B_Kehadiran + B_Tugas + B_UTS + B_UAS;

        System.out.println("Kehadiran :" + Kehadiran);
        System.out.println("Realisasi Kehadiran :" + Real);
        System.out.println("Tugas :" + Tugas);
        System.out.println("UTS :" + UTS);
        System.out.println("UAS :" + UAS);
        System.out.println("Total :" + Total);

        }

}