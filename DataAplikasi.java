import java.util.ArrayList;

public class DataAplikasi {
    public ArrayList<Pengguna> daftarPengguna;
    public ArrayList<UnitPlayStation> daftarUnit;
    public ArrayList<TransaksiPenyewaan> daftarTransaksi;

    public DataAplikasi() {
        daftarPengguna = new ArrayList<>();
        daftarUnit = new ArrayList<>();
        daftarTransaksi = new ArrayList<>();

        daftarPengguna.add(new Pengguna("1", "admin", "admin123", "Admin Sistem"));
    }
}
