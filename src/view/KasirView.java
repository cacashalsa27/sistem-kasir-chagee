package view;

import controller.KasirController;
import model.Produk;
import model.KeranjangItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.awt.print.PrinterException;

public class KasirView extends JPanel {

    private final KasirController controller = new KasirController();

    private final List<Produk> daftarProduk = new ArrayList<>();

    private final JPanel panelProduk = new JPanel();
    private final JPanel panelKategori = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));

    private DefaultTableModel modelTabel;
   private JTable tabelPesanan;
    private final JLabel labelTotal = new JLabel("Rp0");

    private final NumberFormat formatRupiah =
        NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

{
    formatRupiah.setMaximumFractionDigits(0);
    formatRupiah.setMinimumFractionDigits(0);
}

    private String kategoriAktif = "Semua Menu";

    public KasirView() {

        setLayout(new BorderLayout(20, 15));
        setBackground(new Color(242, 245, 249));
        setBorder(BorderFactory.createEmptyBorder(30, 30, 25, 30));

        // Data demo sementara
        daftarProduk.add(new Produk(
                "Jasmi Green Tea Latte", "Tea Latte", 27000, 32000));

        daftarProduk.add(new Produk(
                "Da Hong Pao Tea Latte", "Tea Latte", 27000, 32000));

        daftarProduk.add(new Produk(
                "Tie Guan Yin Milk Tea", "Milk Tea", 27000, 32000));

        buatHalamanProduk();
        buatPanelPesanan();

        tampilkanProduk();
    }

    private void buatHalamanProduk() {

        JPanel kiri = new JPanel(new BorderLayout(10, 15));
        kiri.setOpaque(false);

        JLabel judul = new JLabel("Penjualan");
        judul.setFont(new Font("Arial", Font.BOLD, 32));

        JLabel deskripsi = new JLabel(
                "Pilih menu, atur jumlah, lalu proses pembayaran."
        );

        deskripsi.setFont(new Font("Arial", Font.PLAIN, 15));
        deskripsi.setForeground(new Color(100, 110, 125));

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        header.add(judul);
        header.add(Box.createVerticalStrut(8));
        header.add(deskripsi);

        JPanel bagianMenu = new JPanel(new BorderLayout(5, 15));
        bagianMenu.setOpaque(false);

        JLabel labelKategori = new JLabel("Kategori Menu");
        labelKategori.setFont(new Font("Arial", Font.BOLD, 18));

        panelKategori.setOpaque(false);

        JPanel atasMenu = new JPanel();
        atasMenu.setLayout(new BoxLayout(atasMenu, BoxLayout.Y_AXIS));
        atasMenu.setOpaque(false);

        atasMenu.add(labelKategori);
        atasMenu.add(Box.createVerticalStrut(10));
        atasMenu.add(panelKategori);

        panelProduk.setLayout(new GridLayout(0, 2, 15, 15));
        panelProduk.setOpaque(false);

        JScrollPane scrollProduk = new JScrollPane(panelProduk);
        scrollProduk.setBorder(null);
        scrollProduk.getViewport().setBackground(
                new Color(242, 245, 249));

        bagianMenu.add(atasMenu, BorderLayout.NORTH);
        bagianMenu.add(scrollProduk, BorderLayout.CENTER);

        kiri.add(header, BorderLayout.NORTH);
        kiri.add(bagianMenu, BorderLayout.CENTER);

        add(kiri, BorderLayout.CENTER);
    }

    private void buatPanelPesanan() {

        JPanel kanan = new JPanel(new BorderLayout(10, 15));

        kanan.setBackground(Color.WHITE);
        kanan.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 230)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        kanan.setPreferredSize(new Dimension(420, 0));

        JLabel judul = new JLabel("Pesanan");
        judul.setFont(new Font("Arial", Font.BOLD, 24));

        modelTabel = new DefaultTableModel(
                new Object[]{"Menu", "Ukuran", "Harga", "Qty", "Subtotal"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelPesanan = new JTable(modelTabel);
        tabelPesanan.setRowHeight(35);
        tabelPesanan.setFont(new Font("Arial", Font.PLAIN, 12));

        JScrollPane scrollTabel = new JScrollPane(tabelPesanan);

        JButton tambah = new JButton("+");
        JButton kurang = new JButton("-");
        JButton hapus = new JButton("Hapus");

        tambah.addActionListener(e -> ubahJumlah(1));
        kurang.addActionListener(e -> ubahJumlah(-1));
        hapus.addActionListener(e -> hapusPesanan());

        JPanel tombolJumlah = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tombolJumlah.setBackground(Color.WHITE);

        tombolJumlah.add(tambah);
        tombolJumlah.add(kurang);
        tombolJumlah.add(hapus);

        JPanel bagianAtas = new JPanel(new BorderLayout());
        bagianAtas.setBackground(Color.WHITE);
        bagianAtas.add(judul, BorderLayout.NORTH);
        bagianAtas.add(scrollTabel, BorderLayout.CENTER);
        bagianAtas.add(tombolJumlah, BorderLayout.SOUTH);

        JPanel bagianBawah = new JPanel(new BorderLayout(10, 15));
        bagianBawah.setBackground(Color.WHITE);

        JLabel tulisanTotal = new JLabel("Total Pembayaran");
        tulisanTotal.setFont(new Font("Arial", Font.BOLD, 20));

        labelTotal.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel barisTotal = new JPanel(new BorderLayout());
        barisTotal.setBackground(Color.WHITE);
        barisTotal.add(tulisanTotal, BorderLayout.WEST);
        barisTotal.add(labelTotal, BorderLayout.EAST);

        JButton tombolPesan = new JButton("Proses Pembayaran");
        tombolPesan.setFont(new Font("Arial", Font.BOLD, 15));
        tombolPesan.setForeground(Color.WHITE);
        tombolPesan.setBackground(new Color(38, 105, 190));
        tombolPesan.setFocusPainted(false);
        tombolPesan.setPreferredSize(new Dimension(0, 45));

        tombolPesan.addActionListener(e -> prosesPembayaran());

        bagianBawah.add(barisTotal, BorderLayout.NORTH);
        bagianBawah.add(tombolPesan, BorderLayout.SOUTH);

        kanan.add(bagianAtas, BorderLayout.CENTER);
        kanan.add(bagianBawah, BorderLayout.SOUTH);

        add(kanan, BorderLayout.EAST);
    }

    private void tampilkanKategori() {

        panelKategori.removeAll();

        List<String> kategori = new ArrayList<>();
        kategori.add("Semua Menu");

        for (Produk produk : daftarProduk) {
            if (!kategori.contains(produk.getKategori())) {
                kategori.add(produk.getKategori());
            }
        }

        for (String namaKategori : kategori) {

            JButton tombol = new JButton(namaKategori);

            if (namaKategori.equals(kategoriAktif)) {
                tombol.setBackground(new Color(38, 105, 190));
                tombol.setForeground(Color.WHITE);
            } else {
                tombol.setBackground(Color.WHITE);
                tombol.setForeground(Color.DARK_GRAY);
            }

            tombol.setFocusPainted(false);

            tombol.addActionListener(e -> {
                kategoriAktif = namaKategori;
                tampilkanProduk();
            });

            panelKategori.add(tombol);
        }

        panelKategori.revalidate();
        panelKategori.repaint();
    }

    private void tampilkanProduk() {

        tampilkanKategori();

        panelProduk.removeAll();

        for (Produk produk : daftarProduk) {

            if (!kategoriAktif.equals("Semua Menu")
                    && !produk.getKategori().equals(kategoriAktif)) {
                continue;
            }

            JPanel kartu = new JPanel();
            kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
            kartu.setBackground(Color.WHITE);

            kartu.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(220, 225, 230)),
                    BorderFactory.createEmptyBorder(15, 15, 15, 15)
            ));

            JLabel nama = new JLabel(produk.getNamaMenu());
            nama.setFont(new Font("Arial", Font.BOLD, 15));

            JLabel kategori = new JLabel(produk.getKategori());
            kategori.setForeground(new Color(100, 110, 125));

            JLabel harga = new JLabel(
                    "M: " + formatRupiah.format(produk.getHargaM())
                    + " | L: " + formatRupiah.format(produk.getHargaL())
            );

            JButton tombolTambah = new JButton("Tambah Pesanan");
            tombolTambah.setBackground(new Color(38, 105, 190));
            tombolTambah.setForeground(Color.WHITE);
            tombolTambah.setFocusPainted(false);

            tombolTambah.addActionListener(e -> pilihUkuran(produk));

            kartu.add(nama);
            kartu.add(Box.createVerticalStrut(8));
            kartu.add(kategori);
            kartu.add(Box.createVerticalStrut(10));
            kartu.add(harga);
            kartu.add(Box.createVerticalStrut(15));
            kartu.add(tombolTambah);

            panelProduk.add(kartu);
        }

        panelProduk.revalidate();
        panelProduk.repaint();
    }

    private void pilihUkuran(Produk produk) {

        String[] ukuran = {"M", "L"};

        String pilihan = (String) JOptionPane.showInputDialog(
                this,
                "Pilih ukuran " + produk.getNamaMenu(),
                "Ukuran Menu",
                JOptionPane.QUESTION_MESSAGE,
                null,
                ukuran,
                ukuran[0]
        );

        if (pilihan != null) {
            controller.tambahPesanan(produk, pilihan);
            perbaruiTabel();
        }
    }

    private void perbaruiTabel() {

        modelTabel.setRowCount(0);

        for (KeranjangItem item : controller.getKeranjang()) {

            modelTabel.addRow(new Object[]{
                    item.getProduk().getNamaMenu(),
                    item.getUkuran(),
                    formatRupiah.format(item.getHarga()),
                    item.getJumlah(),
                    formatRupiah.format(item.getSubtotal())
            });
        }

        labelTotal.setText(formatRupiah.format(controller.getTotal()));
    }

    private void ubahJumlah(int perubahan) {

        int baris = tabelPesanan.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih pesanan terlebih dahulu.");
            return;
        }

        if (perubahan > 0) {
            controller.tambahJumlah(baris);
        } else {
            controller.kurangiJumlah(baris);
        }

        perbaruiTabel();
    }

    private void hapusPesanan() {

        int baris = tabelPesanan.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih pesanan yang ingin dihapus.");
            return;
        }

        controller.hapusPesanan(baris);
        perbaruiTabel();
    }

    

