import java.util.Scanner;

public class ProgramUtama {
    public BantuanMasukan bantuanMasukan;
    public Autentikasi autentikasi;
    public PengelolaanUnit pengelolaanUnit;
    public PengelolaanTransaksi pengelolaanTransaksi;
    public Laporan laporan;
    public Pengguna penggunaAktif;

    public ProgramUtama(DataAplikasi dataAplikasi, BantuanMasukan bantuanMasukan) {
        this.bantuanMasukan = bantuanMasukan;
        autentikasi = new Autentikasi(dataAplikasi);
        pengelolaanUnit = new PengelolaanUnit(dataAplikasi);
        pengelolaanTransaksi = new PengelolaanTransaksi(dataAplikasi, pengelolaanUnit);
        laporan = new Laporan(dataAplikasi);
    }

    public static void main(String[] argumen) {
        try (Scanner pemindai = new Scanner(System.in)) {
            DataAplikasi dataAplikasi = new DataAplikasi();
            // TODO Tambahkan akun pegawai untuk latihan pada daftar pengguna bersama.
            BantuanMasukan bantuanMasukan = new BantuanMasukan(pemindai);
            ProgramUtama program = new ProgramUtama(dataAplikasi, bantuanMasukan);
            program.jalankan();
        }
    }

    public void jalankan() {
        // TODO Jalankan autentikasi, lalu buka menu untuk pegawai yang sudah masuk.
        System.out.println("PlayRent masih berupa kerangka. Fitur belum diimplementasikan.");
    }

    public void tampilkanMenuUtama() {
        // TODO Tampilkan menu dan arahkan pilihan ke modul terkait.
        // 1. Data PlayStation
        // 2. Transaksi Penyewaan
        // 3. Pengembalian PlayStation
        // 4. Riwayat Transaksi
        // 5. Laporan Pendapatan
        // 6. Keluar dari Akun
        System.out.println("Menu utama belum diimplementasikan.");
    }

    public void tampilkanMenuDataPlayStation() {
        // TODO Tampilkan submenu dan arahkan pilihan ke pengelolaan unit.
        // 1. Tampilkan Daftar Unit
        // 2. Tambah Unit
        // 3. Ubah Data Unit
        // 4. Hapus Unit
        // 5. Cari Unit
        // 0. Kembali
        System.out.println("Menu data PlayStation belum diimplementasikan.");
    }

    public void tampilkanMenuLaporanPendapatan() {
        // TODO Tampilkan submenu dan arahkan pilihan ke laporan.
        // 1. Laporan Harian
        // 2. Laporan Bulanan
        // 3. Total Pendapatan
        // 4. Unit Paling Sering Disewa
        // 0. Kembali
        System.out.println("Menu laporan pendapatan belum diimplementasikan.");
    }

    public void keluarDariAkun() {
        // TODO Hapus pengguna aktif agar menu meminta autentikasi kembali.
        System.out.println("Keluar dari akun belum diimplementasikan.");
    }
}
