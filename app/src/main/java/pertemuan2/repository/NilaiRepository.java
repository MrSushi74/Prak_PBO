
package pertemuan2.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import pertemuan2.database.Database;

public class NilaiRepository {
    private static final Connection conn;
    static {
        conn = Database.connect();
    }

    public static java.util.Map<String, String> getNilaiByNim(String nim) {
        java.util.Map<String, String> nilaiMap = new java.util.HashMap<>();
        String sql = "SELECT matkul, nilai FROM nilai WHERE nim = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nim);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                nilaiMap.put(rs.getString("matkul"), rs.getString("nilai"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nilaiMap;
    }

    public static void insertNilai(String nim, String nilai, String matkul) {
        String sql = "INSERT INTO nilai (nim, nilai, matkul) VALUES (?, ?, ?)";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nim);
            stmt.setString(2, nilai);
            stmt.setString(3, matkul);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
