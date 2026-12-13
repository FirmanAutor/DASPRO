import java.util.Scanner;

public class Pegawai18 {

    static int cariJamTerbanyak(int[] jamKerja) {
        int terbesar = jamKerja[0];

        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbesar) {
                terbesar = jamKerja[i];
            }
        }

        return terbesar;
    }

    static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        if (jumlahPegawai <= 0) {
            System.out.println("Jumlah pegawai harus lebih dari 0.");
            sc.close();
            return;
        }

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];
        int[] totalPerHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\nNama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                int jam = sc.nextInt();

                while (jam < 0 || jam > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    jam = sc.nextInt();
                }

                jamKerja[i][j] = jam;
                totalPerHari[j] += jam;
            }
            sc.nextLine();

            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }

            System.out.println("\nRekap pegawai: " + nama[i]);
            System.out.println("Jam kerja terbanyak dalam sehari: "
                    + cariJamTerbanyak(jamKerja[i]));
            System.out.println("Total jam kerja: " + totalJam);
            System.out.println("Status: " + tentukanStatusLembur(totalJam));
        }

        System.out.println("\nTotal jam kerja seluruh pegawai per hari:");
        int hariTertinggi = 0;

        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + ": " + totalPerHari[j]);

            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }

        System.out.println("Hari dengan total jam kerja tertinggi: Hari ke-"
                + (hariTertinggi + 1));

        sc.close();
    }
}
