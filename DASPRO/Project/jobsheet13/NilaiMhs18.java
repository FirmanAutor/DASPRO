import java.util.Scanner;
import java.util.Locale;

public class NilaiMhs18 {

    static double hitungNilaiAkhir(double kuis, double uts,
            double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts)
                + (0.30 * uas) + (0.20 * rataTugas);
    }

    static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String tambah;

        do {
            System.out.print("\nNama mahasiswa: ");
            String nama = sc.nextLine();

            System.out.print("Nilai Kuis (0-100): ");
            double kuis = sc.nextDouble();
            while (kuis < 0 || kuis > 100) {
                System.out.println("Nilai tidak valid, masukkan ulang!");
                System.out.print("Nilai Kuis (0-100): ");
                kuis = sc.nextDouble();
            }

            System.out.print("Nilai UTS (0-100): ");
            double uts = sc.nextDouble();
            while (uts < 0 || uts > 100) {
                System.out.println("Nilai tidak valid, masukkan ulang!");
                System.out.print("Nilai UTS (0-100): ");
                uts = sc.nextDouble();
            }

            System.out.print("Nilai UAS (0-100): ");
            double uas = sc.nextDouble();
            while (uas < 0 || uas > 100) {
                System.out.println("Nilai tidak valid, masukkan ulang!");
                System.out.print("Nilai UAS (0-100): ");
                uas = sc.nextDouble();
            }

            double totalTugas = 0;

            for (int i = 0; i < 5; i++) {
                System.out.print("Nilai Tugas ke-" + (i + 1) + " (0-100): ");
                double nilaiTugas = sc.nextDouble();

                while (nilaiTugas < 0 || nilaiTugas > 100) {
                    System.out.println("Nilai tidak valid, masukkan ulang!");
                    System.out.print("Nilai Tugas ke-" + (i + 1) + " (0-100): ");
                    nilaiTugas = sc.nextDouble();
                }

                totalTugas += nilaiTugas;
            }

            double rataTugas = totalTugas / 5;
            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

            System.out.printf(Locale.US, "Nilai Akhir %s: %.2f%n", nama, nilaiAkhir);
            System.out.println("Status: " + status);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            sc.nextLine();
            System.out.print("Tambah mahasiswa? (y/t): ");
            tambah = sc.nextLine();

        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\nREKAP NILAI MAHASISWA");
        System.out.println("Jumlah mahasiswa: " + jumlahMahasiswa);
        System.out.println("Jumlah lulus: " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }
}
