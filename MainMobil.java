package praktikum1;

import java.util.Scanner;

public class MainMobil {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Mobil m1 = new Mobil();
        System.out.println("==== Input Data Mobil 1 ====");
        System.out.print("Masukkan noPlat: ");
        String noPlat1 = input.nextLine();
        m1.setNoPlat(noPlat1);

        System.out.print("Masukkan warna: ");
        String warna1 = input.nextLine();
        m1.setWarna(warna1);

        System.out.print("Masukkan manufaktur: ");
        String manufaktur1 = input.nextLine();
        m1.setManufaktur(manufaktur1);

        System.out.print("Masukkan kecepatan: ");
        int kecepatan1 = input.nextInt();
        m1.setKecepatan(kecepatan1);

        System.out.print("Masukkan waktu tempuh: ");
        double waktu1 = input.nextDouble();
        m1.setWaktu(waktu1);
        input.nextLine(); 

        System.out.println("\n==== Data Mobil 1 ====");
        m1.displayMessage();
        System.out.println("========================");

        Mobil m2 = new Mobil();
        System.out.println("\n==== Input Data Mobil 2 ====");
        System.out.print("Masukkan noPlat: ");
        String noPlat2 = input.nextLine();
        m2.setNoPlat(noPlat2);

        System.out.print("Masukkan warna: ");
        String warna2 = input.nextLine();
        m2.setWarna(warna2);

        System.out.print("Masukkan manufaktur: ");
        String manufaktur2 = input.nextLine();
        m2.setManufaktur(manufaktur2);

        System.out.print("Masukkan kecepatan: ");
        int kecepatan2 = input.nextInt();
        m2.setKecepatan(kecepatan2);

        System.out.print("Masukkan waktu tempuh: ");
        double waktu2 = input.nextDouble();
        m2.setWaktu(waktu2);
        input.nextLine();

        System.out.println("\n==== Data Mobil 2 ====");
        m2.displayMessage();
        System.out.println("========================");

        System.out.println("\n=== Hitung Jarak ===");
        System.out.println("Jarak Mobil 1: " + m1.hitungJarak() + " km");
        System.out.println("Jarak   Mobil 2: " + m2.hitungJarak() + " km");

        System.out.println("\nMobil pada objek m1 di rubah menjadi warna hijau");
        m1.setWarna("Hijau");
        System.out.println("==== Data Mobil 1 Setelah Diubah ====");
        m1.displayMessage();

        input.close();
    }
}
