import java.util.Scanner;

public class Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        float makan, transport, belanja;
        float total, p_makan, p_transport, p_belanja;

        // ===== S1 (INPUT) =====
        System.out.print("Masukkan makan: ");
        makan = input.nextFloat();
        System.out.print("Masukkan transport: ");
        transport = input.nextFloat();
        System.out.print("Masukkan belanja: ");
        belanja = input.nextFloat();

        // ===== P1 (PROSES) =====
        total = makan + transport + belanja;

        p_makan = (makan / total) * 100;
        p_transport = (transport / total) * 100;
        p_belanja = (belanja / total) * 100;

        // ===== S2 (OUTPUT) =====
        System.out.println("\n=== HASIL ===");
        System.out.println("Total Pengeluaran : " + total);
        System.out.println("Persentase Makan      : " + p_makan + "%");
        System.out.println("Persentase Transport : " + p_transport + "%");
        System.out.println("Persentase Belanja   : " + p_belanja + "%");
        input.close();
    }

}
