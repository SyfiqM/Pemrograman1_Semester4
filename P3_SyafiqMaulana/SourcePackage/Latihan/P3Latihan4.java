// Latihan (modul 3 E-learning)

package SourcePackage.Latihan;

import javax.swing.JOptionPane;

public class P3Latihan4 {
    public static void main(String[] args) {
        String nama = "";
        nama = JOptionPane.showInputDialog("Ketik nama anda: ");
        String msg = "Hello " + nama + "\nLanjutkan belajarnya pasti menjadi programmer Java !";
        JOptionPane.showMessageDialog(null, msg);
    }
}
