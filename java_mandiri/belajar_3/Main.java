package java_mandiri.belajar_3;

abstract class BangunRuang {
    public abstract double volume();
}

class balok extends BangunRuang {
    double panjang;
    double lebar;
    double tinggi;
    
    balok(double panjang, double lebar, double tinggi){
        this.panjang = panjang;
        this.lebar = lebar;
        this.tinggi = tinggi;
    }

    @Override
    public double volume() {
        return this.panjang * this.lebar * this.tinggi;
    }
}


class bola extends BangunRuang {
    double jari_jari;
    double phi = 3.14;
    double r = 0.75;

    bola(double jari_jari){
        this.jari_jari = jari_jari;
    }

    @Override
    public double volume() {
        return phi * this.jari_jari * this.jari_jari * this.jari_jari * r;
    }
}

class kubus extends BangunRuang {
    double sisi;

    kubus(double sisi){
        this.sisi = sisi;
    }

    @Override
    public double volume() {
        return this.sisi * this.sisi * this.sisi;
    }
}

class tabung extends BangunRuang {
    double jari_jari;
    double tinggi;
    double phi = 3.14;

    tabung(double jari_jari, double tinggi){
        this.jari_jari = jari_jari;
        this.tinggi = tinggi;
    }

    @Override
    public double volume() {
        return phi * this.jari_jari * this.jari_jari * this.tinggi;
    }
}

class kerucut extends BangunRuang {
    double jari_jari;
    double tinggi;
    double phi = 3.14;

    kerucut(double jari_jari, double tinggi){
        this.jari_jari = jari_jari;
        this.tinggi = tinggi;
    }

    @Override
    public double volume() {
        return (1.0 / 3.0) * phi * this.jari_jari * this.jari_jari * this.tinggi;
    }
}

class limas extends BangunRuang {
    double panjang;
    double lebar;
    double tinggi;

    limas(double panjang, double lebar, double tinggi){
        this.panjang = panjang;
        this.lebar = lebar;
        this.tinggi = tinggi;
    }

    @Override
    public double volume() {
        return (1.0 / 3.0) * this.panjang * this.lebar * this.tinggi;
    }
}

class prisma extends BangunRuang {
    double panjang;
    double lebar;
    double tinggi;

    prisma(double panjang, double lebar, double tinggi){
        this.panjang = panjang;
        this.lebar = lebar;
        this.tinggi = tinggi;
    }

    @Override
    public double volume() {
        return this.panjang * this.lebar * this.tinggi;
    }
}

public class Main {
    public static void main(String[] args) {
        BangunRuang[] bangunRuang = {
            new balok(10, 5, 2),
            new bola(7),
            new kubus(4),
            new tabung(3, 5),
            new kerucut(3, 5),
            new limas(4, 6, 8),
            new prisma(3, 4, 5)
        };

        for (BangunRuang br : bangunRuang) {
            System.out.println("Volume: " + br.volume());
        }
    }
}
