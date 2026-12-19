import java.time.LocalDate;
import java.util.Scanner;

public class Laporan {
    public DataAplikasi dataAplikasi;

    public Laporan(DataAplikasi dataAplikasi) {
        this.dataAplikasi = dataAplikasi;
    }

    public void tampilkanMenuLaporanPendapatan(Scanner pemindai) {
        System.out.println("Menu laporan pendapatan belum tersedia.");
    }

    public void tampilkanLaporanHarian(LocalDate tanggal) {
        System.out.println("Laporan harian belum tersedia.");
    }

    public void tampilkanLaporanBulanan(int bulan, int tahun) {
        System.out.println("Laporan bulanan belum tersedia.");
    }

    public int hitungTotalPendapatan() {
        System.out.println("Total pendapatan belum tersedia.");
        return 0;
    }

    public int hitungJumlahTransaksi() {
        System.out.println("Jumlah transaksi belum tersedia.");
        return 0;
    }

    public String cariKodeUnitPalingSeringDisewa() {
        System.out.println("Laporan unit paling sering disewa belum tersedia.");
        return null;
    }
}
