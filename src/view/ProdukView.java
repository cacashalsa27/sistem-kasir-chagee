package view;

import controller.ProdukController;
import model.Produk;
import com.google.gson.JsonObject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.util.List;

public class ProdukView extends JPanel {

    private final ProdukController controller;
    private JTable tabelProduk;
    private DefaultTableModel modelTabel;

    private final Color warnaBiru = new Color(38, 105, 190);
    private final Color warnaLatar = new Color(242, 245, 249);

    public ProdukView() {

        controller = new ProdukController();

        setLayout(new BorderLayout(15, 15));
        setBackground(warnaLatar);
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        buatHeader();
        buatTabel();
        buatTombol();

        muatDataProduk();
    }

    private void buatHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel judul = new JLabel("Management Menu");
        judul.setFont(new Font("Arial", Font.BOLD, 26));
        judul.setForeground(new Color(35, 45, 60));

        JLabel deskripsi = new JLabel(
                "Kelola nama menu, kategori, dan harga produk."
        );
        deskripsi.setFont(new Font("Arial", Font.PLAIN, 13));
        deskripsi.setForeground(Color.GRAY);

        JPanel teks = new JPanel();
        teks.setOpaque(false);
        teks.setLayout(new BoxLayout(teks, BoxLayout.Y_AXIS));
        teks.add(judul);
        teks.add(Box.createVerticalStrut(7));
        teks.add(deskripsi);

