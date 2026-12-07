import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BukuApp extends JFrame {

    static class Buku {
        String id, judul, penulis;
        int tahun;

        Buku(String id, String judul, String penulis, int tahun) {
            this.id = id;
            this.judul = judul;
            this.penulis = penulis;
            this.tahun = tahun;
        }
    }

    private static final String FILE_CSV = "buku.csv";

    // Collections: semua data disimpan di ArrayList
    private final List<Buku> data = new ArrayList<>();

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Judul", "Penulis", "Tahun"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    private final JTable tabel = new JTable(model);
    private final JTextField tfId = new JTextField();
    private final JTextField tfJudul = new JTextField();
    private final JTextField tfPenulis = new JTextField();
    private final JTextField tfTahun = new JTextField();
    private final JTextField tfCari = new JTextField(15);

    public BukuApp() {
        super("Manajemen Data Buku");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(650, 480);
        setLocationRelativeTo(null);

        // Panel cari (atas)
        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnCari = new JButton("Cari");
        panelCari.add(new JLabel("Cari judul/penulis:"));
        panelCari.add(tfCari);
        panelCari.add(btnCari);

        // Panel form + tombol (bawah)
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.add(new JLabel("ID"));
        form.add(tfId);
        form.add(new JLabel("Judul"));
        form.add(tfJudul);
        form.add(new JLabel("Penulis"));
        form.add(tfPenulis);
        form.add(new JLabel("Tahun"));
        form.add(tfTahun);

        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersih = new JButton("Bersihkan");
        JPanel panelTombol = new JPanel();
        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBersih);

        JPanel bawah = new JPanel(new BorderLayout(5, 5));
        bawah.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        bawah.add(form, BorderLayout.CENTER);
        bawah.add(panelTombol, BorderLayout.SOUTH);

        add(panelCari, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);

        // Klik baris tabel -> isi form
        tabel.getSelectionModel().addListSelectionListener(e -> {
            int r = tabel.getSelectedRow();
            if (!e.getValueIsAdjusting() && r >= 0) {
                tfId.setText(model.getValueAt(r, 0).toString());
                tfJudul.setText(model.getValueAt(r, 1).toString());
                tfPenulis.setText(model.getValueAt(r, 2).toString());
                tfTahun.setText(model.getValueAt(r, 3).toString());
            }
        });

        btnTambah.addActionListener(e -> aksi(this::tambah));
        btnUbah.addActionListener(e -> aksi(this::ubah));
        btnHapus.addActionListener(e -> aksi(this::hapus));
        btnBersih.addActionListener(e -> bersihkan());
        btnCari.addActionListener(e -> tampilkan(tfCari.getText()));

        muatCsv();
        tampilkan("");
    }

    // ===== CRUD =====

    private void tambah() {
        Buku b = bacaForm();
        if (cari(b.id) != null) {
            throw new IllegalArgumentException("ID " + b.id + " sudah ada.");
        }
        data.add(b);
        simpanCsv();
        tampilkan("");
        bersihkan();
    }

    private void ubah() {
        Buku b = bacaForm();
        Buku lama = cari(b.id);
        if (lama == null) {
            throw new IllegalArgumentException("ID " + b.id + " tidak ditemukan.");
        }
        data.set(data.indexOf(lama), b);
        simpanCsv();
        tampilkan("");
        bersihkan();
    }

    private void hapus() {
        String id = tfId.getText().trim().toUpperCase();
        Buku b = cari(id);
        if (b == null) {
            throw new IllegalArgumentException("Pilih data yang ingin dihapus.");
        }
        int ok = JOptionPane.showConfirmDialog(this, "Hapus buku \"" + b.judul + "\"?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            data.remove(b);
            simpanCsv();
            tampilkan("");
            bersihkan();
        }
    }

    // ===== Helper =====

    // Java exception: semua error input ditangkap di sini
    private void aksi(Runnable r) {
        try {
            r.run();
        } catch (NumberFormatException e) {
            pesan("Tahun harus berupa angka.");
        } catch (IllegalArgumentException e) {
            pesan(e.getMessage());
        }
    }

    // String operation: trim, toUpperCase, replace
    private Buku bacaForm() {
        String id = tfId.getText().trim().toUpperCase();
        String judul = tfJudul.getText().trim().replace(",", " ");
        String penulis = tfPenulis.getText().trim().replace(",", " ");
        String tahun = tfTahun.getText().trim();
        if (id.isEmpty() || judul.isEmpty() || penulis.isEmpty() || tahun.isEmpty()) {
            throw new IllegalArgumentException("Semua field wajib diisi.");
        }
        return new Buku(id, judul, penulis, Integer.parseInt(tahun));
    }

    private Buku cari(String id) {
        for (Buku b : data) {
            if (b.id.equals(id)) return b;
        }
        return null;
    }

    // Tampilkan data ke tabel, bisa difilter dengan kata kunci (String.contains)
    private void tampilkan(String kunci) {
        String k = kunci.trim().toLowerCase();
        model.setRowCount(0);
        for (Buku b : data) {
            if (k.isEmpty() || (b.judul + " " + b.penulis).toLowerCase().contains(k)) {
                model.addRow(new Object[]{b.id, b.judul, b.penulis, b.tahun});
            }
        }
    }

    private void bersihkan() {
        tfId.setText("");
        tfJudul.setText("");
        tfPenulis.setText("");
        tfTahun.setText("");
        tabel.clearSelection();
    }

    private void pesan(String teks) {
        JOptionPane.showMessageDialog(this, teks, "Info", JOptionPane.WARNING_MESSAGE);
    }

    // ===== File I/O (CSV) =====

    private void simpanCsv() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_CSV))) {
            for (Buku b : data) {
                pw.println(String.join(",", b.id, b.judul, b.penulis, String.valueOf(b.tahun)));
            }
        } catch (IOException e) {
            pesan("Gagal menyimpan file: " + e.getMessage());
        }
    }

    private void muatCsv() {
        File f = new File(FILE_CSV);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                String[] p = baris.split(",");
                if (p.length == 4) {
                    data.add(new Buku(p[0], p[1], p[2], Integer.parseInt(p[3])));
                }
            }
        } catch (IOException | NumberFormatException e) {
            pesan("Gagal membaca file: " + e.getMessage());
        }
    }


    public static void main(String[] args) {
        System.out.println("Program mulai");

        try {
            SwingUtilities.invokeLater(() -> {
                try {
                    System.out.println("Membuat tampilan...");

                    BukuApp app = new BukuApp();

                    System.out.println("Constructor selesai");

                    app.setVisible(true);

                    System.out.println("Jendela berhasil ditampilkan");

                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null, e.getMessage());
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}