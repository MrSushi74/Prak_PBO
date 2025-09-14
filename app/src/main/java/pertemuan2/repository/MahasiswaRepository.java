package pertemuan2.repository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import pertemuan2.database.Database;
import pertemuan2.models.Jurusan;
import pertemuan2.models.Mahasiswa;

public class MahasiswaRepository {
    private static final Connection conn;

    static {
        conn = Database.connect();
    }

    //INSERT
    public static void addMahasiswa(Mahasiswa mhs){
        String sql = "INSERT INTO mahasiswa (nim, namamh, jurusankode) VALUES (?, ?, ?)";
        try {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, mhs.nim);
            preparedStatement.setString(2, mhs.nama);
            preparedStatement.setString(3, mhs.jurusan.kode);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Mahasiswa berhasil ditambahkan!");
    }

    //READ ALL
    public static List<Mahasiswa> getAllMahasiswa() {
    List<Mahasiswa> result = new ArrayList<>();

    // Single SQL string with proper aliases for the Jurusan columns
    String sql = "SELECT m.nim, m.namamh, m.jurusankode, " +
                 "j.kodejurusan AS kodejurusan, " +
                 "j.nama AS nama " +
                 "FROM mahasiswa m " +
                 "JOIN jurusan j ON m.jurusankode = j.kodejurusan";

    try (PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            Jurusan jurusan = new Jurusan(
                rs.getString("kodejurusan"),   // alias from query
                rs.getString("nama")    // alias from query
            );

            Mahasiswa mhs = new Mahasiswa(
                rs.getString("nim"),
                rs.getString("namamh"),
                jurusan
            );

            result.add(mhs);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return result;
}


    //READ BY NIM
    public static Mahasiswa findMahasiswa(String nim) {
    Mahasiswa mahasiswa = null;

    String sql =
        "SELECT m.nim, m.namamh, m.jurusankode, j.kodejurusan AS kodejurusan, j.nama AS nama FROM mahasiswa m JOIN jurusan j ON m.jurusankode = j.kodejurusan WHERE m.nim = ?";

    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, nim);
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                Jurusan jurusan = new Jurusan(
                    rs.getString("kodejurusan"),
                    rs.getString("nama")
                );

                mahasiswa = new Mahasiswa(
                    rs.getString("nim"),
                    rs.getString("namamh"),
                    jurusan
                );
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return mahasiswa;
    }


    //UPDATE
    public static void updateMahasiswa (Mahasiswa mhs){
        String sql = "UPDATE mahasiswa SET namamh = ? WHERE nim =?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, mhs.nama);
            stmt.setString(2, mhs.nim);
            stmt.executeUpdate();
        } catch(SQLException e){
            e.printStackTrace();
        }
    }

    //DELETE
    public static void deleteMahasiswa (String nim){
        String sql = "DELETE FROM mahasiswa WHERE nim=?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nim);
            stmt.executeUpdate();
        } catch(SQLException e){
            e.printStackTrace();
        }
    }

}
