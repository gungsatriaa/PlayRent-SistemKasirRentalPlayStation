import java.time.LocalDate;

public class Laporan {
    public DataAplikasi dataAplikasi;

    public Laporan(DataAplikasi dataAplikasi) {
        this.dataAplikasi = dataAplikasi;
    }

    public void tampilkanLaporanHarian(LocalDate tanggal) {
        // TODO Ringkas transaksi selesai berdasarkan tanggal penyelesaian.
        System.out.println("Laporan harian belum diimplementasikan.");
    }

    public void tampilkanLaporanBulanan(int bulan, int tahun) {
        // TODO Ringkas transaksi selesai berdasarkan bulan dan tahun penyelesaian.
        System.out.println("Laporan bulanan belum diimplementasikan.");
    }

    public int hitungTotalPendapatan() {
        // TODO Jumlahkan biaya transaksi yang selesai dan dibayar.
        System.out.println("Total pendapatan belum diimplementasikan.");
        return 0;
    }

    public int hitungJumlahTransaksi() {
        // TODO Hitung semua transaksi yang telah tercatat.
        System.out.println("Jumlah transaksi belum diimplementasikan.");
        return 0;
    }

    public String cariKodeUnitPalingSeringDisewa() {
        // TODO Bandingkan jumlah penyewaan per kode unit.
        System.out.println("Laporan unit paling sering disewa belum diimplementasikan.");
        return null;
    }
}
