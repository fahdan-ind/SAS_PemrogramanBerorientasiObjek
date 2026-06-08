public class ItemTransaksi {
    private Barang barang;
    private int jumlah;

    public ItemTransaksi(Barang barang, int jumlah) {
        this.barang = barang;
        this.jumlah = jumlah;
    }

    public Barang getBarang() { return barang; }
    public int getJumlah() { return jumlah; }

    public double getSubtotal() {
        return barang.hargaSetelahDiskon() * jumlah;
    }

    public double getTotalDiskon() {
        return barang.hitungDiskon() * jumlah;
    }
}
