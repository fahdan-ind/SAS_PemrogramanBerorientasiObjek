// Inheritance: Makanan extends Barang
public class Makanan extends Barang {
    private String tanggalKadaluarsa;

    public Makanan(String kode, String nama, double harga, int stok, String kadaluarsa) {
        super(kode, nama, harga, stok);
        this.tanggalKadaluarsa = kadaluarsa;
    }

    public String getTanggalKadaluarsa() { return tanggalKadaluarsa; }
    public void setTanggalKadaluarsa(String t) { this.tanggalKadaluarsa = t; }

    // Polimorfisme: diskon 10%
    @Override
    public double hitungDiskon() {
        return getHargaBarang() * 0.10;
    }

    @Override
    public String getJenis() { return "Makanan"; }
}