private void prosesPembayaran() {

    if (controller.getKeranjang().isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Belum ada pesanan yang dipilih.");
        return;
    }

    int total = controller.getTotal();

    String[] metodePembayaran = {
        "Cash",
        "QRIS",
        "Debit/Credit",
        "E-Wallet"
    };

    String metode = (String) JOptionPane.showInputDialog(
            this,
            "Pilih metode pembayaran:",
            "Metode Pembayaran",
            JOptionPane.QUESTION_MESSAGE,
            null,
            metodePembayaran,
            metodePembayaran[0]
    );

    if (metode == null) {
        return;
    }

    int uang = total;
    int kembalian = 0;

    // Pembayaran Cash
    if (metode.equals("Cash")) {

        String input = JOptionPane.showInputDialog(
                this,
                "Metode: Cash\n"
                + "Total pembayaran: "
                + formatRupiah.format(total)
                + "\nMasukkan nominal uang pelanggan:"
        );

        if (input == null) {
            return;
        }

        try {
            String nominal = input.trim().replaceAll("[., ]", "");

            if (nominal.isEmpty()
                    || !nominal.matches("[0-9]+")) {

                JOptionPane.showMessageDialog(this,
                        "Masukkan nominal pembayaran yang valid.");
                return;
            }

            uang = Integer.parseInt(nominal);

            if (uang < total) {
                JOptionPane.showMessageDialog(this,
                        "Uang pembayaran masih kurang.",
                        "Pembayaran Gagal",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            kembalian = uang - total;

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Nominal pembayaran terlalu besar atau tidak valid.");
            return;
        }

    } else {

        // Konfirmasi pembayaran non-tunai oleh kasir
        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Metode: " + metode
                + "\nTotal pembayaran: "
                + formatRupiah.format(total)
                + "\n\nPastikan pembayaran sudah berhasil "
                + "melalui aplikasi atau mesin pembayaran."
                + "\n\nApakah pembayaran sudah diterima?",
                "Konfirmasi Pembayaran",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }
    }

    // Simpan salinan pesanan sebelum keranjang dikosongkan
    List<KeranjangItem> pesananSelesai =
            controller.getKeranjang();

    String isiStruk = buatIsiStruk(
            pesananSelesai,
            total,
            metode,
            uang,
            kembalian
    );

    JOptionPane.showMessageDialog(this,
            "Pembayaran berhasil!\n"
            + "Metode: " + metode + "\n"
            + "Total: " + formatRupiah.format(total)
            + (metode.equals("Cash")
                ? "\nUang: " + formatRupiah.format(uang)
                + "\nKembalian: "
                + formatRupiah.format(kembalian)
                : ""),
            "Pembayaran Berhasil",
            JOptionPane.INFORMATION_MESSAGE
    );

    tampilkanStruk(isiStruk);

    controller.kosongkanKeranjang();
    perbaruiTabel();
}



private String buatIsiStruk(
        List<KeranjangItem> pesanan,
        int total,
        String metode,
        int uang,
        int kembalian) {

    StringBuilder struk = new StringBuilder();

    String tanggal = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
    );

    struk.append("================================\n");
    struk.append("          CHANGEE POS            \n");
    struk.append("       BUKTI PEMBAYARAN          \n");
    struk.append("================================\n");
    struk.append("Tanggal : ").append(tanggal).append("\n");
    struk.append("--------------------------------\n");

    for (KeranjangItem item : pesanan) {

        struk.append(item.getProduk().getNamaMenu())
                .append(" (").append(item.getUkuran()).append(")\n");

        struk.append(item.getJumlah())
                .append(" x ")
                .append(formatRupiah.format(item.getHarga()))
                .append("\n");

        struk.append("Subtotal: ")
                .append(formatRupiah.format(item.getSubtotal()))
                .append("\n\n");
    }

    struk.append("--------------------------------\n");

    struk.append("Total     : ")
            .append(formatRupiah.format(total)).append("\n");

    struk.append("Metode    : ")
            .append(metode).append("\n");

    if (metode.equals("Cash")) {

        struk.append("Bayar     : ")
                .append(formatRupiah.format(uang)).append("\n");

        struk.append("Kembalian : ")
                .append(formatRupiah.format(kembalian)).append("\n");

    } else {

        struk.append("Status    : Pembayaran dikonfirmasi\n");
    }

    struk.append("================================\n");
    struk.append("       TERIMA KASIH              \n");
    struk.append("================================\n");

    return struk.toString();
}


