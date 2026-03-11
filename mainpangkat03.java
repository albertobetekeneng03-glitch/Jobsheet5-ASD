import java.util.Scanner;

public class mainpangkat03 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen: ");
        int elemen = sc.nextInt();

        pangkat03[] png = new pangkat03[elemen];
        for (int i = 0; i < elemen; i++) {

            System.out.print("Masukkan nilai yang dipangkatkan: ");
            int nilai = sc.nextInt();
            System.out.print("Masukkan nilai pangkat: ");
            int pangkat = sc.nextInt();
            png[i] = new pangkat03(nilai, pangkat);
        }

        System.out.println("Hasil Pangkat Brute Force");
        for (int i = 0; i < elemen; i++) {
            System.out.println(png[i].pangkatBF(png[i].nilai, png[i].pangkat));
        }

        System.out.println("Hasil Pangkat Divide Conquer");
        for (int i = 0; i < elemen; i++) {
            System.out.println(png[i].pangkatDC(png[i].nilai, png[i].pangkat));
        }
    }
}