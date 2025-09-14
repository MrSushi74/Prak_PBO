package pertemuan2.models;
import java.util.*;

public class Jurusan{
    public String kode;
    public String nama;
    public ArrayList<MataKuliah> mataKuliahList = new ArrayList<>();
    
    public Jurusan (String kode, String nama){
        this.kode = kode;
        this.nama = nama;
    }
}
