package PraktikumPBO;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class ScannerBuffer {
     public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("=== Contoh Input Menggunakan Scanner ===");
        System.out.print("Masukkan Nama     : ");
        String nama1 = sc.nextLine();

        System.out.print("Masukkan Umur     : ");
        int umur1 = sc.nextInt();
        sc.nextLine(); // membersihkan newline

        System.out.println("\nHasil dari Scanner:");
        System.out.println("Nama : " + nama1);
        System.out.println("Umur : " + umur1);

        System.out.println("\n=== Contoh Input Menggunakan BufferedReader ===");
        System.out.print("Masukkan Nama     : ");
        String nama2 = br.readLine();

        System.out.print("Masukkan Umur     : ");
        int umur2 = Integer.parseInt(br.readLine());

        System.out.println("\nHasil dari BufferedReader:");
        System.out.println("Nama : " + nama2);
        System.out.println("Umur : " + umur2);
    }
    
}
