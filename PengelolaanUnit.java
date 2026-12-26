import java.util.Scanner;

public class PengelolaanUnit {
    public DataAplikasi dataAplikasi;

    public PengelolaanUnit(DataAplikasi dataAplikasi) {
        this.dataAplikasi = dataAplikasi;
    }

    public void tampilkanMenuDataPlayStation(Scanner input) {
        System.out.println("Menu data PlayStation belum tersedia.");
    }

    public void tampilkanDaftarUnit() {
        if (dataAplikasi.daftarUnit.isEmpty()) {
            System.out.println("Belum ada unit PlayStation");
            return;
        }

        for (UnitPlayStation unit : dataAplikasi.daftarUnit) {
            System.out.println("Kode unit: " + unit.kodeUnit);
            System.out.println("Jenis PlayStation: " + unit.jenisPlayStation);
            System.out.println("Tarif per hari: Rp" + unit.tarifPerHari);
            System.out.println("Tersedia: " + unit.tersedia);
            System.out.println("------------------------------");
        }
    }

    public boolean tambahUnit(UnitPlayStation unit) {
        System.out.println("Penambahan unit belum tersedia.");
        return false;
    }

    public boolean ubahUnit(String kodeUnit, String jenisPlayStation, int tarifPerHari) {
        System.out.println("Pengubahan unit belum tersedia.");
        return false;
    }

    public boolean hapusUnit(String kodeUnit) {
        System.out.println("Penghapusan unit belum tersedia.");
        return false;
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
