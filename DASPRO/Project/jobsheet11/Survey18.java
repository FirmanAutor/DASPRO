import java.util.Scanner;
public class Survey18 {
    public static void main(String[] args) {
        final int JUMLAH_RESPONDEN = 10;
        final int JUMLAH_PERTANYAAN = 6;
        Scanner sc = new Scanner(System.in);
        int[][] jawaban = new int[JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN];

        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            System.out.println("Responden ke-" + (i + 1));

            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                System.out.print("Jawaban pertanyaan ke-" + (j + 1) + " (1-5): ");
                jawaban[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            double total = 0;

            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                total += jawaban[i][j];
            }

            System.out.println("Rata-rata responden ke-" + (i + 1) + ": "
                    + total / JUMLAH_PERTANYAAN);
        }
        for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
            double total = 0;

            for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
                total += jawaban[i][j];
            }

            System.out.println("Rata-rata pertanyaan ke-" + (j + 1) + ": "
                    + total / JUMLAH_RESPONDEN);
        }
        double totalSemua = 0;

        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                totalSemua += jawaban[i][j];
            }
        }
        System.out.println("Rata-rata keseluruhan: "
                + totalSemua / (JUMLAH_RESPONDEN * JUMLAH_PERTANYAAN));
    }
}