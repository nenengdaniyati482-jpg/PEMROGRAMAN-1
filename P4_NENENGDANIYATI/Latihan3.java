import java.util.Scanner;

public class Latihan3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        float makan, transport, belanja;
        float total, diskon, bayar;

        // ===== S1 (INPUT) =====
        System.out.print("Masukkan makan: ");
        makan = input.nextFloat();
        System.out.print("Masukkan transport: ");
        transport = input.nextFloat();
        System.out.print("Masukkan belanja: ");
        belanja = input.nextFloat();

        // ===== P1 (PROSES) =====
        total = makan + transport + belanja;
        diskon = total * 10 / 100;
        bayar = total - diskon;

        // ===== S2 (OUTPUT) =====
        System.out.println("\n=== HASIL ===");
        System.out.println("Total sebelum diskon : " + total);
        System.out.println("Diskon (10%)         : " + diskon);
        System.out.println("Total setelah diskon : " + bayar);
        input.close();
    }
}