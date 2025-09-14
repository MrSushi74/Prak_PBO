package pertemuan2.models;
import java.util.*;

public class Mahasiswa {
    public String nim;
    public String nama;
    public Jurusan jurusan;
    public Map <MataKuliah, String> indexNilai; //4=A 3=B 2=C 1=D 0=E
    
    public Mahasiswa (String nim, String nama, Jurusan jurusan){
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
    }
}
