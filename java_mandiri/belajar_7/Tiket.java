package java_mandiri.belajar_7;


interface BisaDipesan {
    double hitungTotal(int jumlah);
}

abstract class Tiket implements BisaDipesan{

    private String nama;
    private String nomor;
    private double harga;

    public Tiket(String nama, String nomor, double harga) {
        this.nama = nama;
        this.nomor = nomor;
        this.harga = harga;
    }

    // Getter
    public String getNama() {
        return this.nama;
    }

    public String getNomor() {
        return this.nomor;
    }

    public double getHarga() {
        return this.harga;
    }

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHarga(double harga) {
        if (harga > 0) {
            this.harga = harga;
        }
    }

    public abstract String getJenis();
}
