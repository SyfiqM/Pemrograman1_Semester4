//Latihan Pertemuan 7 (di Kampus)

package SourcePackage.Latihan;

import java.util.Scanner;

public class P7Latihan1{
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        String nama="", jurusan="", reg="";
        int pilih_reg=0;
        int pilih;

        System.out.println("Input Pilihan (1):");
        pilih = input.nextInt();
        input.nextLine();

        if(pilih == 1){
            System.out.println("Masukkan Nama :");
            nama = input.nextLine();
            jurusan = "TI";
            System.out.println("1 = Reg A");
            System.out.println("2 = Reg B");
            System.out.println("3 = Reg C");
            System.out.println("4 = Reg D");
            System.out.println("default = A");

            pilih_reg = input.nextInt();

            switch (pilih_reg){
            case 1: reg = "reg a";
            break;
            case 2 : reg = "reg b";
            break;
            case 3 : reg = "reg ck";
            break;
            case 4 : reg = "reg cs";
            break;
            default: reg = "A";
            break;
            }
        
        }else{
            System.out.println("Proses Tidak Berhasil");
            return;
        }
    System.out.println("nama : " + nama);
    System.out.println("Jurusan = " + jurusan);
    System.out.println("Reguler = " + reg);
    System.out.println("Proses End");
     
    }
}
