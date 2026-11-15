package java_mandiri.belajar_7;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Tiket[] daftar = new Tiket[10];

        int jumlahPesanan = 0;
        String ulang = "ya";

        do {
            System.out.print("Nama penumpang: ");
            String nama = sc.nextLine();

            System.out.print("Nomor tiket: ");
            String nomor = sc.nextLine();

            System.out.print("Jenis (1. Ekonomi / 2. Eksekutif): ");
            int pilihan = sc.nextInt();

            // Percabangan membuat objek
            if (pilihan == 1) {
                daftar[jumlahPesanan] =
                    new TiketEkonomi(nama, nomor, 100000);
            } else if (pilihan == 2) {
                daftar[jumlahPesanan] =
                    new TiketEksekutif(nama, nomor, 200000);
            } else {
                System.out.println("Pilihan tidak valid!");
                sc.nextLine();
                ulang = "ya";
                continue;
            }

            System.out.print("Jumlah tiket: ");
            int jumlah = sc.nextInt();
            sc.nextLine();

            // Simpan jumlah tiket dan tampilkan data
            // (Isi bagian ini)
            int [] jumlahTiket = new int[10];
            jumlahTiket[jumlahPesanan] = jumlah;
            jumlahPesanan++;
            System.out.println("Jumlah tiket: " + jumlah);

            System.out.print("Pesan lagi? (ya/tidak): ");
            ulang = sc.nextLine();

        } while (ulang.equalsIgnoreCase("ya")
            && jumlahPesanan < 10);

        // Tampilkan seluruh pemesanan
        for (int i = 0; i < jumlahPesanan; i++) {

            System.out.println("\nPemesanan ke-" + (i + 1));

            System.out.println("Nama: " +
                daftar[i].getNama());

            System.out.println("Jenis: " +
                daftar[i].getJenis());

            // Hitung total masing-masing pesanan
            // (Isi bagian ini)
            // double total = daftar[i].hitungTotal(1);
            double grandTotal = daftar[i].hitungTotal(1);
            System.out.printf(
                "Total pembayaran: Rp%.2f%n",
                grandTotal
            );
        }
        // System.out.printf(
        //     "\nTotal seluruh pembayaran: Rp%.2f%n",
        //     grandTotal
        // );

        sc.close();
    }
}
