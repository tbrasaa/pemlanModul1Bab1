package praktikum1;

public class Mobil {
    private String noPlat;
    private String warna;
    private String manufaktur;
    private int kecepatanKmh;
    private double kecepatanMs;
    private double waktu;
    private double waktuSecond;
    private double jarak;

    public void setNoPlat(String s) {
        noPlat = s;
    }
    public void setWarna(String s) {
        warna = s;
    }
    public void setManufaktur(String s) {
        manufaktur = s;
    }
    private double rubahKecepatan(int kmh) {
        return (kmh * 1000) / 3600;
    }
    public void setKecepatan(int i) {
        kecepatanKmh = i;
        kecepatanMs = rubahKecepatan(i);
    }
    private double rubahSekond(double d) {
        return d * 3600;
    }
    public void setWaktu(double jam) {
        waktu = jam;
        waktuSecond = rubahSekond(jam);
    }
    public double hitungJarak() {
        jarak = kecepatanKmh * waktu;
        return jarak;
    }
    public void displayMessage() {
        System.out.println("Mobil anda adalah bermerek " + manufaktur);
        System.out.println("Mempunyai nomor plat " + noPlat);
        System.out.println("Serta memiliki warna " + warna);
        System.out.println("Dan mampu menempuh kecepatan " + kecepatanKmh + " km/jam");
        System.out.println("Kecepatan dalam m/s: " + kecepatanMs + " m/s");
        System.out.println("Dengan waktu tempuh " + waktu + " jam");
        System.out.println("Waktu tempuh dalam sekon: " + waktuSecond + " detik");

        double jarakTempuh = hitungJarak();
        System.out.println("Jarak yang ditempuh: " + jarakTempuh + " km");
    }
}