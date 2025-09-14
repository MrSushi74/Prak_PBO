package pertemuan2.repository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import pertemuan2.database.Database;
import pertemuan2.models.Jurusan;
public class JurusanRepository {
    private static final Connection conn;

    static {
        conn = Database.connect();
    }

    //INSERT
    public static void addJurusan (Jurusan jurusan){
        String sql = "INSERT INTO Jurusan (kodejurusan, nama) VALUES (?, ?)";
        try{
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, jurusan.kode);
            preparedStatement.setString(2, jurusan.nama);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //READ ALL
    public static List<Jurusan> getAllJurusan(){
        List<Jurusan> result = new ArrayList<>();
        String sql = "SELECT kodejurusan, nama FROM jurusan";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet resultSet = stmt.executeQuery();
            while (resultSet.next()) {
                result.add(new Jurusan(resultSet.getString("kodejurusan"), resultSet.getString("nama")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
    //READ BY KODE
    public static Jurusan findJurusan(String kode){
        String sql = "SELECT kodejurusan, nama FROM Jurusan WHERE kodejurusan =?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, kode);
            ResultSet resultSet = stmt.executeQuery();
            if (resultSet.next()) {
                Jurusan jurusan = new Jurusan(resultSet.getString("kodejurusan"), resultSet.getString("nama"));
                // Populate mataKuliahList from DB
                jurusan.mataKuliahList = new ArrayList<>(pertemuan2.repository.MataKuliahRepository.getMataKuliahByJurusan(jurusan.kode));
                return jurusan;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    //UPDATE
    public static void updateJurusan(Jurusan jurusan){
        String sql = "Update Jurusan SET kodejurusan = ? WHERE nama = ? ";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, jurusan.kode);
            stmt.setString(2, jurusan.nama);
            stmt.executeUpdate();
        } catch(SQLException e){
            e.printStackTrace();
        }
    }

    //DELETE 
    public static void deleteJurusan(String nama){
        String sql = "DELETE FROM Jurusan WhERE nama = ?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1,nama);
            stmt.executeUpdate();
        } catch(SQLException e){
            e.printStackTrace();
        }
    }

    
}
