import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FormCafeStock extends JFrame {
    private JTextField txtNama;
    private JTextField txtStok;
    private JTextField txtSatuan;
    private JTable tabelBahan;
    private DefaultTableModel modelTabel;
    private JButton btnTambah;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnRefresh;
    private JLabel lblStatus;

    public FormCafeStock() {
        setTitle("CafeStock - Sistem Manajemen Stok");
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelUtama = new JPanel(new BorderLayout(10, 10));
        panelUtama.setBackground(new Color(245, 239, 230));
        panelUtama.setBorder( BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblJudul = new JLabel("CAFESTOCK - DATA STOK BAHAN",SwingConstants.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 22));
        lblJudul.setForeground(Color.WHITE);

        JPanel panelJudul = new JPanel(new BorderLayout());
        panelJudul.setBackground(new Color(101, 67, 33));
        panelJudul.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        panelJudul.add(lblJudul, BorderLayout.CENTER);

        JPanel panelForm = new JPanel(new GridLayout(3, 2, 10, 10));
        panelForm.setBackground(new Color(245, 239, 230));
        panelForm.setBorder(BorderFactory.createTitledBorder("Form Data Bahan"));

        txtNama = new JTextField();
        txtStok = new JTextField();
        txtSatuan = new JTextField();

        panelForm.add(new JLabel("Nama Bahan"));
        panelForm.add(txtNama);
        panelForm.add(new JLabel("Stok"));
        panelForm.add(txtStok);
        panelForm.add(new JLabel("Satuan"));
        panelForm.add(txtSatuan);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelTombol.setBackground(new Color(245, 239, 230));

        btnTambah = new JButton("Tambah");
        btnUbah = new JButton("Ubah");
        btnHapus = new JButton("Hapus");
        btnRefresh = new JButton("Refresh");

        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnRefresh);

        JPanel panelAtas = new JPanel(new BorderLayout(10, 10));
        panelAtas.setBackground(new Color(245, 239, 230));
        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        String[] kolom = {"ID", "Nama Bahan", "Stok", "Satuan"};
        modelTabel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelBahan = new JTable(modelTabel);
        tabelBahan.setRowHeight(25);
        JScrollPane scrollTabel = new JScrollPane(tabelBahan);
        JPanel panelKonten = new JPanel(new BorderLayout(10, 10));
        panelKonten.setBackground(new Color(245, 239, 230));
        panelKonten.add(panelAtas, BorderLayout.NORTH);
        panelKonten.add(scrollTabel, BorderLayout.CENTER);

        lblStatus = new JLabel("Menyiapkan aplikasi...");
        lblStatus.setForeground(new Color(101, 67, 33));

        panelUtama.add(panelJudul, BorderLayout.NORTH);
        panelUtama.add(panelKonten, BorderLayout.CENTER);

        add(panelUtama, BorderLayout.CENTER);
        add(lblStatus, BorderLayout.SOUTH);

        btnTambah.addActionListener(e -> prosesTambah());
        btnUbah.addActionListener(e -> prosesUbah());
        btnHapus.addActionListener(e -> prosesHapus());
        btnRefresh.addActionListener(e -> tampilkanData("Data berhasil diperbarui"));

        tabelBahan.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int baris = tabelBahan.getSelectedRow();
                if (baris != -1) {
                    txtNama.setText(modelTabel.getValueAt(baris, 1).toString() );
                    txtStok.setText(modelTabel.getValueAt(baris, 2).toString());
                    txtSatuan.setText(modelTabel.getValueAt(baris, 3).toString());
                }
            }
        });
        tampilkanData("Data berhasil dimuat");
    }
    private void tampilkanData(String statusBerhasil) {
        lblStatus.setText("Memuat data...");
        new Thread(() -> {
            try {
                var daftarBahan = BahanDAO.ambilSemuaBahan();
                SwingUtilities.invokeLater(() -> {
                    modelTabel.setRowCount(0);
                    for (Bahan bahan : daftarBahan) {
                        modelTabel.addRow(new Object[] {
                            bahan.getId(),
                            bahan.getNamaBahan(),
                            bahan.getStok(),
                            bahan.getSatuan()
                        });
                    }
                    lblStatus.setText(statusBerhasil);
                });
            } catch (SQLException e) {
                SwingUtilities.invokeLater(() -> {
                    lblStatus.setText("Gagal memuat data!");
                    JOptionPane.showMessageDialog(this,e.getMessage(),"Kesalahan Database",JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }
    private void prosesTambah() {
        String nama = txtNama.getText().trim();
        String stokText = txtStok.getText().trim();
        String satuan = txtSatuan.getText().trim();
        if (nama.isEmpty() || stokText.isEmpty() || satuan.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Semua data harus diisi!" );
            return;
        }
        int stok;
        try {
            stok = Integer.parseInt(stokText);
            if (stok < 0) {
                JOptionPane.showMessageDialog(this, "Stok tidak boleh negatif!");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,"Stok harus berupa angka!");
            return;
        }
        btnTambah.setEnabled(false);
        lblStatus.setText("Saving...");
        new Thread(() -> {
            try {
                BahanDAO.tambahBahan(nama, stok, satuan);
                SwingUtilities.invokeLater(() -> {
                    txtNama.setText("");
                    txtStok.setText("");
                    txtSatuan.setText("");
                    btnTambah.setEnabled(true);
                    tampilkanData("Data berhasil ditambahkan");
                });
            } catch (SQLException e) {
                SwingUtilities.invokeLater(() -> {
                    btnTambah.setEnabled(true);
                    lblStatus.setText("Gagal menambahkan data!");
                    JOptionPane.showMessageDialog( this, e.getMessage(), "Kesalahan Database", JOptionPane.ERROR_MESSAGE );
                });
            }
        }).start();
    }
    private void prosesUbah() {
        int baris = tabelBahan.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin diubah!");
            return;
        }
        String nama = txtNama.getText().trim();
        String stokText = txtStok.getText().trim();
        String satuan = txtSatuan.getText().trim();
        if (nama.isEmpty() || stokText.isEmpty() || satuan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua data harus diisi!");
            return;
        }
        int id = Integer.parseInt(modelTabel.getValueAt(baris, 0).toString());
        int stok;
        try {
            stok = Integer.parseInt(stokText);
            if (stok < 0) {
                JOptionPane.showMessageDialog(this, "Stok tidak boleh negatif!" );
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog( this, "Stok harus berupa angka!" );
            return;
        }
        btnUbah.setEnabled(false);
        lblStatus.setText("Updating...");
        new Thread(() -> {
            try {
                BahanDAO.updateBahan(id, nama, stok, satuan);
                SwingUtilities.invokeLater(() -> {
                    txtNama.setText("");
                    txtStok.setText("");
                    txtSatuan.setText("");
                    tabelBahan.clearSelection();
                    btnUbah.setEnabled(true);
                    tampilkanData("Data berhasil diubah");
                });
            } catch (SQLException e) {
                SwingUtilities.invokeLater(() -> {
                    btnUbah.setEnabled(true);
                    lblStatus.setText("Gagal mengubah data!");
                    JOptionPane.showMessageDialog(this,e.getMessage(),"Kesalahan Database",JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }
    private void prosesHapus() {
        int baris = tabelBahan.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!");
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data ini?","Konfirmasi Hapus",JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }
        int id = Integer.parseInt(modelTabel.getValueAt(baris, 0).toString());
        btnHapus.setEnabled(false);
        lblStatus.setText("Deleting...");
        new Thread(() -> {
            try {
                BahanDAO.hapusBahan(id);
                SwingUtilities.invokeLater(() -> {
                    txtNama.setText("");
                    txtStok.setText("");
                    txtSatuan.setText("");
                    tabelBahan.clearSelection();
                    btnHapus.setEnabled(true);
                    tampilkanData("Data berhasil dihapus");
                });
            } catch (SQLException e) {
                SwingUtilities.invokeLater(() -> {
                    btnHapus.setEnabled(true);
                    lblStatus.setText("Gagal menghapus data!");
                    JOptionPane.showMessageDialog(this,e.getMessage(), "Kesalahan Database",JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FormCafeStock form = new FormCafeStock();
            form.setVisible(true);
        });
    }
}