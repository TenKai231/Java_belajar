package java_mandiri.belajar_5;
import java.util.Scanner;
// ABSTRACTION
abstract class BangunRuang {
    private String nama;

    public BangunRuang(String nama) {
        this.nama = nama;
    }

    // Getter dan Setter
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // Method abstrak
    public abstract double hitungVolume();
}

// INHERITANCE + ENCAPSULATION
class Kubus extends BangunRuang {
    private double sisi;

    public Kubus(double sisi) {
        super("Kubus");
        this.sisi = sisi;
    }

    public double getSisi() {
        return sisi;
    }

    public void setSisi(double sisi) {
        if (sisi > 0) this.sisi = sisi;
    }

    @Override
    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}

class Balok extends BangunRuang {
    private double panjang, lebar, tinggi;

    public Balok(double p, double l, double t) {
        super("Balok");
        panjang = p;
        lebar = l;
        tinggi = t;
    }

    public double getPanjang() { return panjang; }
    public void setPanjang(double p) {
        if (p > 0) panjang = p;
    }

    public double getLebar() { return lebar; }
    public void setLebar(double l) {
        if (l > 0) lebar = l;
    }

    public double getTinggi() { return tinggi; }
    public void setTinggi(double t) {
        if (t > 0) tinggi = t;
    }

    @Override
    public double hitungVolume() {
        return panjang * lebar * tinggi;
    }
}

class Tabung extends BangunRuang {
    private double jariJari, tinggi;

    public Tabung(double r, double t) {
        super("Tabung");
        jariJari = r;
        tinggi = t;
    }

    public double getJariJari() { return jariJari; }
    public void setJariJari(double r) {
        if (r > 0) jariJari = r;
    }

    public double getTinggi() { return tinggi; }
    public void setTinggi(double t) {
        if (t > 0) tinggi = t;
    }

    @Override
    public double hitungVolume() {
        return Math.PI * jariJari * jariJari * tinggi;
    }
}

class Kerucut extends BangunRuang {
    private double jariJari, tinggi;

    public Kerucut(double r, double t) {
        super("Kerucut");
        jariJari = r;
        tinggi = t;
    }

    public double getJariJari() { return jariJari; }
    public void setJariJari(double r) {
        if (r > 0) jariJari = r;
    }

    public double getTinggi() { return tinggi; }
    public void setTinggi(double t) {
        if (t > 0) tinggi = t;
    }

    @Override
    public double hitungVolume() {
        return Math.PI * jariJari * jariJari * tinggi / 3;
    }
}

class Limas extends BangunRuang {
    private double sisi, tinggi;

    public Limas(double s, double t) {
        super("Limas Segiempat");
        sisi = s;
        tinggi = t;
    }

    public double getSisi() { return sisi; }
    public void setSisi(double s) {
        if (s > 0) sisi = s;
    }

    public double getTinggi() { return tinggi; }
    public void setTinggi(double t) {
        if (t > 0) tinggi = t;
    }

    @Override
    public double hitungVolume() {
        return sisi * sisi * tinggi / 3;
    }
}

class Prisma extends BangunRuang {
    private double alas, tinggiSegitiga, panjang;

    public Prisma(double a, double t, double p) {
        super("Prisma Segitiga");
        alas = a;
        tinggiSegitiga = t;
        panjang = p;
    }

    public double getAlas() { return alas; }
    public void setAlas(double a) {
        if (a > 0) alas = a;
    }

    public double getTinggiSegitiga() {
        return tinggiSegitiga;
    }
    public void setTinggiSegitiga(double t) {
        if (t > 0) tinggiSegitiga = t;
    }

    public double getPanjang() { return panjang; }
    public void setPanjang(double p) {
        if (p > 0) panjang = p;
    }

    @Override
    public double hitungVolume() {
        return (alas * tinggiSegitiga / 2) * panjang;
    }
}

class Bola extends BangunRuang {
    private double jariJari;

    public Bola(double r) {
        super("Bola");
        jariJari = r;
    }

    public double getJariJari() { return jariJari; }
    public void setJariJari(double r) {
        if (r > 0) jariJari = r;
    }

    @Override
    public double hitungVolume() {
        return 4.0 / 3 * Math.PI *
               jariJari * jariJari * jariJari;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input ukuran bangun ruang
        System.out.print("Masukkan sisi Kubus: ");
        double sisi = input.nextDouble();

        System.out.print("Masukkan panjang Balok: ");
        double panjang = input.nextDouble();
        System.out.print("Masukkan lebar Balok: ");
        double lebar = input.nextDouble();
        System.out.print("Masukkan tinggi Balok: ");
        double tinggi = input.nextDouble();
        
        BangunRuang[] bangun = {
            new Kubus(sisi),
            new Balok(panjang, lebar, tinggi),
        };


        // Polymorphism
        System.out.println("\n=== HASIL PERHITUNGAN ===");

        for (BangunRuang b : bangun) {
            System.out.printf("%s = %.2f%n",
                b.getNama(), b.hitungVolume());
        }

        input.close();
    }
}