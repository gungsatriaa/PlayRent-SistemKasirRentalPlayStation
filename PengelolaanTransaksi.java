import java.util.Scanner;

public class PengelolaanTransaksi {
    public DataAplikasi dataAplikasi;
    public PengelolaanUnit pengelolaanUnit;

    public PengelolaanTransaksi(DataAplikasi dataAplikasi, PengelolaanUnit pengelolaanUnit) {
        this.dataAplikasi = dataAplikasi;
        this.pengelolaanUnit = pengelolaanUnit;
    }

    public void tampilkanMenuTransaksi(Scanner input) {
        int pilihan;

        do {
            System.out.println("\n=== MENU TRANSAKSI ===");
            System.out.println("1. Penyewaan");
            System.out.println("2. Pengembalian");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    layaniPenyewaan(input);
                    break;
                case 2:
                    layaniPengembalian(input);
                    break;
                case 0:
                    System.out.println("Kembali ke menu utama.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);
    }

    public void layaniPenyewaan(Scanner input) {
        System.out.println("\n=== PENYEWAAN ===");
        tampilkanUnitTersedia();

        System.out.print("Kode transaksi: ");
        String kodeTransaksi = input.nextLine();

        System.out.print("Nama pelanggan: ");
        String namaPelanggan = input.nextLine();

        System.out.print("Kode unit yang disewa: ");
        String kodeUnit = input.nextLine();

        System.out.print("Durasi penyewaan (hari): ");
        int durasiPenyewaan = input.nextInt();
        input.nextLine();

        System.out.print("Tanggal penyewaan (dd-MM-yyyy): ");
        String tanggalPenyewaan = input.nextLine();

        if (kodeTransaksi.isEmpty() || namaPelanggan.isEmpty()
                || kodeUnit.isEmpty()) {
            System.out.println("Kode transaksi, nama pelanggan, dan kode unit wajib diisi.");
            return;
        }

        TransaksiPenyewaan transaksi = buatPenyewaan(
            kodeTransaksi,
            namaPelanggan,
            kodeUnit,
            durasiPenyewaan,
            tanggalPenyewaan
        );

        if (transaksi == null) {
            System.out.println("Penyewaan gagal. Periksa kode transaksi, kode unit, dan durasi.");
            return;
        }

        System.out.println("Penyewaan berhasil.");
        System.out.println("Total biaya: Rp" + transaksi.totalBiaya);
    }

    public void layaniPengembalian(Scanner input) {
        System.out.println("\n=== PENGEMBALIAN ===");

        System.out.print("Kode transaksi: ");
        String kodeTransaksi = input.nextLine();

        System.out.print("Tanggal pengembalian (dd-MM-yyyy): ");
        String tanggalPenyelesaian = input.nextLine();

        if (kodeTransaksi.isEmpty()) {
            System.out.println("Kode transaksi tidak boleh kosong.");
            return;
        }

        if (prosesPengembalian(kodeTransaksi, tanggalPenyelesaian)) {
            System.out.println("Pengembalian berhasil dicatat. Unit tersedia kembali.");
        } else {
            System.out.println("Pengembalian gagal. Transaksi tidak ditemukan atau sudah selesai.");
        }
    }

    public void tampilkanUnitTersedia() {
        boolean adaUnit = false;

        System.out.println("Daftar unit tersedia:");
        for (UnitPlayStation unit : dataAplikasi.daftarUnit) {
            if (unit.tersedia) {
                System.out.println("Kode: " + unit.kodeUnit
                    + " | Jenis: " + unit.jenisPlayStation
                    + " | Tarif per hari: Rp" + unit.tarifPerHari);
                adaUnit = true;
            }
        }

        if (!adaUnit) {
            System.out.println("Belum ada unit yang tersedia!");
        }
    }

    public TransaksiPenyewaan buatPenyewaan(String kodeTransaksi, String namaPelanggan, String kodeUnit, int durasiPenyewaan, String tanggalPenyewaan) {
        UnitPlayStation unit = pengelolaanUnit.cariUnit(kodeUnit);

        if (unit == null || !unit.tersedia || durasiPenyewaan <= 0 || cariTransaksi(kodeTransaksi) != null) {
            return null;
        }

        int totalBiaya = hitungTotalBiaya(unit.tarifPerHari, durasiPenyewaan);
        TransaksiPenyewaan transaksi = new TransaksiPenyewaan(
            kodeTransaksi,
            namaPelanggan,
            unit.kodeUnit,
            unit.jenisPlayStation,
            unit.tarifPerHari,
            durasiPenyewaan,
            totalBiaya,
            tanggalPenyewaan,
            null,
            false
        );

        dataAplikasi.daftarTransaksi.add(transaksi);
        unit.tersedia = false;
        return transaksi;
    }

    public int hitungTotalBiaya(int tarifPerHari, int durasiPenyewaan) {
        return tarifPerHari * durasiPenyewaan;
    }

    public TransaksiPenyewaan cariTransaksi(String kodeTransaksi) {
        for (TransaksiPenyewaan transaksi : dataAplikasi.daftarTransaksi) {
            if (transaksi.kodeTransaksi.equals(kodeTransaksi)) {
                return transaksi;
            }
        }
        return null;
    }

    public boolean prosesPengembalian(String kodeTransaksi, String tanggalPenyelesaian) {
        TransaksiPenyewaan transaksi = cariTransaksi(kodeTransaksi);

        if (transaksi == null || transaksi.selesai) {
            return false;
        }

        transaksi.tanggalPenyelesaian = tanggalPenyelesaian;
        transaksi.selesai = true;

        UnitPlayStation unit = pengelolaanUnit.cariUnit(transaksi.kodeUnit);
        if (unit != null) {
            unit.tersedia = true;
        }

        return true;
    }

    public void tampilkanRiwayatTransaksi() {
        System.out.println("Riwayat transaksi belum tersedia!");
    }
}
