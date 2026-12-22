
package view;

import controller.TransaksiController;
import model.Transaksi;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class TransaksiView extends JPanel {

    private final TransaksiController controller;
    private JTable tabelTransaksi;
    private DefaultTableModel modelTabel;

    private final Color warnaBiru = new Color(38, 105, 190);
    private int halamanSaatIni = 1;
    private final int jumlahData = 10;

    private JLabel labelHalaman;
    private JButton tombolSebelumnya;
    private JButton tombolSelanjutnya;

    private JTextField inputPencarian;
    private JComboBox<String> filterTanggal;
    private JComboBox<String> filterPembayaran;
    private JComboBox<String> filterPenyajian;

    private String pencarianSaatIni = "";
    private String tanggalSaatIni = "";
    private String pembayaranSaatIni = "";
    private String penyajianSaatIni = "";

    public TransaksiView() {

        controller = new TransaksiController();

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(242, 245, 249));
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        buatHeader();
        buatTabel();
        buatNavigasi();

        muatDataTransaksi();
    }

    private void buatHeader() {

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel judul = new JLabel("Riwayat Transaksi");
        judul.setFont(new Font("Arial", Font.BOLD, 26));
        judul.setForeground(new Color(35, 45, 60));

        JLabel deskripsi = new JLabel(
                "Daftar transaksi penjualan CHAGEE."
        );
        deskripsi.setFont(new Font("Arial", Font.PLAIN, 13));
        deskripsi.setForeground(Color.GRAY);

        header.add(judul);
        header.add(Box.createVerticalStrut(7));
        header.add(deskripsi);
        header.add(Box.createVerticalStrut(18));

        JPanel panelPencarian = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 0)
        );
        panelPencarian.setOpaque(false);

        inputPencarian = new JTextField(15);
        inputPencarian.setFont(new Font("Arial", Font.PLAIN, 13));
        inputPencarian.setPreferredSize(new Dimension(180, 35));

        JButton tombolCari = new JButton("Cari");
        tombolCari.setBackground(warnaBiru);
        tombolCari.setForeground(Color.WHITE);

        JButton tombolReset = new JButton("Reset Semua");
        tombolReset.setFocusPainted(false);

        tombolCari.addActionListener(e -> cariTransaksi());
        inputPencarian.addActionListener(e -> cariTransaksi());
        tombolReset.addActionListener(e -> resetFilter());

        panelPencarian.add(new JLabel("ID Transaksi:"));
        panelPencarian.add(inputPencarian);
        panelPencarian.add(tombolCari);
        panelPencarian.add(tombolReset);

        header.add(panelPencarian);
        header.add(Box.createVerticalStrut(12));

        JPanel panelFilter = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 0)
        );
        panelFilter.setOpaque(false);

        filterTanggal = new JComboBox<>(new String[]{
                "Semua Tanggal",
                "2026-12-08",
                "2026-12-09"
        });

        filterPembayaran = new JComboBox<>(new String[]{
                "Semua Pembayaran",
                "1 - Tunai",
                "2 - Pembayaran 2",
                "3 - Pembayaran 3",
                "4 - Pembayaran 4"
        });

        filterPenyajian = new JComboBox<>(new String[]{
                "Semua Penyajian",
                "1 - Penyajian 1",
                "2 - Penyajian 2",
                "3 - Penyajian 3"
        });

        JButton tombolFilter = new JButton("Terapkan Filter");
        tombolFilter.setBackground(warnaBiru);
        tombolFilter.setForeground(Color.WHITE);

        tombolFilter.addActionListener(e -> terapkanFilter());

        panelFilter.add(new JLabel("Tanggal:"));
        panelFilter.add(filterTanggal);
        panelFilter.add(new JLabel("Pembayaran:"));
        panelFilter.add(filterPembayaran);
        panelFilter.add(new JLabel("Penyajian:"));
        panelFilter.add(filterPenyajian);
        panelFilter.add(tombolFilter);

        header.add(panelFilter);

        add(header, BorderLayout.NORTH);
    }

    private void cariTransaksi() {

        pencarianSaatIni = inputPencarian.getText().trim();
        halamanSaatIni = 1;

        muatDataTransaksi();
    }

    private void terapkanFilter() {

        int tanggalIndex = filterTanggal.getSelectedIndex();
        int pembayaranIndex = filterPembayaran.getSelectedIndex();
        int penyajianIndex = filterPenyajian.getSelectedIndex();

        tanggalSaatIni = tanggalIndex == 0
                ? ""
                : (String) filterTanggal.getSelectedItem();

        pembayaranSaatIni = pembayaranIndex == 0
                ? ""
                : String.valueOf(pembayaranIndex);

        penyajianSaatIni = penyajianIndex == 0
                ? ""
                : String.valueOf(penyajianIndex);

        halamanSaatIni = 1;
        muatDataTransaksi();
    }

    private void resetFilter() {

        inputPencarian.setText("");
        filterTanggal.setSelectedIndex(0);
        filterPembayaran.setSelectedIndex(0);
        filterPenyajian.setSelectedIndex(0);

        pencarianSaatIni = "";
        tanggalSaatIni = "";
        pembayaranSaatIni = "";
        penyajianSaatIni = "";

        halamanSaatIni = 1;
        muatDataTransaksi();
    }

    private void buatTabel() {

        String[] kolom = {
                "ID Transaksi",
                "Tanggal",
                "Waktu",
                "ID User",
                "Penyajian",
                "Total Transaksi",
                "Total Bayar"
        };

        modelTabel = new DefaultTableModel(kolom, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelTransaksi = new JTable(modelTabel);
        tabelTransaksi.setRowHeight(35);
        tabelTransaksi.setFont(new Font("Arial", Font.PLAIN, 13));
        tabelTransaksi.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        tabelTransaksi.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(tabelTransaksi);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 232))
        );

        add(scrollPane, BorderLayout.CENTER);
    }

    private void buatNavigasi() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        JButton tombolDetail = new JButton("Lihat Detail");
        tombolDetail.setBackground(warnaBiru);
        tombolDetail.setForeground(Color.WHITE);
        tombolDetail.setFocusPainted(false);

        tombolDetail.addActionListener(e -> lihatDetailTransaksi());

        JPanel panelDetail = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 0, 0)
        );
        panelDetail.setOpaque(false);
        panelDetail.add(tombolDetail);

        JPanel panelHalaman = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        panelHalaman.setOpaque(false);

        tombolSebelumnya = new JButton("Sebelumnya");
        tombolSelanjutnya = new JButton("Selanjutnya");
        labelHalaman = new JLabel("Halaman 1");

        tombolSebelumnya.addActionListener(e -> {

            if (halamanSaatIni > 1) {
                halamanSaatIni--;
                muatDataTransaksi();
            }
        });

        tombolSelanjutnya.addActionListener(e -> {
            halamanSaatIni++;
            muatDataTransaksi();
        });

        panelHalaman.add(tombolSebelumnya);
        panelHalaman.add(labelHalaman);
        panelHalaman.add(tombolSelanjutnya);

        panel.add(panelDetail, BorderLayout.WEST);
        panel.add(panelHalaman, BorderLayout.EAST);

        add(panel, BorderLayout.SOUTH);
    }

    private void muatDataTransaksi() {

        try {

            List<Transaksi> daftar =
                    controller.ambilTransaksi(
                            halamanSaatIni,
                            jumlahData,
                            pencarianSaatIni,
                            tanggalSaatIni,
                            pembayaranSaatIni,
                            penyajianSaatIni
                    );

            modelTabel.setRowCount(0);

            NumberFormat formatRupiah =
                    NumberFormat.getNumberInstance(new Locale("id", "ID"));

            for (Transaksi transaksi : daftar) {

                modelTabel.addRow(new Object[]{
                        transaksi.getIdTransaksi(),
                        transaksi.getTanggal(),
                        transaksi.getWaktu(),
                        transaksi.getIdUser(),
                        transaksi.getIdPenyajian(),
                        "Rp " + formatRupiah.format(
                                transaksi.getTotalTransaksi()
                        ),
                        "Rp " + formatRupiah.format(
                                transaksi.getTotalBayar()
                        )
                });
            }

            labelHalaman.setText("Halaman " + halamanSaatIni);

            tombolSebelumnya.setEnabled(halamanSaatIni > 1);
            tombolSelanjutnya.setEnabled(daftar.size() == jumlahData);

            if (daftar.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Transaksi tidak ditemukan.",
                        "Informasi",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengambil data transaksi:\n"
                            + ex.getMessage(),
                    "Kesalahan API",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Menampilkan detail transaksi yang dipilih
    private void lihatDetailTransaksi() {

        int baris = tabelTransaksi.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Pilih transaksi terlebih dahulu!",
                    "Informasi",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        int barisModel = tabelTransaksi.convertRowIndexToModel(baris);
        int idTransaksi = Integer.parseInt(
                modelTabel.getValueAt(barisModel, 0).toString()
        );

        try {

            JsonObject data =
                    controller.ambilDetailTransaksi(idTransaksi);

            if (data == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Detail transaksi tidak ditemukan.",
                        "Informasi",
                        JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            tampilkanDetail(data);

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengambil detail transaksi:\n"
                            + ex.getMessage(),
                    "Kesalahan API",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Membuat tampilan detail transaksi
    private void tampilkanDetail(JsonObject data) {

        JsonObject transaksi = data.getAsJsonObject("transaksi");
        JsonArray daftarDetail = data.getAsJsonArray("detail");

        NumberFormat formatRupiah =
                NumberFormat.getNumberInstance(new Locale("id", "ID"));

        JPanel panelUtama = new JPanel(new BorderLayout(10, 15));
        panelUtama.setPreferredSize(new Dimension(650, 420));

        JPanel panelInformasi = new JPanel(new GridLayout(0, 2, 10, 8));

        panelInformasi.add(new JLabel("ID Transaksi:"));
        panelInformasi.add(new JLabel(teks(transaksi, "id_transaksi")));

        panelInformasi.add(new JLabel("Tanggal:"));
        panelInformasi.add(new JLabel(teks(transaksi, "tanggal")));

        panelInformasi.add(new JLabel("Waktu:"));
        panelInformasi.add(new JLabel(teks(transaksi, "waktu")));

        panelInformasi.add(new JLabel("ID Kasir:"));
        panelInformasi.add(new JLabel(teks(transaksi, "id_user")));

        panelInformasi.add(new JLabel("ID Pembayaran:"));
        panelInformasi.add(new JLabel(teks(transaksi, "id_pembayaran")));

        panelInformasi.add(new JLabel("ID Penyajian:"));
        panelInformasi.add(new JLabel(teks(transaksi, "id_penyajian")));

        String[] kolomDetail = {
                "Nama Menu",
                "Ukuran",
                "Harga",
                "Qty",
                "Subtotal"
        };

        DefaultTableModel modelDetail = new DefaultTableModel(
                kolomDetail, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (JsonElement elemen : daftarDetail) {

            JsonObject item = elemen.getAsJsonObject();

            modelDetail.addRow(new Object[]{
                    teks(item, "nama_menu"),
                    teks(item, "size_cup"),
                    "Rp " + formatRupiah.format(
                            angka(item, "harga")
                    ),
                    teks(item, "qty"),
                    "Rp " + formatRupiah.format(
                            angka(item, "sub_total")
                    )
            });
        }

        JTable tabelDetail = new JTable(modelDetail);
        tabelDetail.setRowHeight(28);

        JPanel panelBawah = new JPanel(new GridLayout(0, 2, 10, 8));

        panelBawah.add(new JLabel("Total Transaksi:"));
        panelBawah.add(new JLabel(
                "Rp " + formatRupiah.format(
                        angka(transaksi, "total_transaksi")
                )
        ));

        panelBawah.add(new JLabel("Total Bayar:"));
        panelBawah.add(new JLabel(
                "Rp " + formatRupiah.format(
                        angka(transaksi, "total_bayar")
                )
        ));

        panelBawah.add(new JLabel("Uang Dibayar:"));
        panelBawah.add(new JLabel(
                "Rp " + formatRupiah.format(
                        angka(transaksi, "uang")
                )
        ));

        panelBawah.add(new JLabel("Kembalian:"));
        panelBawah.add(new JLabel(
                "Rp " + formatRupiah.format(
                        angka(transaksi, "kembalian")
                )
        ));

        panelUtama.add(panelInformasi, BorderLayout.NORTH);
        panelUtama.add(
                new JScrollPane(tabelDetail),
                BorderLayout.CENTER
        );
        panelUtama.add(panelBawah, BorderLayout.SOUTH);

        JOptionPane.showMessageDialog(
                this,
                panelUtama,
                "Detail Transaksi",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private String teks(JsonObject objek, String nama) {

        if (objek == null || !objek.has(nama)
                || objek.get(nama).isJsonNull()) {
            return "-";
        }

        return objek.get(nama).getAsString();
    }

    private double angka(JsonObject objek, String nama) {

        if (objek == null || !objek.has(nama)
                || objek.get(nama).isJsonNull()) {
            return 0;
        }

        return objek.get(nama).getAsDouble();
    }
}
