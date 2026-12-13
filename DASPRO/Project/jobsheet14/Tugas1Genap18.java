import java.util.Scanner;

public class Tugas1Genap {

    static int jumlahGenapRekursif(int n) {
        if (n == 0) {
            return 0;
        } else {
            return (2 * n) + jumlahGenapRekursif(n - 1);
        }
    }

    static int jumlahGenapIteratif(int n) {
        int total = 0;

        for (int i = 1; i <= n; i++) {
            total = total + (2 * i);
        }

        return total;
    }

    static void cetakDeretGenap(int n) {
        if (n == 0) {
            System.out.print("0");
        } else {
            for (int i = 1; i <= n; i++) {
                System.out.print(2 * i);
                if (i < n) {
                    System.out.print(" + ");
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("N tidak boleh negatif.");
        } else {
            System.out.println("\nRekursif:");
            cetakDeretGenap(n);
            System.out.println(" = " + jumlahGenapRekursif(n));

            System.out.println("\nIteratif:");
            cetakDeretGenap(n);
            System.out.println(" = " + jumlahGenapIteratif(n));
        }

        sc.close();
    }
}
