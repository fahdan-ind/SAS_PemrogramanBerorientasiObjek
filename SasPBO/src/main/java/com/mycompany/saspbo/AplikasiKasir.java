import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class AplikasiKasir extends JFrame {

    // Penyimpanan data menggunakan ArrayList
    private ArrayList<ItemTransaksi> keranjang = new ArrayList<>();

    // Komponen form input
    private JTextField txtNamaBarang;
    private JTextField txtHarga;
    private JTextField txtJumlah;
    private JComboBox<String> cmbJenis;

    // Tabel transaksi
    private DefaultTableModel modelKeranjang;
    private JTable tabelKeranjang;

    // Label total
    private JLabel lblTotal;

    public AplikasiKasir() {
        setTitle("Aplikasi Kasir");
        setSize(620, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel utama dengan padding
        JPanel panelUtama = new JPanel(new BorderLayout(10, 10));
        panelUtama.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        panelUtama.setBackground(Color.WHITE);

        // Panel form input (atas)
        panelUtama.add(buatPanelForm(), BorderLayout.NORTH);

        // Panel tengah: tabel + total
        panelUtama.add(buatPanelTabel(), BorderLayout.CENTER);

        add(panelUtama);
    }

    // ===========================
    // PANEL FORM INPUT
    // ===========================
    private JPanel buatPanelForm() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 5, 6, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Nama Barang
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Nama Barang"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        txtNamaBarang = new JTextField(20);
        panel.add(txtNamaBarang, gbc);

        // Harga
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Harga"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        txtHarga = new JTextField(20);
        panel.add(txtHarga, gbc);

        // Jumlah
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Jumlah"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        txtJumlah = new JTextField(20);
        panel.add(txtJumlah, gbc);

        // Jenis (ComboBox)
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Jenis"), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        cmbJenis = new JComboBox<>(new String[]{"Makanan", "Minuman"});
        cmbJenis.setPreferredSize(new Dimension(160, 26));
        panel.add(cmbJenis, gbc);

        // Tombol Tambah + Hitung Total
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panelTombol.setBackground(Color.WHITE);

        JButton btnTambah = new JButton("Tambah");
        JButton btnHitungTotal = new JButton("Hitung Total");

        btnTambah.setPreferredSize(new Dimension(110, 30));
        btnHitungTotal.setPreferredSize(new Dimension(120, 30));

        btnTambah.addActionListener(e -> tambahBarang());
        btnHitungTotal.addActionListener(e -> hitungTotal());

        panelTombol.add(btnTambah);
        panelTombol.add(btnHitungTotal);
        panel.add(panelTombol, gbc);

        return panel;
    }

    // ===========================
    // PANEL TABEL + TOTAL
    // ===========================
    private JPanel buatPanelTabel() {
        JPanel panel = new JPanel(new BorderLayout(5, 8));
        panel.setBackground(Color.WHITE);

        // Tabel
        String[] kolom = {"Nama", "Jenis", "Harga", "Jumlah", "Diskon", "Total"};
        modelKeranjang = new DefaultTableModel(kolom, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabelKeranjang = new JTable(modelKeranjang);
        tabelKeranjang.setRowHeight(24);
        tabelKeranjang.setGridColor(Color.LIGHT_GRAY);
        tabelKeranjang.setShowGrid(true);

        // Header style sesuai screenshot (tipis, default)
        tabelKeranjang.getTableHeader().setFont(new Font("Arial", Font.PLAIN, 12));
        tabelKeranjang.getTableHeader().setBackground(new Color(230, 230, 230));

        JScrollPane scroll = new JScrollPane(tabelKeranjang);
        scroll.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panel.add(scroll, BorderLayout.CENTER);

        // Label Total Bayar
        lblTotal = new JLabel("Total Bayar : Rp 0");
        lblTotal.setFont(new Font("Arial", Font.PLAIN, 13));
        lblTotal.setBorder(BorderFactory.createEmptyBorder(5, 2, 0, 0));
        panel.add(lblTotal, BorderLayout.SOUTH);

        return panel;
    }

    // ===========================
    // LOGIKA: TAMBAH BARANG
    // ===========================
    private void tambahBarang() {
        String nama = txtNamaBarang.getText().trim();
        String hargaStr = txtHarga.getText().trim();
        String jumlahStr = txtJumlah.getText().trim();
        String jenis = (String) cmbJenis.getSelectedItem();

        if (nama.isEmpty() || hargaStr.isEmpty() || jumlahStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Semua field harus diisi!", "Peringatan",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            double harga = Double.parseDouble(hargaStr);
            int jumlah = Integer.parseInt(jumlahStr);

            if (harga <= 0 || jumlah <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Harga dan jumlah harus lebih dari 0!", "Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Buat objek Barang sesuai jenis (Polimorfisme)
            Barang barang;
            if ("Makanan".equals(jenis)) {
                barang = new Makanan("MK" + (keranjang.size() + 1), nama, harga, jumlah, "-");
            } else {
                barang = new Minuman("MN" + (keranjang.size() + 1), nama, harga, jumlah, "-");
            }

            ItemTransaksi item = new ItemTransaksi(barang, jumlah);
            keranjang.add(item);

            // Tambah baris ke tabel
            double diskon = item.getTotalDiskon();
            double total = item.getSubtotal();

            modelKeranjang.addRow(new Object[]{
                nama,
                jenis,
                String.format("Rp %,.0f", harga),
                jumlah,
                String.format("Rp %,.0f", diskon),
                String.format("Rp %,.0f", total)
            });

            // Reset form
            txtNamaBarang.setText("");
            txtHarga.setText("");
            txtJumlah.setText("");
            txtNamaBarang.requestFocus();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Harga dan jumlah harus berupa angka!", "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===========================
    // LOGIKA: HITUNG TOTAL
    // ===========================
    private void hitungTotal() {
        if (keranjang.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Keranjang masih kosong!", "Info",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        double grandTotal = 0;
        for (ItemTransaksi item : keranjang) {
            grandTotal += item.getSubtotal();
        }

        lblTotal.setText(String.format("Total Bayar : Rp %,.0f", grandTotal));
        cetakStruk(grandTotal);
    }

    // ===========================
    // CETAK STRUK
    // ===========================
    private void cetakStruk(double grandTotal) {
        StringBuilder struk = new StringBuilder();
        struk.append("============================================\n");
        struk.append("        TOKO KASIR BINA INFORMATIKA         \n");
        struk.append("       Jl. Cendrawasih Raya No. 9A          \n");
        struk.append("============================================\n");
        struk.append("Tanggal : ")
             .append(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date()))
             .append("\n");
        struk.append("--------------------------------------------\n");

        double totalDiskon = 0;
        for (ItemTransaksi item : keranjang) {
            String nama = item.getBarang().getNamaBarang();
            int qty = item.getJumlah();
            double harga = item.getBarang().getHargaBarang();
            double diskon = item.getTotalDiskon();
            double subtotal = item.getSubtotal();

            struk.append(String.format("%-22s x%d\n", nama, qty));
            struk.append(String.format("  Harga    : Rp %,.0f\n", harga));
            struk.append(String.format("  Diskon   : Rp %,.0f\n", diskon));
            struk.append(String.format("  Subtotal : Rp %,.0f\n", subtotal));
            struk.append("  --\n");
            totalDiskon += diskon;
        }

        struk.append("--------------------------------------------\n");
        struk.append(String.format("Total Diskon  : Rp %,.0f\n", totalDiskon));
        struk.append(String.format("TOTAL BAYAR   : Rp %,.0f\n", grandTotal));
        struk.append("============================================\n");
        struk.append("    Terima kasih atas kunjungan Anda!       \n");
        struk.append("============================================\n");

        JTextArea area = new JTextArea(struk.toString());
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        area.setEditable(false);
        JScrollPane sp = new JScrollPane(area);
        sp.setPreferredSize(new Dimension(430, 380));

        int hasil = JOptionPane.showConfirmDialog(this, sp,
            "Struk Pembayaran — Klik OK untuk selesaikan transaksi",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (hasil == JOptionPane.OK_OPTION) {
            keranjang.clear();
            modelKeranjang.setRowCount(0);
            lblTotal.setText("Total Bayar : Rp 0");
            JOptionPane.showMessageDialog(this,
                "Transaksi berhasil!", "Sukses",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // ===========================
    // MAIN
    // ===========================
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new AplikasiKasir().setVisible(true));
    }
}
