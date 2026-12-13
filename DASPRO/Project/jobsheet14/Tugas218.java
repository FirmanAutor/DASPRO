import java.util.Scanner;
import java.util.Locale;

public class Tugas2 {

    static double hitungDiskonBertingkat(double harga, int jumlahTahap,
            int tahapSekarang) {
        if (tahapSekarang > jumlahTahap) {
            return harga;
        } else {
            double hargaBaru = harga * 0.90;
            System.out.printf(Locale.US,
                    "Harga setelah diskon tahap %d: Rp%.2f%n",
                    tahapSekarang, hargaBaru);

            return hitungDiskonBertingkat(
                    hargaBaru, jumlahTahap, tahapSekarang + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();

        System.out.print("Masukkan jumlah tahapan diskon: ");
        int jumlahTahap = sc.nextInt();

        if (hargaAwal < 0 || jumlahTahap < 0) {
            System.out.println("Harga dan jumlah tahapan tidak boleh negatif.");
        } else {
            System.out.println();
            double hargaAkhir = hitungDiskonBertingkat(
                    hargaAwal, jumlahTahap, 1);
            System.out.printf(Locale.US, "\nHarga akhir: Rp%.2f%n", hargaAkhir);
        }

        sc.close();
    }
}
