import java.util.ArrayList;
import java.util.Scanner;

public class Laporan {
    public DataAplikasi dataAplikasi;

    public Laporan(DataAplikasi dataAplikasi) {
        this.dataAplikasi = dataAplikasi;
    }

    public void tampilkanMenuLaporan(Scanner input) {
        int pilihan;

        do {
            System.out.println("\n=== MENU LAPORAN ===");
            System.out.println("1. Laporan bulanan");
            System.out.println("2. Unit paling sering disewa");
            System.out.println("3. Unit paling jarang disewa");
            System.out.println("4. Semua riwayat transaksi");
            System.out.println("0. Kembali ke menu utama");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan bulan (1-12): ");
                    int bulan = input.nextInt();
                    System.out.print("Masukkan tahun: ");
                    int tahun = input.nextInt();
                    input.nextLine();

                    if (bulan >= 1 && bulan <= 12 && tahun > 0) {
                        tampilkanLaporanBulanan(bulan, tahun);
                    } else if (tahun <= 0) {
                        System.out.println("Tahun harus lebih dari 0.");
                    } else {
                        System.out.println("Bulan harus antara 1 sampai 12.");
                    }
                    break;
                case 2:
                    tampilkanPeringkatUnit(true);
                    break;
                case 3:
                    tampilkanPeringkatUnit(false);
                    break;
                case 4:
                    tampilkanSemuaRiwayatTransaksi();
                    break;
                case 0:
                    System.out.println("Kembali ke menu utama.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);
    }

    public void tampilkanLaporanBulanan(int bulan, int tahun) {
        String bulanDicari = String.format("%02d", bulan);
        int jumlahTransaksi = 0;
        int totalPendapatan = 0;

        System.out.println("\n=== LAPORAN BULANAN ===");

        for (TransaksiPenyewaan transaksi : dataAplikasi.daftarTransaksi) {
            String[] bagianTanggal = transaksi.tanggalPenyewaan.split("-");

            if (bagianTanggal.length == 3 && bagianTanggal[1].equals(bulanDicari) && bagianTanggal[2].equals(String.valueOf(tahun))) {
                System.out.println(
                    transaksi.kodeTransaksi + " | " + transaksi.namaPelanggan + " | Unit " + transaksi.kodeUnit + " | Rp" + transaksi.totalBiaya + " | " + transaksi.tanggalPenyewaan
                );

                jumlahTransaksi++;
                totalPendapatan += transaksi.totalBiaya;
            }
        }

        if (jumlahTransaksi == 0) {
            System.out.println("Tidak ada transaksi pada bulan tersebut.");
        }

        System.out.println("Jumlah transaksi: " + jumlahTransaksi);
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public void tampilkanLaporanHarian(String tanggal) {
        int totalPendapatan = 0;
        int jumlahTransaksi = 0;

        for (TransaksiPenyewaan transaksi : dataAplikasi.daftarTransaksi) {
            if (transaksi.tanggalPenyewaan.equals(tanggal)) {
                System.out.println(
                    transaksi.kodeTransaksi + " | " + transaksi.namaPelanggan + " | Rp" + transaksi.totalBiaya
                );
                totalPendapatan += transaksi.totalBiaya;
                jumlahTransaksi++;
            }
        }

        System.out.println("Jumlah transaksi: " + jumlahTransaksi);
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public int hitungTotalPendapatan() {
        int totalPendapatan = 0;
        for (TransaksiPenyewaan transaksi : dataAplikasi.daftarTransaksi) {
            totalPendapatan += transaksi.totalBiaya;
        }
        return totalPendapatan;
    }

    public int hitungJumlahTransaksi() {
        return dataAplikasi.daftarTransaksi.size();
    }

    public String cariKodeUnitPalingSeringDisewa() {
        String kodeUnitTerbanyak = null;
        int jumlahTerbanyak = 0;

        for (UnitPlayStation unit : dataAplikasi.daftarUnit) {
            int jumlahSewa = hitungFrekuensiUnit(unit.kodeUnit);
            if (kodeUnitTerbanyak == null || jumlahSewa > jumlahTerbanyak) {
                kodeUnitTerbanyak = unit.kodeUnit;
                jumlahTerbanyak = jumlahSewa;
            }
        }

        return kodeUnitTerbanyak;
    }

    public void tampilkanPeringkatUnit(boolean palingSering) {
        ArrayList<UnitPlayStation> daftarUrut =
            new ArrayList<>(dataAplikasi.daftarUnit);

        for (int i = 0; i < daftarUrut.size() - 1; i++) {
            for (int j = 0; j < daftarUrut.size() - 1 - i; j++) {
                int jumlahPertama = hitungFrekuensiUnit(daftarUrut.get(j).kodeUnit);
                int jumlahKedua = hitungFrekuensiUnit(daftarUrut.get(j + 1).kodeUnit);
                boolean perluDitukar;

                if (palingSering) {
                    perluDitukar = jumlahPertama < jumlahKedua;
                } else {
                    perluDitukar = jumlahPertama > jumlahKedua;
                }

                if (perluDitukar) {
                    UnitPlayStation sementara = daftarUrut.get(j);
                    daftarUrut.set(j, daftarUrut.get(j + 1));
                    daftarUrut.set(j + 1, sementara);
                }
            }
        }

        if (palingSering) {
            System.out.println("\n=== UNIT PALING SERING DISEWA ===");
        } else {
            System.out.println("\n=== UNIT PALING JARANG DISEWA ===");
        }

        if (daftarUrut.isEmpty()) {
            System.out.println("Belum ada data unit.");
            return;
        }

        for (UnitPlayStation unit : daftarUrut) {
            System.out.println(
                unit.kodeUnit + " | " + unit.jenisPlayStation + " | "
                + hitungFrekuensiUnit(unit.kodeUnit) + " kali disewa"
            );
        }
    }

    public int hitungFrekuensiUnit(String kodeUnit) {
        int jumlahSewa = 0;

        for (TransaksiPenyewaan transaksi : dataAplikasi.daftarTransaksi) {
            if (transaksi.kodeUnit.equals(kodeUnit)) {
                jumlahSewa++;
            }
        }

        return jumlahSewa;
    }

    public void tampilkanSemuaRiwayatTransaksi() {
        System.out.println("\n=== SEMUA RIWAYAT TRANSAKSI ===");

        if (dataAplikasi.daftarTransaksi.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        for (TransaksiPenyewaan transaksi : dataAplikasi.daftarTransaksi) {
            String status;
            if (transaksi.selesai) {
                status = "Selesai";
            } else {
                status = "Sedang disewa";
            }

            System.out.println(
                transaksi.kodeTransaksi + " | " + transaksi.namaPelanggan + " | Unit " + transaksi.kodeUnit + " | Rp" + transaksi.totalBiaya + " | Sewa: " + transaksi.tanggalPenyewaan + " | Status: " + status
            );
        }
    }
}
