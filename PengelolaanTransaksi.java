import java.time.LocalDate;

public class PengelolaanTransaksi {
    public DataAplikasi dataAplikasi;
    public PengelolaanUnit pengelolaanUnit;

    public PengelolaanTransaksi(DataAplikasi dataAplikasi, PengelolaanUnit pengelolaanUnit) {
        this.dataAplikasi = dataAplikasi;
        this.pengelolaanUnit = pengelolaanUnit;
    }

    public void tampilkanUnitTersedia() {
        // TODO Tampilkan unit yang dapat dipilih untuk penyewaan.
        System.out.println("Daftar unit tersedia belum diimplementasikan.");
    }

    public TransaksiPenyewaan buatPenyewaan(String kodeTransaksi, String namaPelanggan,
            String kodeUnit, int durasiPenyewaan, LocalDate tanggalPenyewaan) {
        // TODO Validasi data sewa dan durasi dalam hari sebelum menyimpan transaksi dan mengubah status unit.
        System.out.println("Penyewaan belum diimplementasikan.");
        return null;
    }

    public int hitungTotalBiaya(int tarifPerHari, int durasiPenyewaan) {
        // TODO Hitung biaya berdasarkan tarif per hari dan durasi dalam hari.
        System.out.println("Penghitungan biaya belum diimplementasikan.");
        return 0;
    }

    public TransaksiPenyewaan cariTransaksi(String kodeTransaksi) {
        // TODO Cari transaksi berdasarkan kode pada daftar transaksi bersama.
        System.out.println("Pencarian transaksi belum diimplementasikan.");
        return null;
    }

    public boolean prosesPengembalian(String kodeTransaksi, LocalDate tanggalPenyelesaian,
            boolean sudahDibayar) {
        // TODO Periksa transaksi dan pembayaran sebelum mencatat penyelesaian dan melepas unit.
        System.out.println("Pengembalian belum diimplementasikan.");
        return false;
    }

    public void tampilkanRiwayatTransaksi() {
        // TODO Tampilkan transaksi dan statusnya.
        System.out.println("Riwayat transaksi belum diimplementasikan.");
    }
}
