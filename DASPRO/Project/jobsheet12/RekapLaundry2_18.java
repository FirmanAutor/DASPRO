
import java.util.Scanner;

public class RekapLaundry2_18 {

    static void inputData(Scanner sc, String[] layanan,
            int[] harga, int[][] data) {

        for (int i = 0; i < layanan.length; i++) {
            System.out.print("\nNama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.next();

            System.out.print("Harga per kg: ");
            harga[i] = sc.nextInt();

            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat cucian Hari ke-"
                        + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilData(String[] layanan, int[][] data) {
        System.out.println("\nREKAP BERAT CUCIAN");

        System.out.printf("%-18s", "Layanan");

        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-12s", "Hari ke-" + (j + 1));
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s", layanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-12d", data[i][j]);
            }

            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    static void layananTertinggi(String[] layanan, int[][] data) {
        int terbesar = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i)
                    > totalPerLayanan(data, terbesar)) {
                terbesar = i;
            }
        }

        System.out.println("\nLayanan tertinggi: "
                + layanan[terbesar]);

        System.out.println("Total berat: "
                + totalPerLayanan(data, terbesar) + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int indeks = 0;

        for (int j = 1; j < data[0].length; j++) {
            int totalHari = 0;
            int totalTerbesar = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
                totalTerbesar += data[i][indeks];
            }

            if (totalHari > totalTerbesar) {
                indeks = j;
            }
        }

        return indeks;
    }

    static void hitungPendapatan(String[] layanan,
            int[] harga, int[][] data) {

        int totalPendapatan = 0;

        System.out.println("\nPENDAPATAN LAUNDRY");

        for (int i = 0; i < layanan.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];

            System.out.println(layanan[i] + ": Rp" + pendapatan);

            totalPendapatan += pendapatan;
        }

        System.out.println("Total Pendapatan: Rp"
                + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int nLayanan = sc.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int nHari = sc.nextInt();

        String[] layanan = new String[nLayanan];
        int[] harga = new int[nLayanan];
        int[][] data = new int[nLayanan][nHari];

        inputData(sc, layanan, harga, data);

        tampilData(layanan, data);

        for (int i = 0; i < nLayanan; i++) {
            System.out.println("\nTotal " + layanan[i] + ": "
                    + totalPerLayanan(data, i) + " kg");
        }

        layananTertinggi(layanan, data);

        int tersibuk = hariTersibuk(data);

        System.out.println("\nHari tersibuk: Hari ke-"
                + (tersibuk + 1));

        hitungPendapatan(layanan, harga, data);

        sc.close();
    }
}
