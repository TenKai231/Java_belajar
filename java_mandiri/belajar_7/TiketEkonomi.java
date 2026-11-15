package java_mandiri.belajar_7;

class TiketEkonomi extends Tiket {

    public TiketEkonomi(String nama, String nomor, double harga) {
        super(nama, nomor, harga);
    }

    @Override
    public String getJenis() {
        return "Ekonomi";
    }

    @Override
    public double hitungTotal(int jumlah) {
        double total = getHarga() * jumlah;

        if (jumlah >= 3) {
            total -= total * 0.10;
        }

        return total;
    }
}

class TiketEksekutif extends Tiket {

    public TiketEksekutif(String nama, String nomor, double harga) {
        super(nama, nomor, harga);
    }

    @Override
    public String getJenis() {
        return "Eksekutif";
    }

    @Override
    public double hitungTotal(int jumlah) {
        return (getHarga() + 25000) * jumlah;
    }
}
