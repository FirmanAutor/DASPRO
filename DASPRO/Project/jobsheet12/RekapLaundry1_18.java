
import java.util.Scanner;

public class RekapLaundry1_18 {

    static String[] layanan = {
        "Cuci Kering",
        "Cuci Setrika",
        "Setrika Saja",
        "Express"
    };

    static int[] harga = {6000, 8000, 5000, 12000};

    static String[] hari = {
        "Senin", "Selasa", "Rabu",
        "Kamis", "Jumat", "Sabtu"
    };

    static void inputData(int[][] data) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < data.length; i++) {
            System.out.println("\n" + layanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat cucian hari "
                        + hari[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilData(int[][] data) {
        System.out.println("\nREKAP BERAT CUCIAN");

        System.out.printf("%-18s", "Layanan");

        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%-10s", hari[j]);
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s", layanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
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

    static void layananTertinggi(int[][] data) {
        int terbesar = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i)
                    > totalPerLayanan(data, terbesar)) {
                terbesar = i;
            }
        }

        System.out.println("\nLayanan dengan berat tertinggi: "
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

    static void hitungPendapatan(int[][] data) {
        int totalPendapatan = 0;

        System.out.println("\nPENDAPATAN LAUNDRY");

        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];

            System.out.println(layanan[i] + ": Rp" + pendapatan);

            totalPendapatan += pendapatan;
        }

        System.out.println("Total Pendapatan: Rp"
                + totalPendapatan);
    }

    public static void main(String[] args) {
        int[][] data = new int[4][6];

        inputData(data);

        tampilData(data);

        for (int i = 0; i < data.length; i++) {
            System.out.println("\nTotal " + layanan[i] + ": "
                    + totalPerLayanan(data, i) + " kg");
        }

        layananTertinggi(data);

        int tersibuk = hariTersibuk(data);

        System.out.println("\nHari tersibuk: " + hari[tersibuk]);

        hitungPendapatan(data);
    }
}