        header.add(teks, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);
    }

    private void buatTabel() {

        String[] kolom = {
                "ID Menu",
                "Nama Menu",
                "Kategori",
                "Harga M",
                "Harga L"
        };

        modelTabel = new DefaultTableModel(kolom, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelProduk = new JTable(modelTabel);
        tabelProduk.setRowHeight(35);
        tabelProduk.setFont(new Font("Arial", Font.PLAIN, 13));
        tabelProduk.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        tabelProduk.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tabelProduk.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(tabelProduk);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 232))
        );

        add(scrollPane, BorderLayout.CENTER);
    }

    private void buatTombol() {

        JPanel panelTombol = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 0)
        );

        panelTombol.setOpaque(false);

        JButton tambah = buatTombol("Tambah Menu");
        JButton edit = buatTombol("Edit Menu");
        JButton hapus = buatTombol("Hapus Menu");
        JButton refresh = buatTombol("Refresh");

        tambah.addActionListener(e -> tambahProduk());
        edit.addActionListener(e -> editProduk());
        hapus.addActionListener(e -> hapusProduk());
        refresh.addActionListener(e -> muatDataProduk());

        panelTombol.add(tambah);
        panelTombol.add(edit);
        panelTombol.add(hapus);
        panelTombol.add(refresh);

        add(panelTombol, BorderLayout.SOUTH);
    }

    private JButton buatTombol(String teks) {

        JButton tombol = new JButton(teks);
        tombol.setFont(new Font("Arial", Font.BOLD, 12));
        tombol.setForeground(Color.WHITE);
        tombol.setBackground(warnaBiru);
        tombol.setFocusPainted(false);
        tombol.setBorderPainted(false);
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tombol.setPreferredSize(new Dimension(125, 38));

        return tombol;
    }

    private void muatDataProduk() {

        try {

            List<Produk> daftarProduk =
                    controller.ambilSemuaProduk();

            modelTabel.setRowCount(0);

            for (Produk produk : daftarProduk) {

                modelTabel.addRow(new Object[]{
                        produk.getIdMenu(),
                        produk.getNamaMenu(),
                        produk.getKategori(),
                        produk.getHargaM(),
                        produk.getHargaL()
                });
            }

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengambil data menu dari server.\n"
                            + ex.getMessage(),
                    "Kesalahan API",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    
    private void tambahProduk() {

        try {

            // Mengambil kategori dari API
            List<JsonObject> daftarKategori =
                    controller.ambilKategori();

            JTextField inputNama = new JTextField(20);
            JTextField inputHargaM = new JTextField(20);
            JTextField inputHargaL = new JTextField(20);

            JComboBox<JsonObject> inputKategori =
                    new JComboBox<>();

            for (JsonObject kategori : daftarKategori) {
                inputKategori.addItem(kategori);
            }

            inputKategori.setRenderer(new DefaultListCellRenderer() {
                @Override
                public Component getListCellRendererComponent(
                        JList<?> list,
                        Object value,
                        int index,
                        boolean isSelected,
                        boolean cellHasFocus
                ) {
                    super.getListCellRendererComponent(
                            list, value, index,
                            isSelected, cellHasFocus
                    );

                    if (value instanceof JsonObject) {
                        setText(
                                ((JsonObject) value)
                                        .get("kategori_menu")
                                        .getAsString()
                        );
                    }

                    return this;
                }
            });

            JPanel form = new JPanel(new GridLayout(4, 2, 10, 12));

            form.add(new JLabel("Nama Menu:"));
            form.add(inputNama);

            form.add(new JLabel("Kategori:"));
            form.add(inputKategori);

            form.add(new JLabel("Harga M:"));
            form.add(inputHargaM);

            form.add(new JLabel("Harga L:"));
            form.add(inputHargaL);

            int pilihan = JOptionPane.showConfirmDialog(
                    this,
                    form,
                    "Tambah Menu Baru",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (pilihan != JOptionPane.OK_OPTION) {
                return;
            }

            String nama = inputNama.getText().trim();

            if (nama.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Nama menu tidak boleh kosong!"
                );
                return;
            }

            if (inputKategori.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Silakan pilih kategori menu!"
                );
                return;
            }

            int hargaM;
            int hargaL;

            try {
                hargaM = Integer.parseInt(inputHargaM.getText().trim());
                hargaL = Integer.parseInt(inputHargaL.getText().trim());

                if (hargaM <= 0 || hargaL <= 0) {
                    throw new NumberFormatException();
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Harga harus berupa angka dan lebih dari 0!",
                        "Validasi",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            JsonObject kategoriTerpilih =
                    (JsonObject) inputKategori.getSelectedItem();

            int idKategori = kategoriTerpilih
                    .get("id_kategori")
                    .getAsInt();

            JsonObject response = controller.tambahProduk(
                    nama,
                    idKategori,
                    hargaM,
                    hargaL
            );

            if (response.get("success").getAsBoolean()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Menu berhasil ditambahkan!"
                );

                muatDataProduk();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        response.get("message").getAsString(),
                        "Gagal Menambahkan Menu",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menghubungi server:\n" + ex.getMessage(),
                    "Kesalahan API",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void editProduk() {

        int baris = tabelProduk.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Silakan pilih menu yang ingin diedit!"
            );
            return;
        }

        // Mengambil data dari baris yang dipilih
        int barisModel = tabelProduk.convertRowIndexToModel(baris);

        int idMenu = Integer.parseInt(
                modelTabel.getValueAt(barisModel, 0).toString()
        );

        String namaLama = modelTabel.getValueAt(barisModel, 1).toString();
        String kategoriLama = modelTabel.getValueAt(barisModel, 2).toString();
        String hargaMLama = modelTabel.getValueAt(barisModel, 3).toString();
        String hargaLLama = modelTabel.getValueAt(barisModel, 4).toString();

        try {

            List<JsonObject> daftarKategori = controller.ambilKategori();

            JTextField inputNama = new JTextField(namaLama, 20);
            JTextField inputHargaM = new JTextField(hargaMLama, 20);
            JTextField inputHargaL = new JTextField(hargaLLama, 20);

            JComboBox<JsonObject> inputKategori = new JComboBox<>();

            for (JsonObject kategori : daftarKategori) {
                inputKategori.addItem(kategori);

                if (kategori.get("kategori_menu").getAsString()
                        .equalsIgnoreCase(kategoriLama)) {
                    inputKategori.setSelectedItem(kategori);
                }
            }

            inputKategori.setRenderer(new DefaultListCellRenderer() {
                @Override
                public Component getListCellRendererComponent(
                        JList<?> list,
                        Object value,
                        int index,
                        boolean isSelected,
                        boolean cellHasFocus
                ) {
                    super.getListCellRendererComponent(
                            list, value, index, isSelected, cellHasFocus
                    );

                    if (value instanceof JsonObject) {
                        setText(((JsonObject) value)
                                .get("kategori_menu").getAsString());
                    }

                    return this;
                }
            });

            JPanel form = new JPanel(new GridLayout(4, 2, 10, 12));

            form.add(new JLabel("Nama Menu:"));
            form.add(inputNama);

            form.add(new JLabel("Kategori:"));
            form.add(inputKategori);

            form.add(new JLabel("Harga M:"));
            form.add(inputHargaM);

            form.add(new JLabel("Harga L:"));
            form.add(inputHargaL);

            int pilihan = JOptionPane.showConfirmDialog(
                    this,
                    form,
                    "Edit Menu",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (pilihan != JOptionPane.OK_OPTION) {
                return;
            }

            String nama = inputNama.getText().trim();

            if (nama.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Nama menu tidak boleh kosong!"
                );
                return;
            }

            if (inputKategori.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Silakan pilih kategori menu!"
                );
                return;
            }

            int hargaM;
            int hargaL;

            try {
                hargaM = Integer.parseInt(inputHargaM.getText().trim());
                hargaL = Integer.parseInt(inputHargaL.getText().trim());

                if (hargaM <= 0 || hargaL <= 0) {
                    throw new NumberFormatException();
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Harga harus berupa angka dan lebih dari 0!",
                        "Validasi",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            JsonObject kategoriTerpilih =
                    (JsonObject) inputKategori.getSelectedItem();

            int idKategori = kategoriTerpilih
                    .get("id_kategori").getAsInt();

            JsonObject response = controller.editProduk(
                    idMenu,
                    nama,
                    idKategori,
                    hargaM,
                    hargaL
            );

            if (response.get("success").getAsBoolean()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Menu berhasil diperbarui!"
                );

                muatDataProduk();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        response.get("message").getAsString(),
                        "Gagal Mengedit Menu",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menghubungi server:\n" + ex.getMessage(),
                    "Kesalahan API",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    
    private void hapusProduk() {

        int baris = tabelProduk.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Silakan pilih menu yang ingin dihapus!"
            );
            return;
        }

        int barisModel = tabelProduk.convertRowIndexToModel(baris);

        int idMenu = Integer.parseInt(
                modelTabel.getValueAt(barisModel, 0).toString()
        );

        String namaMenu = modelTabel.getValueAt(barisModel, 1).toString();

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Apakah kamu yakin ingin menghapus menu "
                        + namaMenu + "?",
                "Konfirmasi Hapus Menu",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            JsonObject response = controller.hapusProduk(idMenu);

            if (response.get("success").getAsBoolean()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Menu berhasil dihapus!"
                );

                muatDataProduk();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        response.get("message").getAsString(),
                        "Gagal Menghapus Menu",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menghubungi server:\n" + ex.getMessage(),
                    "Kesalahan API",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
