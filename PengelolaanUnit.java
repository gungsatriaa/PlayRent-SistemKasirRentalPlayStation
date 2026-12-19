import java.util.Scanner;

public class PengelolaanUnit {
    public DataAplikasi dataAplikasi;

    public PengelolaanUnit(DataAplikasi dataAplikasi) {
        this.dataAplikasi = dataAplikasi;
    }

    public void tampilkanMenuDataPlayStation(Scanner pemindai) {
        System.out.println("Menu data PlayStation belum tersedia.");
    }

    public void tampilkanDaftarUnit() {
        System.out.println("Daftar unit belum tersedia.");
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
        System.out.println("Pencarian unit belum tersedia.");
        return null;
    }
}
