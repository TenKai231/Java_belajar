package java_mandiri.belajar_2;

abstract class bagunRuang {
    
    public abstract double volume();

}

class balok extends bagunRuang {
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

class bola extends bagunRuang {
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


public class Main {
    public static void main(String[] args) {

        balok balok1 = new balok(10, 5, 2);
        bola bola1 = new bola(7);

        System.out.println("Volume Balok: " + balok1.volume());
        System.out.println("Volume Bola: " + bola1.volume());
    }
}
