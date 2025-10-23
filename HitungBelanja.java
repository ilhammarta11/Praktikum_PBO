package PraktikumPBO;
import java.io.DataInputStream;
import java.io.IOException;

public class HitungBelanja {
    public static void main(String[] args) throws IOException {
        DataInputStream input = new DataInputStream(System.in);
        
        // Input data dari user
        System.out.print("Nama             : ");
        String nama = input.readLine();
        
        System.out.print("Total Belanja    : ");
        double totalBelanja = Double.parseDouble(input.readLine());
        
        System.out.print("Diskon (%)       : ");
        double diskon = Double.parseDouble(input.readLine());
        
        // Proses perhitungan
        double totalDiskon = totalBelanja * (diskon / 100);
        double total = totalBelanja - totalDiskon;
        
        System.out.print("Bayar            : ");
        double bayar = Double.parseDouble(input.readLine());
        
        double kembalian = bayar - total;
        
        // Output hasil
        System.out.println("\n========= STRUK PEMBAYARAN =========");
        System.out.println("Nama        : " + nama);
        System.out.println("Total Belanja: Rp " + totalBelanja);
        System.out.println("Diskon      : " + diskon + "%");
        System.out.println("Total Bayar : Rp " + total);
        System.out.println("Uang Bayar  : Rp " + bayar);
        System.out.println("Kembalian   : Rp " + kembalian);
        System.out.println("====================================");
    
    }
    
}
