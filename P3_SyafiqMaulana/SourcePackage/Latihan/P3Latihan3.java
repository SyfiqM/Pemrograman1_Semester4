// Latihan (modul 3 E-learning)

package SourcePackage.Latihan;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class P3Latihan3 {
    public static void main(String[] args) {
        BufferedReader dataIn = new BufferedReader(new InputStreamReader(System.in));
        String nama = "";
        System.out.print("Ketik nama anda : ");
        try {
            nama = dataIn.readLine();
        } catch (IOException e) {
            System.out.println("Ada kesalahan !");
        }
        System.out.println();
        System.out.println("Hello " + nama + "\nLanjutkan belajarnya pasti menjadi programmer Java !");
    }
}
