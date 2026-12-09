import java.util.Scanner;
public class HitungBalok18 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukan Panjang: ");
        p=sc.nextInt();

        System.out.println("Masukan lebar: ");
        l=sc.nextInt();

        System.out.println("Masukan tinggi: ");
        t=sc.nextInt();

        L=p*l;
        System.out.println("Luas Persegi Panjang adalah: " + L);

        vol=p*l*t;
        System.out.println("Volume Balok Adalah: " + vol);
    }
}
