public class Percobaan3Modifikasi {

    static double hitungLaba(double saldo, int tahun, double persenLaba) {
        if (tahun == 0) {
            return saldo;
        } else {
            return (1 + persenLaba / 100)
                    * hitungLaba(saldo, tahun - 1, persenLaba);
        }
    }

    public static void main(String[] args) {
        double saldoAwal = 100000;
        int tahun = 3;
        double[] persentase = {5, 10};

        for (double persen : persentase) {
            double saldoAkhir = hitungLaba(saldoAwal, tahun, persen);
            System.out.printf(java.util.Locale.US,
                    "Saldo setelah %d tahun dengan laba %.0f%%: Rp%.2f%n",
                    tahun, persen, saldoAkhir);
        }
    }
}
