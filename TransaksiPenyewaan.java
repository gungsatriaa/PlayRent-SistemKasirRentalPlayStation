public class TransaksiPenyewaan {
    public String kodeTransaksi;
    public String namaPelanggan;
    public String kodeUnit;
    public String jenisPlayStation;
    public int tarifPerHari;
    public int durasiPenyewaan;
    public int totalBiaya;
    public String tanggalPenyewaan;
    public String tanggalPenyelesaian;
    public boolean selesai;

    public TransaksiPenyewaan(String kodeTransaksi, String namaPelanggan, String kodeUnit, String jenisPlayStation, int tarifPerHari, int durasiPenyewaan, int totalBiaya, String tanggalPenyewaan, String tanggalPenyelesaian, boolean selesai) {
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
