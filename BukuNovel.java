package PraktikumPBO;
import java.util.Scanner;

public class BukuNovel {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Program Menghitung Waktu Percetakan Novel ===");
        
        // Input data dari user
        System.out.print("Masukkan jumlah novel yang akan dicetak: ");
        int jumlahNovel = input.nextInt();
        
        System.out.print("Masukkan tebal (jumlah lembar) per novel: ");
        int tebalNovel = input.nextInt();
        
        // Kecepatan mesin = 1 lembar per detik
        int totalLembar = jumlahNovel * tebalNovel;
        long totalDetik = totalLembar; // karena 1 lembar = 1 detik
        
        // Hitung konversi waktu
        long hari = totalDetik / (24 * 3600);
        long sisaDetik = totalDetik % (24 * 3600);
        
        long jam = sisaDetik / 3600;
        sisaDetik %= 3600;
        
        long menit = sisaDetik / 60;
        long detik = sisaDetik % 60;
        
        // Output hasil
        System.out.println("--------------------------------------------");
        System.out.println("Total lembar dicetak : " + totalLembar + " lembar");
        System.out.println("Kecepatan mesin      : 1 lembar/detik");
        System.out.println("--------------------------------------------");
        System.out.println("Waktu yang dibutuhkan:");
        System.out.println(hari + " hari " + jam + " jam " + menit + " menit " + detik + " detik");
        System.out.println("--------------------------------------------");
    }
}

    
