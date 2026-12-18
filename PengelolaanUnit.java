public class PengelolaanUnit {
    public DataAplikasi dataAplikasi;

    public PengelolaanUnit(DataAplikasi dataAplikasi) {
        this.dataAplikasi = dataAplikasi;
    }

    public void tampilkanDaftarUnit() {
        // TODO Tampilkan kode, jenis, tarif per hari, dan ketersediaan setiap unit.
        System.out.println("Daftar unit belum diimplementasikan.");
    }

    public boolean tambahUnit(UnitPlayStation unit) {
        // TODO Periksa data dan keunikan kode sebelum menyimpan unit.
        System.out.println("Penambahan unit belum diimplementasikan.");
        return false;
    }

    public boolean ubahUnit(String kodeUnit, String jenisPlayStation, int tarifPerHari) {
        // TODO Temukan unit, periksa masukan, lalu ubah jenis dan tarif per harinya.
        System.out.println("Pengubahan unit belum diimplementasikan.");
        return false;
    }

    public boolean hapusUnit(String kodeUnit) {
        // TODO Periksa ketersediaan unit sebelum menghapusnya.
        System.out.println("Penghapusan unit belum diimplementasikan.");
        return false;
    }

    public UnitPlayStation cariUnit(String kodeUnit) {
        // TODO Cari unit berdasarkan kode pada daftar unit bersama.
        System.out.println("Pencarian unit belum diimplementasikan.");
        return null;
    }
}
