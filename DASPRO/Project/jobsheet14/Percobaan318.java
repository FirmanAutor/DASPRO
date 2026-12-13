import java.util.Scanner;

public class Percobaan3 {

    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return saldo;
        } else {
            return 1.11 * hitungLaba(saldo, tahun - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah saldo awal: ");
        double saldoAwal = sc.nextDouble();

        System.out.print("Lamanya investasi (tahun): ");
        int tahun = sc.nextInt();

        if (tahun < 0) {
            System.out.println("Lama investasi tidak boleh negatif.");
        } else {
            System.out.print("Jumlah saldo setelah " + tahun + " tahun: Rp");
            System.out.printf(java.util.Locale.US, "%.2f%n", hitungLaba(saldoAwal, tahun));
        }

        sc.close();
    }
}
