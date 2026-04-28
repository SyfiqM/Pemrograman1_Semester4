// Program Tambahan dari pelajaran Pertemuam 4

package SourcePackage.Latihan;

import java.util.Scanner;

public class P4Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // --- VARIABEL INPUT DAN PERHITUNGAN HARIAN ---
        double airPutih, kafein, susu;
        double p_airPutih, p_kafein, p_susu;
        double totalHarian, sisaTarget;

        // --- VARIABEL AKUMULASI ---
        double totalAir = 0, totalKafein = 0, totalSusu = 0;
        double akumulasiTotal = 0;

        // --- JUDUL PROGRAM ---
        System.out.println("==========================================================");
        System.out.println("          REKAP ASUPAN CAIRAN HARIAN (Target 3000ml)      ");
        System.out.println("==========================================================\n");

        // ========================= HARI KE-1 =========================
        System.out.println(">>> INPUT DATA HARI KE-1 (dalam ml)");
        System.out.print("Air Putih : "); airPutih = input.nextDouble();
        System.out.print("Kopi/Teh  : "); kafein = input.nextDouble();
        System.out.print("Susu      : "); susu = input.nextDouble();

        totalHarian = airPutih + kafein + susu;
        sisaTarget = 3000 - totalHarian;
        p_airPutih = (airPutih / 3000) * 100;
        p_kafein = (kafein / 3000) * 100;
        p_susu = (susu / 3000) * 100;

        totalAir += airPutih; totalKafein += kafein; totalSusu += susu;
        akumulasiTotal += totalHarian;

        System.out.println("\n----------------------------------------------------------");
        System.out.println("Rincian Hari Ke-1:");
        System.out.println("Air Putih : " + airPutih + " ml (" + p_airPutih + "%)");
        System.out.println("Kafein    : " + kafein + " ml (" + p_kafein + "%)");
        System.out.println("Susu      : " + susu + " ml (" + p_susu + "%)");
        System.out.println("----------------------------------------------------------");
        System.out.println("Total Minum Hari ke-1 : " + totalHarian + " ml");
        System.out.println("Sisa Kurang Target    : " + sisaTarget + " ml");
        System.out.println("==========================================================\n");

        // ========================= HARI KE-2 =========================
        System.out.println(">>> INPUT DATA HARI KE-2 (dalam ml)");
        System.out.print("Air Putih : "); airPutih = input.nextDouble();
        System.out.print("Kopi/Teh  : "); kafein = input.nextDouble();
        System.out.print("Susu      : "); susu = input.nextDouble();

        totalHarian = airPutih + kafein + susu;
        sisaTarget = 3000 - totalHarian;
        p_airPutih = (airPutih / 3000) * 100;
        p_kafein = (kafein / 3000) * 100;
        p_susu = (susu / 3000) * 100;

        totalAir += airPutih; totalKafein += kafein; totalSusu += susu;
        akumulasiTotal += totalHarian;

        System.out.println("\n----------------------------------------------------------");
        System.out.println("Rincian Hari Ke-2:");
        System.out.println("Air Putih : " + airPutih + " ml (" + p_airPutih + "%)");
        System.out.println("Kafein    : " + kafein + " ml (" + p_kafein + "%)");
        System.out.println("Susu      : " + susu + " ml (" + p_susu + "%)");
        System.out.println("----------------------------------------------------------");
        System.out.println("Total Minum Hari ke-2 : " + totalHarian + " ml");
        System.out.println("Sisa Kurang Target    : " + sisaTarget + " ml");
        System.out.println("==========================================================\n");

        // ========================= HARI KE-3 =========================
        System.out.println(">>> INPUT DATA HARI KE-3 (dalam ml)");
        System.out.print("Air Putih : "); airPutih = input.nextDouble();
        System.out.print("Kopi/Teh  : "); kafein = input.nextDouble();
        System.out.print("Susu      : "); susu = input.nextDouble();

        totalHarian = airPutih + kafein + susu;
        sisaTarget = 3000 - totalHarian;
        p_airPutih = (airPutih / 3000) * 100;
        p_kafein = (kafein / 3000) * 100;
        p_susu = (susu / 3000) * 100;

        totalAir += airPutih; totalKafein += kafein; totalSusu += susu;
        akumulasiTotal += totalHarian;

        System.out.println("\n----------------------------------------------------------");
        System.out.println("Rincian Hari Ke-3:");
        System.out.println("Air Putih : " + airPutih + " ml (" + p_airPutih + "%)");
        System.out.println("Kafein    : " + kafein + " ml (" + p_kafein + "%)");
        System.out.println("Susu      : " + susu + " ml (" + p_susu + "%)");
        System.out.println("----------------------------------------------------------");
        System.out.println("Total Minum Hari ke-3 : " + totalHarian + " ml");
        System.out.println("Sisa Kurang Target    : " + sisaTarget + " ml");
        System.out.println("==========================================================\n");

        // ========================= LAPORAN AKHIR =========================
        System.out.println("==========================================================");
        System.out.println("            LAPORAN TOTAL KONSUMSI CAIRAN                 ");
        System.out.println("==========================================================");
        System.out.println("1. Total Air Putih : " + totalAir + " ml");
        System.out.println("2. Total Kafein    : " + totalKafein + " ml");
        System.out.println("3. Total Susu      : " + totalSusu + " ml");
        System.out.println("----------------------------------------------------------");
        System.out.println("GRAND TOTAL KONSUMSI : " + akumulasiTotal + " ml");
        System.out.println("==========================================================");

        input.close();
    }
}