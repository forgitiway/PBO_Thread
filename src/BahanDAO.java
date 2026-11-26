import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BahanDAO {
    public static void tambahBahan(String nama, int stok, String satuan)
            throws SQLException {
        String sql = "INSERT INTO bahan (nama_bahan, stok, satuan) VALUES (?, ?, ?)";
        try (Connection koneksi = Koneksi.getConnection()) {
            koneksi.setAutoCommit(false);
            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setString(1, nama);
                ps.setInt(2, stok);
                ps.setString(3, satuan);
                ps.executeUpdate();
                koneksi.commit();
                System.out.println("Bahan berhasil ditambahkan!");
            } catch (SQLException e) {
                koneksi.rollback();
                throw e;
            }
        }
    }
    public static void tampilBahan() throws SQLException {
        String sql = "SELECT * FROM bahan";
        try (Connection koneksi = Koneksi.getConnection();
             PreparedStatement ps = koneksi.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\n=== DATA STOK CAFESTOCK ===");
            while (rs.next()) {
                System.out.println("ID     : " + rs.getInt("id"));
                System.out.println("Nama   : " + rs.getString("nama_bahan"));
                System.out.println("Stok   : " + rs.getInt("stok"));
                System.out.println("Satuan : " + rs.getString("satuan"));
                System.out.println("--------------------------");
            }
        }
    }
    public static void updateBahan(int id, String nama, int stok, String satuan)
            throws SQLException {
        String sql = "UPDATE bahan SET nama_bahan = ?, stok = ?, satuan = ? WHERE id = ?";
        try (Connection koneksi = Koneksi.getConnection()) {
            koneksi.setAutoCommit(false);
            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setString(1, nama);
                ps.setInt(2, stok);
                ps.setString(3, satuan);
                ps.setInt(4, id);
                ps.executeUpdate();
                koneksi.commit();
                System.out.println("Data bahan berhasil diubah!");
            } catch (SQLException e) {
                koneksi.rollback();
                throw e;
            }
        }
    }
    public static void hapusBahan(int id) throws SQLException {
        String sql = "DELETE FROM bahan WHERE id = ?";
        try (Connection koneksi = Koneksi.getConnection()) {
            koneksi.setAutoCommit(false);
            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
                koneksi.commit();
                System.out.println("Bahan berhasil dihapus!");
            } catch (SQLException e) {
                koneksi.rollback();
                throw e;
            }
        }
    }
    public static List<Bahan> ambilSemuaBahan() throws SQLException {
        List<Bahan> daftarBahan = new ArrayList<>();
        String sql = "SELECT * FROM bahan";
        try (Connection koneksi = Koneksi.getConnection();
             PreparedStatement ps = koneksi.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Bahan bahan = new Bahan(
                    rs.getInt("id"),
                    rs.getString("nama_bahan"),
                    rs.getInt("stok"),
                    rs.getString("satuan")
                );
                daftarBahan.add(bahan);
            }
        }
        return daftarBahan;
    }
}