private void tampilkanStruk(String isiStruk) {

    JDialog dialog = new JDialog(
            SwingUtilities.getWindowAncestor(this),
            "Struk Pembayaran",
            java.awt.Dialog.ModalityType.APPLICATION_MODAL
    );

    dialog.setSize(420, 550);
    dialog.setLayout(new BorderLayout(10, 10));

    JTextArea areaStruk = new JTextArea(isiStruk);
    areaStruk.setEditable(false);
    areaStruk.setFont(new Font(
            Font.MONOSPACED, Font.PLAIN, 13
    ));

    areaStruk.setMargin(new Insets(15, 15, 15, 15));

    JScrollPane scroll = new JScrollPane(areaStruk);

    JButton tombolCetak = new JButton("Cetak Struk");
    JButton tombolTutup = new JButton("Tutup");

    tombolCetak.setBackground(new Color(38, 105, 190));
    tombolCetak.setForeground(Color.WHITE);
    tombolCetak.setFocusPainted(false);

    tombolCetak.addActionListener(e -> {

        try {
            areaStruk.print();

        } catch (PrinterException ex) {

            JOptionPane.showMessageDialog(dialog,
                    "Gagal mencetak struk: " + ex.getMessage(),
                    "Kesalahan Printer",
                    JOptionPane.ERROR_MESSAGE);
        }
    });

    tombolTutup.addActionListener(e -> dialog.dispose());

    JPanel panelTombol = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
    );

    panelTombol.add(tombolCetak);
    panelTombol.add(tombolTutup);

    dialog.add(scroll, BorderLayout.CENTER);
    dialog.add(panelTombol, BorderLayout.SOUTH);

    dialog.setLocationRelativeTo(this);
    dialog.setVisible(true);
    }


}
