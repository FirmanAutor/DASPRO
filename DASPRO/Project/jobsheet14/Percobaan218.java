import java.util.Scanner;

public class Percobaan2 {

    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return 1;
        } else {
            return x * hitungPangkat(x, y - 1);
        }
    }

    static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;

        for (int i = 0; i < y; i++) {
            hasil = hasil * x;
        }

        return hasil;
    }

    static void cetakDeretPangkat(int x, int y) {
        if (y == 0) {
            System.out.print("1");
        } else {
            for (int i = 1; i <= y; i++) {
                System.out.print(x);
                if (i < y) {
                    System.out.print("x");
                }
            }
            System.out.print("x1");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Bilangan yang dihitung: ");
        int bilangan = sc.nextInt();

        System.out.print("Pangkat: ");
        int pangkat = sc.nextInt();

        if (pangkat < 0) {
            System.out.println("Pangkat harus bernilai 0 atau lebih.");
        } else {
            int hasilRekursif = hitungPangkat(bilangan, pangkat);
            int hasilIteratif = hitungPangkatIteratif(bilangan, pangkat);

            System.out.print("Perhitungan: ");
            cetakDeretPangkat(bilangan, pangkat);
            System.out.println(" = " + hasilRekursif);

            System.out.println("Hasil Rekursif: " + hasilRekursif);
            System.out.println("Hasil Iteratif: " + hasilIteratif);
        }

        sc.close();
    }
}
