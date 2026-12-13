public class Percobaan1 {

    static int faktorialRekursif(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * faktorialRekursif(n - 1);
        }
    }

    static int faktorialIteratif(int n) {
        int faktor = 1;

        for (int i = n; i >= 1; i--) {
            faktor = faktor * i;
        }

        return faktor;
    }

    public static void main(String[] args) {
        int n = 5;

        System.out.println("Faktorial Rekursif: " + faktorialRekursif(n));
        System.out.println("Faktorial Iteratif: " + faktorialIteratif(n));
    }
}
