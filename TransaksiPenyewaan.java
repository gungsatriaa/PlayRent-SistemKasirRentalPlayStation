import java.time.LocalDate;

public class TransaksiPenyewaan {
    public String kodeTransaksi;
    public String namaPelanggan;
    public String kodeUnit;
    public String jenisPlayStation;
    public int tarifPerHari;
    public int durasiPenyewaan; // Jumlah hari sewa.
    public int totalBiaya;
    public LocalDate tanggalPenyewaan;
    public LocalDate tanggalPenyelesaian;
    public boolean selesai;

    public TransaksiPenyewaan(String kodeTransaksi, String namaPelanggan, String kodeUnit,
            String jenisPlayStation, int tarifPerHari, int durasiPenyewaan, int totalBiaya,
            LocalDate tanggalPenyewaan, LocalDate tanggalPenyelesaian, boolean selesai) {
        this.kodeTransaksi = kodeTransaksi;
        this.namaPelanggan = namaPelanggan;
        this.kodeUnit = kodeUnit;
        this.jenisPlayStation = jenisPlayStation;
        this.tarifPerHari = tarifPerHari;
        this.durasiPenyewaan = durasiPenyewaan;
        this.totalBiaya = totalBiaya;
        this.tanggalPenyewaan = tanggalPenyewaan;
        this.tanggalPenyelesaian = tanggalPenyelesaian;
        this.selesai = selesai;
    }
}
