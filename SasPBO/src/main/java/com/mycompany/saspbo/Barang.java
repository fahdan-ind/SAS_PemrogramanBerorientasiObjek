public class Barang {
    private String kodeBarang;
    private String namaBarang;
    private double hargaBarang;
    private int stokBarang;

    public Barang(String kodeBarang, String namaBarang, double hargaBarang, int stokBarang) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.hargaBarang = hargaBarang;
        this.stokBarang = stokBarang;
    }

    // Getter & Setter (Enkapsulasi)
    public String getKodeBarang() { return kodeBarang; }
    public void setKodeBarang(String k) { this.kodeBarang = k; }

    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String n) { this.namaBarang = n; }

    public double getHargaBarang() { return hargaBarang; }
    public void setHargaBarang(double h) { this.hargaBarang = h; }

    public int getStokBarang() { return stokBarang; }
    public void setStokBarang(int s) { this.stokBarang = s; }

    // Polimorfisme - di-override di class turunan
    public double hitungDiskon() {
        return 0;
    }

    public double hargaSetelahDiskon() {
        return hargaBarang - hitungDiskon();
    }

    public String getJenis() {
        return "Umum";
    }
}
