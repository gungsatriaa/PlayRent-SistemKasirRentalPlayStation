import java.util.Scanner;

public class PengelolaanUnit {
    public DataAplikasi dataAplikasi;

    public PengelolaanUnit(DataAplikasi dataAplikasi) {
        this.dataAplikasi = dataAplikasi;
    }

    public void tampilkanMenuDataPlayStation(Scanner input) {
        int pilihan;

        do {
            System.out.println("\n=== MANAJEMEN UNIT PLAYSTATION ===");
            System.out.println("1. Tampilkan Data Unit");
            System.out.println("2. Tambah Unit PlayStation");
            System.out.println("3. Ubah Data Unit");
            System.out.println("4. Hapus Unit");
            System.out.println("5. Cari Unit");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 0 :
                    System.out.println("Kembali ke menu utama");
                    break;
                
                case 1 :
                    tampilkanDaftarUnit();
                    break;

                case 2 :
                    System.out.print("\nKode unit: ");
                    String kodeUnit = input.nextLine();

                    System.out.print("Jenis PlayStation: ");
                    String jenisPlayStation = input.nextLine();

                    System.out.print("Tarif per hari: ");
                    int tarifPerHari = input.nextInt();
                    input.nextLine();

                    if (kodeUnit.isEmpty() || jenisPlayStation.isEmpty()) {
                        System.out.println("Kode dan jenis PlayStation tidak boleh kosong.");
                        break;
                    } else if (tarifPerHari <= 0) {
                        System.out.println("Tarif per hari harus lebih dari 0.");
                        break;
                    }

                    UnitPlayStation unitBaru = new UnitPlayStation(kodeUnit, jenisPlayStation, tarifPerHari, true);

                    if (tambahUnit(unitBaru)) {
                        System.out.println("Unit berhasil ditambahkan");
                    } else {
                        System.out.println("Kode unit sudah digunakan!");
                    }
                    break;

                case 3 :
                    System.out.print("\nKode unit yang ingin diubah: ");
                    String kodeUbah = input.nextLine();

                    System.out.print("Jenis PlayStation baru: ");
                    String jenisBaru = input.nextLine();

                    System.out.print("Tarif per hari baru: ");
                    int tarifBaru = input.nextInt();
                    input.nextLine();

                    if (kodeUbah.isEmpty() || jenisBaru.isEmpty()) {
                        System.out.println("Kode dan jenis PlayStation tidak boleh kosong.");
                    } else if (tarifBaru <= 0) {
                        System.out.println("Tarif per hari harus lebih dari 0.");
                    } else if (ubahUnit(kodeUbah, jenisBaru, tarifBaru)) {
                        System.out.println("Data unit berhasil diubah");
                    } else {
                        System.out.println("Kode unit tidak ditemukan!");
                    }
                    break;

                case 4 :
                    System.out.print("\nKode unit yang ingin dihapus: ");
                    String kodeHapus = input.nextLine();

                    if (hapusUnit(kodeHapus)) {
                        System.out.println("Unit berhasil dihapus");
                    } else {
                        System.out.println("Kode unit tidak ditemukan!");
                    }
                    break;

                case 5 :
                    System.out.print("Kode unit yang dicari: ");
                    String kodeCari = input.nextLine();

                    UnitPlayStation hasilCari = cariUnit(kodeCari);

                    if (hasilCari == null) {
                        System.out.println("Kode unit tidak ditemukan!");
                    } else {
                        System.out.println("Kode unit: " + hasilCari.kodeUnit);
                        System.out.println("Jenis PlayStation: " + hasilCari.jenisPlayStation);
                        System.out.println("Tarif per hari: Rp" + hasilCari.tarifPerHari);
                        System.out.println("Tersedia: " + hasilCari.tersedia);
                    }
                    break;
                
                default :
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);
    }

    public void tampilkanDaftarUnit() {
        if (dataAplikasi.daftarUnit.isEmpty()) {
            System.out.println("Belum ada unit PlayStation!");
            return;
        }

        for (UnitPlayStation unit : dataAplikasi.daftarUnit) {
            System.out.println("\nKode unit: " + unit.kodeUnit);
            System.out.println("Jenis PlayStation: " + unit.jenisPlayStation);
            System.out.println("Tarif per hari: Rp" + unit.tarifPerHari);
            System.out.println("Tersedia: " + unit.tersedia);
            System.out.println("------------------------------");
        }
    }

    public boolean tambahUnit(UnitPlayStation unit) {
        if (cariUnit(unit.kodeUnit) != null) {
            return false;
        }
        dataAplikasi.daftarUnit.add(unit);
        return true;
    }

    public boolean ubahUnit(String kodeUnit, String jenisPlayStation, int tarifPerHari) {
        UnitPlayStation unit = cariUnit(kodeUnit);

        if (unit == null) {
            return false;
        }

        unit.jenisPlayStation = jenisPlayStation;
        unit.tarifPerHari = tarifPerHari;
        return true;
    }

    public boolean hapusUnit(String kodeUnit) {
        UnitPlayStation unit = cariUnit(kodeUnit);

        if (unit == null) {
            return false;
        }

        dataAplikasi.daftarUnit.remove(unit);
        return true;
    }

    public UnitPlayStation cariUnit(String kodeUnit) {
        for (UnitPlayStation unit : dataAplikasi.daftarUnit) {
            if (unit.kodeUnit.equals(kodeUnit)) {
                return unit;
            }
        }
        return null;
    }
}
