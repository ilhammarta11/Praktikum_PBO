package PraktikumPBO;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class HitungBuah {
        public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("=== Program Menghitung Total Buah yang Dibeli ===");

        System.out.print("Masukkan jumlah buah mangga yang dibeli (pcs): ");
        int mangga = Integer.parseInt(br.readLine());

        System.out.print("Masukkan jumlah buah jambu yang dibeli untuk satu tetangga (pcs): ");
        int jambuPerTetangga = Integer.parseInt(br.readLine());

        System.out.print("Masukkan jumlah tetangga yang diberi buah jambu: ");
        int jumlahTetangga = Integer.parseInt(br.readLine());

        System.out.print("Masukkan jumlah buah mangga busuk yang dikembalikan (pcs): ");
        int manggaBusuk = Integer.parseInt(br.readLine());

        // Hitung total buah jambu dan mangga yang masih baik
        int totalJambu = jambuPerTetangga * jumlahTetangga;
        int totalMangga = mangga - manggaBusuk;

        int totalSemuaBuah = totalJambu + totalMangga;

        System.out.println("---------------------------------------------");
        System.out.println("Total buah mangga yang masih baik : " + totalMangga + " pcs");
        System.out.println("Total buah jambu yang dibeli       : " + totalJambu + " pcs");
        System.out.println("=============================================");
        System.out.println("Total seluruh buah yang dibeli     : " + totalSemuaBuah + " pcs");
        System.out.println("---------------------------------------------");
    }

}
