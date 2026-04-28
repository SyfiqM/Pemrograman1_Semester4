//Tugas Pertemuan 4 (Kerjakan dirumah)
package SourcePackage.Tugas;

import java.util.Scanner;

public class P4Tugas1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // --- VARIABEL INPUT DAN PERHITUNGAN HARIAN ---
        double makan, transport, belanja;
        double p_makan, p_transport, p_belanja;
        double totalHarian, sisaHarian;
        double p_totalHarian, p_sisaHarian;

        // --- VARIABEL AKUMULASI SEMINGGU ---
        double totalMakan = 0, totalTransport = 0, totalBelanja = 0;
        double totalMingguan = 0, sisaMingguan = 0;

        // --- JUDUL PROGRAM ---
        System.out.println("==========================================================================");
        System.out.println("                      REKAP PENGELUARAN SELAMA 7 HARI                   ");
        System.out.println("==========================================================================\n");

        // ========================= HARI KE-1 =========================
        System.out.println(">>> INPUT DATA HARI KE-1");
        System.out.print("Makan     (Maks Rp.20000) : Rp."); makan = input.nextDouble();
        System.out.print("Transport (Maks Rp.10000) : Rp."); transport = input.nextDouble();
        System.out.print("Belanja   (Maks Rp.50000) : Rp."); belanja = input.nextDouble();

        totalHarian = makan + transport + belanja;
        sisaHarian = 80000 - totalHarian;
        p_makan = (makan / 80000) * 100;
        p_transport = (transport / 80000) * 100;
        p_belanja = (belanja / 80000) * 100;
        p_totalHarian = (totalHarian / 80000) * 100;
        p_sisaHarian = (sisaHarian / 80000) * 100;

        totalMakan += makan; totalTransport += transport; totalBelanja += belanja;
        totalMingguan += totalHarian; sisaMingguan += sisaHarian;

        System.out.println("\n--------------------------------------------------------------------------");
        System.out.println("                     RINCIAN PERHITUNGAN HARI KE-1                        ");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Makan     = Rp." + makan + " / Rp.20,000 (Maks) -> (" + makan + " / 80000) x 100 = " + p_makan + "%");
        System.out.println("Transport = Rp." + transport + " / Rp.10,000 (Maks) -> (" + transport + " / 80000) x 100 = " + p_transport + "%");
        System.out.println("Belanja   = Rp." + belanja + " / Rp.50,000 (Maks) -> (" + belanja + " / 80000) x 100 = " + p_belanja + "%");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Total Pengeluaran Hari ke-1 : Rp." + totalHarian + " (" + p_totalHarian + "%)");
        System.out.println("Sisa Budget Hari ke-1       : Rp." + sisaHarian + " (" + p_sisaHarian + "%)");
        System.out.println("==========================================================================\n");

        // ========================= HARI KE-2 =========================
        System.out.println(">>> INPUT DATA HARI KE-2");
        System.out.print("Makan     (Maks Rp.20000) : Rp."); makan = input.nextDouble();
        System.out.print("Transport (Maks Rp.10000) : Rp."); transport = input.nextDouble();
        System.out.print("Belanja   (Maks Rp.50000) : Rp."); belanja = input.nextDouble();

        totalHarian = makan + transport + belanja;
        sisaHarian = 80000 - totalHarian;
        p_makan = (makan / 80000) * 100;
        p_transport = (transport / 80000) * 100;
        p_belanja = (belanja / 80000) * 100;
        p_totalHarian = (totalHarian / 80000) * 100;
        p_sisaHarian = (sisaHarian / 80000) * 100;

        totalMakan += makan; totalTransport += transport; totalBelanja += belanja;
        totalMingguan += totalHarian; sisaMingguan += sisaHarian;

        System.out.println("\n--------------------------------------------------------------------------");
        System.out.println("                     RINCIAN PERHITUNGAN HARI KE-2                        ");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Makan     = Rp." + makan + " / Rp.20,000 (Maks) -> (" + makan + " / 80000) x 100 = " + p_makan + "%");
        System.out.println("Transport = Rp." + transport + " / Rp.10,000 (Maks) -> (" + transport + " / 80000) x 100 = " + p_transport + "%");
        System.out.println("Belanja   = Rp." + belanja + " / Rp.50,000 (Maks) -> (" + belanja + " / 80000) x 100 = " + p_belanja + "%");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Total Pengeluaran Hari ke-2 : Rp." + totalHarian + " (" + p_totalHarian + "%)");
        System.out.println("Sisa Budget Hari ke-2       : Rp." + sisaHarian + " (" + p_sisaHarian + "%)");
        System.out.println("==========================================================================\n");

        // ========================= HARI KE-3 =========================
        System.out.println(">>> INPUT DATA HARI KE-3");
        System.out.print("Makan     (Maks Rp.20000) : Rp."); makan = input.nextDouble();
        System.out.print("Transport (Maks Rp.10000) : Rp."); transport = input.nextDouble();
        System.out.print("Belanja   (Maks Rp.50000) : Rp."); belanja = input.nextDouble();

        totalHarian = makan + transport + belanja;
        sisaHarian = 80000 - totalHarian;
        p_makan = (makan / 80000) * 100;
        p_transport = (transport / 80000) * 100;
        p_belanja = (belanja / 80000) * 100;
        p_totalHarian = (totalHarian / 80000) * 100;
        p_sisaHarian = (sisaHarian / 80000) * 100;

        totalMakan += makan; totalTransport += transport; totalBelanja += belanja;
        totalMingguan += totalHarian; sisaMingguan += sisaHarian;

        System.out.println("\n--------------------------------------------------------------------------");
        System.out.println("                     RINCIAN PERHITUNGAN HARI KE-3                        ");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Makan     = Rp." + makan + " / Rp.20,000 (Maks) -> (" + makan + " / 80000) x 100 = " + p_makan + "%");
        System.out.println("Transport = Rp." + transport + " / Rp.10,000 (Maks) -> (" + transport + " / 80000) x 100 = " + p_transport + "%");
        System.out.println("Belanja   = Rp." + belanja + " / Rp.50,000 (Maks) -> (" + belanja + " / 80000) x 100 = " + p_belanja + "%");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Total Pengeluaran Hari ke-3 : Rp." + totalHarian + " (" + p_totalHarian + "%)");
        System.out.println("Sisa Budget Hari ke-3       : Rp." + sisaHarian + " (" + p_sisaHarian + "%)");
        System.out.println("==========================================================================\n");

        // ========================= HARI KE-4 =========================
        System.out.println(">>> INPUT DATA HARI KE-4");
        System.out.print("Makan     (Maks Rp.20000) : Rp."); makan = input.nextDouble();
        System.out.print("Transport (Maks Rp.10000) : Rp."); transport = input.nextDouble();
        System.out.print("Belanja   (Maks Rp.50000) : Rp."); belanja = input.nextDouble();

        totalHarian = makan + transport + belanja;
        sisaHarian = 80000 - totalHarian;
        p_makan = (makan / 80000) * 100;
        p_transport = (transport / 80000) * 100;
        p_belanja = (belanja / 80000) * 100;
        p_totalHarian = (totalHarian / 80000) * 100;
        p_sisaHarian = (sisaHarian / 80000) * 100;

        totalMakan += makan; totalTransport += transport; totalBelanja += belanja;
        totalMingguan += totalHarian; sisaMingguan += sisaHarian;

        System.out.println("\n--------------------------------------------------------------------------");
        System.out.println("                     RINCIAN PERHITUNGAN HARI KE-4                        ");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Makan     = Rp." + makan + " / Rp.20,000 (Maks) -> (" + makan + " / 80000) x 100 = " + p_makan + "%");
        System.out.println("Transport = Rp." + transport + " / Rp.10,000 (Maks) -> (" + transport + " / 80000) x 100 = " + p_transport + "%");
        System.out.println("Belanja   = Rp." + belanja + " / Rp.50,000 (Maks) -> (" + belanja + " / 80000) x 100 = " + p_belanja + "%");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Total Pengeluaran Hari ke-4 : Rp." + totalHarian + " (" + p_totalHarian + "%)");
        System.out.println("Sisa Budget Hari ke-4       : Rp." + sisaHarian + " (" + p_sisaHarian + "%)");
        System.out.println("==========================================================================\n");

        // ========================= HARI KE-5 =========================
        System.out.println(">>> INPUT DATA HARI KE-5");
        System.out.print("Makan     (Maks Rp.20000) : Rp."); makan = input.nextDouble();
        System.out.print("Transport (Maks Rp.10000) : Rp."); transport = input.nextDouble();
        System.out.print("Belanja   (Maks Rp.50000) : Rp."); belanja = input.nextDouble();

        totalHarian = makan + transport + belanja;
        sisaHarian = 80000 - totalHarian;
        p_makan = (makan / 80000) * 100;
        p_transport = (transport / 80000) * 100;
        p_belanja = (belanja / 80000) * 100;
        p_totalHarian = (totalHarian / 80000) * 100;
        p_sisaHarian = (sisaHarian / 80000) * 100;

        totalMakan += makan; totalTransport += transport; totalBelanja += belanja;
        totalMingguan += totalHarian; sisaMingguan += sisaHarian;

        System.out.println("\n--------------------------------------------------------------------------");
        System.out.println("                     RINCIAN PERHITUNGAN HARI KE-5                        ");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Makan     = Rp." + makan + " / Rp.20,000 (Maks) -> (" + makan + " / 80000) x 100 = " + p_makan + "%");
        System.out.println("Transport = Rp." + transport + " / Rp.10,000 (Maks) -> (" + transport + " / 80000) x 100 = " + p_transport + "%");
        System.out.println("Belanja   = Rp." + belanja + " / Rp.50,000 (Maks) -> (" + belanja + " / 80000) x 100 = " + p_belanja + "%");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Total Pengeluaran Hari ke-5 : Rp." + totalHarian + " (" + p_totalHarian + "%)");
        System.out.println("Sisa Budget Hari ke-5       : Rp." + sisaHarian + " (" + p_sisaHarian + "%)");
        System.out.println("==========================================================================\n");

        // ========================= HARI KE-6 =========================
        System.out.println(">>> INPUT DATA HARI KE-6");
        System.out.print("Makan     (Maks Rp.20000) : Rp."); makan = input.nextDouble();
        System.out.print("Transport (Maks Rp.10000) : Rp."); transport = input.nextDouble();
        System.out.print("Belanja   (Maks Rp.50000) : Rp."); belanja = input.nextDouble();

        totalHarian = makan + transport + belanja;
        sisaHarian = 80000 - totalHarian;
        p_makan = (makan / 80000) * 100;
        p_transport = (transport / 80000) * 100;
        p_belanja = (belanja / 80000) * 100;
        p_totalHarian = (totalHarian / 80000) * 100;
        p_sisaHarian = (sisaHarian / 80000) * 100;

        totalMakan += makan; totalTransport += transport; totalBelanja += belanja;
        totalMingguan += totalHarian; sisaMingguan += sisaHarian;

        System.out.println("\n--------------------------------------------------------------------------");
        System.out.println("                     RINCIAN PERHITUNGAN HARI KE-6                        ");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Makan     = Rp." + makan + " / Rp.20,000 (Maks) -> (" + makan + " / 80000) x 100 = " + p_makan + "%");
        System.out.println("Transport = Rp." + transport + " / Rp.10,000 (Maks) -> (" + transport + " / 80000) x 100 = " + p_transport + "%");
        System.out.println("Belanja   = Rp." + belanja + " / Rp.50,000 (Maks) -> (" + belanja + " / 80000) x 100 = " + p_belanja + "%");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Total Pengeluaran Hari ke-6 : Rp." + totalHarian + " (" + p_totalHarian + "%)");
        System.out.println("Sisa Budget Hari ke-6       : Rp." + sisaHarian + " (" + p_sisaHarian + "%)");
        System.out.println("==========================================================================\n");

        // ========================= HARI KE-7 =========================
        System.out.println(">>> INPUT DATA HARI KE-7");
        System.out.print("Makan     (Maks Rp.20000) : Rp."); makan = input.nextDouble();
        System.out.print("Transport (Maks Rp.10000) : Rp."); transport = input.nextDouble();
        System.out.print("Belanja   (Maks Rp.50000) : Rp."); belanja = input.nextDouble();

        totalHarian = makan + transport + belanja;
        sisaHarian = 80000 - totalHarian;
        p_makan = (makan / 80000) * 100;
        p_transport = (transport / 80000) * 100;
        p_belanja = (belanja / 80000) * 100;
        p_totalHarian = (totalHarian / 80000) * 100;
        p_sisaHarian = (sisaHarian / 80000) * 100;

        totalMakan += makan; totalTransport += transport; totalBelanja += belanja;
        totalMingguan += totalHarian; sisaMingguan += sisaHarian;

        System.out.println("\n--------------------------------------------------------------------------");
        System.out.println("                     RINCIAN PERHITUNGAN HARI KE-7                        ");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Makan     = Rp." + makan + " / Rp.20,000 (Maks) -> (" + makan + " / 80000) x 100 = " + p_makan + "%");
        System.out.println("Transport = Rp." + transport + " / Rp.10,000 (Maks) -> (" + transport + " / 80000) x 100 = " + p_transport + "%");
        System.out.println("Belanja   = Rp." + belanja + " / Rp.50,000 (Maks) -> (" + belanja + " / 80000) x 100 = " + p_belanja + "%");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Total Pengeluaran Hari ke-7 : Rp." + totalHarian + " (" + p_totalHarian + "%)");
        System.out.println("Sisa Budget Hari ke-7       : Rp." + sisaHarian + " (" + p_sisaHarian + "%)");
        System.out.println("==========================================================================\n");

        // ========================= LAPORAN AKHIR MINGGUAN =========================
        System.out.println("==========================================================================");
        System.out.println("                    LAPORAN REKAPAN TOTAL 1 MINGGU                        ");
        System.out.println("==========================================================================");
        System.out.println("1. Total Akumulasi Makan     : Rp." + totalMakan);
        System.out.println("2. Total Akumulasi Transport : Rp." + totalTransport);
        System.out.println("3. Total Akumulasi Belanja   : Rp." + totalBelanja);
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("TOTAL PENGELUARAN      : Rp." + totalMingguan);
        System.out.println("TOTAL SISA BUDGET      : Rp." + sisaMingguan);
        System.out.println("==========================================================================");

        input.close();
    }
}