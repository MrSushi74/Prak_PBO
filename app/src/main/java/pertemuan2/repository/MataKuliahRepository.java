
package pertemuan2.repository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import pertemuan2.database.Database;
import pertemuan2.models.MataKuliah;

public class MataKuliahRepository {
    private static final Connection conn;

    static {
        conn = Database.connect();
    }

    // GET ALL MATAKULIAH FOR A JURUSAN
    public static List<MataKuliah> getMataKuliahByJurusan(String kodeJurusan) {
        List<MataKuliah> result = new ArrayList<>();
        // Assuming a junction table jurusan_matakuliah(kode_jurusan, kode_matkul)
        String sql = "SELECT mk.kode, mk.nama, mk.sks FROM MataKuliah mk " +
                     "JOIN jurusanmatakuliah jm ON mk.kode = jm.kodematkuljunction " +
                     "WHERE jm.kodejurusanjunction = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, kodeJurusan);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                result.add(new MataKuliah(rs.getString("kode"), rs.getString("nama"), rs.getInt("sks")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    //INSERT
    public static void addMataKuliah (MataKuliah matkul){
        String sql = "INSERT INTO MataKuliah (kode, nama, sks) VALUES (?, ?, ?)";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, matkul.kode);
            stmt.setString(2,matkul.nama);
            stmt.setInt(3, matkul.sks);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }  
    }

    //DELETE
    public static void deleteMataKuliah (String nama){
        String sql = "DELETE FROM MataKuliah WHERE nama = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nama);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //INSERT TO JURUSAN via junction table
    public static void addMatkuljurusan (String kode_jurusan, String kode_matkul){
        String sql = "INSERT INTO jurusanmatakuliah (kodejurusanjunction, kodematkuljunction) VALUES (?,?)";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, kode_jurusan);
            stmt.setString(2, kode_matkul);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //READ ALL
    public static List<MataKuliah> getAllMatakuliah (){
        List<MataKuliah> result = new ArrayList<>();
        String sql = "SELECT kode, nama, sks FROM MataKuliah";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet resultSet = stmt.executeQuery();
            while (resultSet.next()) {
                result.add(new MataKuliah(resultSet.getString("kode"), resultSet.getString("nama"), resultSet.getInt("sks")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
}
