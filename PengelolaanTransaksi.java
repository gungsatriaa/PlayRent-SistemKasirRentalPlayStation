import java.time.LocalDate;
import java.util.Scanner;

public class PengelolaanTransaksi {
    public DataAplikasi dataAplikasi;
    public PengelolaanUnit pengelolaanUnit;

    public PengelolaanTransaksi(DataAplikasi dataAplikasi, PengelolaanUnit pengelolaanUnit) {
        this.dataAplikasi = dataAplikasi;
        this.pengelolaanUnit = pengelolaanUnit;
    }

    public void layaniPenyewaan(Scanner pemindai) {
        System.out.println("Layar penyewaan belum tersedia.");
    }

    public void layaniPengembalian(Scanner pemindai) {
        System.out.println("Layar pengembalian belum tersedia.");
    }

    public void tampilkanUnitTersedia() {
        System.out.println("Daftar unit tersedia belum tersedia.");
    }

    public TransaksiPenyewaan buatPenyewaan(String kodeTransaksi, String namaPelanggan,
            String kodeUnit, int durasiPenyewaan, LocalDate tanggalPenyewaan) {
        System.out.println("Penyewaan belum tersedia.");
        return null;
    }

    public int hitungTotalBiaya(int tarifPerHari, int durasiPenyewaan) {
        System.out.println("Penghitungan biaya belum tersedia.");
        return 0;
    }

    public TransaksiPenyewaan cariTransaksi(String kodeTransaksi) {
        System.out.println("Pencarian transaksi belum tersedia.");
        return null;
    }

    public boolean prosesPengembalian(String kodeTransaksi, LocalDate tanggalPenyelesaian,
            boolean sudahDibayar) {
        System.out.println("Pengembalian belum tersedia.");
        return false;
    }

    public void tampilkanRiwayatTransaksi() {
        System.out.println("Riwayat transaksi belum tersedia.");
    }
}
