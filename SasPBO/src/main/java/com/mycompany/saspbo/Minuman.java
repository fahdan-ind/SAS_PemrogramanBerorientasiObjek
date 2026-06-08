// Inheritance: Minuman extends Barang
public class Minuman extends Barang {
    private String ukuran;

    public Minuman(String kode, String nama, double harga, int stok, String ukuran) {
        super(kode, nama, harga, stok);
        this.ukuran = ukuran;
    }

    public String getUkuran() { return ukuran; }
    public void setUkuran(String u) { this.ukuran = u; }

    // Polimorfisme: diskon 5%
    @Override
    public double hitungDiskon() {
        return getHargaBarang() * 0.05;
    }

    @Override
    public String getJenis() { return "Minuman"; }
}
