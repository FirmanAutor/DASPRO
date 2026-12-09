
import java.util.Scanner;

public class BankSampah18 {

    static double[] inputSetoran(int n) {
        Scanner sc = new Scanner(System.in);
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan setoran nasabah ke-" 
                    + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }

        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\nDaftar Setoran Nasabah:");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah " + (i + 1)
                    + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;

        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }

        return total;
    }

    static double hitungSaldo(double berat, double harga) {
        return berat * harga;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int indeks = 0;

        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeks]) {
                indeks = i;
            }
        }

        return indeks;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah nasabah: ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(n);

        tampilSetoran(setoran);

        System.out.println("\nTotal Setoran: "
                + totalSetoran(setoran) + " kg");

        System.out.println("\nSaldo Setiap Nasabah:");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah " + (i + 1)
                    + ": Rp" + hitungSaldo(setoran[i], 3000));
        }

        int terbesar = nasabahTerbanyak(setoran);

        System.out.println("\nNasabah dengan Setoran Terbesar: "
                + (terbesar + 1));

        System.out.println("Berat Setoran Terbesar: "
                + setoran[terbesar] + " kg");

        sc.close();
    }
}
