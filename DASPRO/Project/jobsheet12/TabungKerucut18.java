
import java.util.Scanner;

public class TabungKerucut18 {

    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }

    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    static double luasPermukaanTabung(double r, double t) {
        return 2 * Math.PI * r * (r + t);
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;
        double r, t;

        do {
            System.out.println("\n=== MENU BANGUN RUANG ===");
            System.out.println("1. Volume Tabung");
            System.out.println("2. Luas Permukaan Tabung");
            System.out.println("3. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            if (pilihan >= 1 && pilihan <= 3) {
                System.out.print("Masukkan jari-jari: ");
                r = sc.nextDouble();

                System.out.print("Masukkan tinggi: ");
                t = sc.nextDouble();

                switch (pilihan) {
                    case 1:
                        System.out.println("Volume Tabung: "
                                + volumeTabung(r, t));
                        break;

                    case 2:
                        System.out.println("Luas Permukaan Tabung: "
                                + luasPermukaanTabung(r, t));
                        break;

                    case 3:
                        System.out.println("Volume Kerucut: "
                                + volumeKerucut(r, t));
                        break;
                }
            } else if (pilihan != 0) {
                System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 0);

        sc.close();
    }
}
