package PraktikumPBO;
import java.util.Scanner;
        
public class GayaSentripetal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Program Menghitung Gaya Sentripetal ===");
        
        System.out.print("Masukkan massa benda (kg): ");
        double m = input.nextDouble();
        
        System.out.print("Masukkan kecepatan benda (m/s): ");
        double v = input.nextDouble();
        
        System.out.print("Masukkan jari-jari lintasan (m): ");
        double r = input.nextDouble();
        
        // Rumus Fc = m * v^2 / r
        double Fc = (m * v * v) / r;
        
        System.out.println("-------------------------------------------");
        System.out.println("Gaya Sentripetal (Fc) = " + Fc + " Newton");
        System.out.println("-------------------------------------------");
    }
    
}
