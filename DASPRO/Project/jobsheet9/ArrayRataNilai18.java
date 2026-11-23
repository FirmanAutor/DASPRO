import java.util.Scanner;
public class ArrayRataNilai18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = sc.nextInt();

        if (jumlah <= 0) {
            System.out.println("Jumlah mahasiswa harus lebih dari 0.");
            sc.close();
            return;
        }
        int nilaiMhs[] = new int[jumlah];
        int total = 0;
        double rata;
        int jumlahLulus = 0;
        for (int i = 0; i < nilaiMhs.length; i++) {
            System.out.print("Masukan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiMhs[i] = sc.nextInt();

            if (nilaiMhs[i] > 70) {
                jumlahLulus++;
            }

            total += nilaiMhs[i];
        }
        rata = (double) total / nilaiMhs.length;

        System.out.println("Total Nilai: " + total);
        System.out.println("Rata-rata: " + rata);
        int tertinggi = nilaiMhs[0];
        int terendah = nilaiMhs[0];

        for (int i = 1; i < nilaiMhs.length; i++) {
            if (nilaiMhs[i] > tertinggi) {
                tertinggi = nilaiMhs[i];
            }

            if (nilaiMhs[i] < terendah) {
                terendah = nilaiMhs[i];
            }
        }
        System.out.println("Jumlah mahasiswa lulus: " + jumlahLulus);
        System.out.println("Nilai tertinggi: " + tertinggi);
        System.out.println("Nilai terendah: " + terendah);

        if (rata >= 85) {
            System.out.println("Predikat kelas: SANGAT BAIK");
        } else if (rata >= 70) {
            System.out.println("Predikat kelas: BAIK");
        } else {
            System.out.println("Predikat kelas: PERLU PENDAMPINGAN");
        }
        sc.close();
    }
}

