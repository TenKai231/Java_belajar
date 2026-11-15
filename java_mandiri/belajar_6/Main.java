package java_mandiri.belajar_6;


import java.util.Scanner;

// KELAS INDUK
abstract class Tiket {
    private String nama;
    private double harga;

    public Tiket(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }

    // Getter
    public String getNama() {
        return  this.nama;
    }

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getHarga() {
        return this.harga;
    }

    public abstract double hitungTotal(int jumlah);
}

// INHERITANCE
class TiketBioskop extends Tiket {

    public TiketBioskop(String nama, double harga) {
        super(nama, harga);
    }

    // POLYMORPHISM (OVERRIDING)
    @Override
    public double hitungTotal(int jumlah) {
        double total = getHarga() * jumlah;

        if (jumlah >= 3) {
            total = total - (total * 0.10);
        }

        return total;
    }
}

// MAIN PROGRAM
public class Main {
    public static void main(String[] args) {

        // Input keyboard
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama pembeli: ");
        String nama = sc.nextLine();

        System.out.print("Jumlah tiket: ");
        int jumlah = sc.nextInt();

        // Membuat objek
        Tiket tiket = new TiketBioskop(
            nama, 35000
        );

        // Menampilkan hasil
        System.out.println("Nama: " + tiket.getNama());
        System.out.println("Jumlah: " + jumlah);

        System.out.printf("Total pembayaran: Rp%.2f%n",
            tiket.hitungTotal(jumlah));

        sc.close();
    }
}
