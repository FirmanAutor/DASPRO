import java.util.Scanner;
public class arrayNilai18 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int nilaiAkhir[] = new int [10];
        int jumlahlulus=0;
        int jumlahtidaklulus=0;
        for (int i=0; i < nilaiAkhir.length; i++) {
            System.out.print("Masukan nilai mahasiswa ke-" + (i+1) + ": ");
            nilaiAkhir[i] = sc.nextInt();
        }
        for (int i = 0; i < nilaiAkhir.length; i++) {
            if (nilaiAkhir[i] > 70) {
            System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilaiAkhir[i] + " (LULUS)");
            jumlahlulus++;
            } else {
                jumlahtidaklulus++;
            }
        }
        System.out.println("Jumlah mahasiswa lulus: " + jumlahlulus);
        System.out.println("Jumlah mahasiswa tidak lulus: " + jumlahtidaklulus);
    }
}

