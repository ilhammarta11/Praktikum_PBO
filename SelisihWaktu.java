package PraktikumPBO;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Scanner;

public class SelisihWaktu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Menghitung Selisih Waktu ===");

        // Input waktu pertama
        System.out.print("Masukkan waktu pertama (HH:mm:ss): ");
        String waktu1 = input.nextLine();

        // Input waktu kedua
        System.out.print("Masukkan waktu kedua (HH:mm:ss): ");
        String waktu2 = input.nextLine();

        // Konversi string ke LocalTime
        LocalTime t1 = LocalTime.parse(waktu1);
        LocalTime t2 = LocalTime.parse(waktu2);

        // Hitung selisih waktu dengan Duration
        Duration durasi = Duration.between(t1, t2);

        // Ambil total jam, menit, dan detik
        long detik = durasi.getSeconds();
        long jam = detik / 3600;
        long menit = (detik % 3600) / 60;
        long sisaDetik = detik % 60;

        // Jika waktu kedua lebih kecil dari waktu pertama (hari berikutnya)
        if (detik < 0) {
            durasi = Duration.between(t2, t1);
            detik = durasi.getSeconds();
            jam = detik / 3600;
            menit = (detik % 3600) / 60;
            sisaDetik = detik % 60;
            System.out.println("\nWaktu kedua terjadi pada hari berikutnya.");
        }

        System.out.println("------------------------------------");
        System.out.println("Selisih waktu adalah: " + jam + " jam " + menit + " menit " + sisaDetik + " detik");
        System.out.println("------------------------------------");
    }
    
}
