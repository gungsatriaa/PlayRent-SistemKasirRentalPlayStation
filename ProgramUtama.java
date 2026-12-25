import java.util.Scanner;

public class ProgramUtama {
    public Scanner input;
    public Autentikasi autentikasi;
    public PengelolaanUnit pengelolaanUnit;
    public PengelolaanTransaksi pengelolaanTransaksi;
    public Laporan laporan;
    public Pengguna penggunaAktif;

    public ProgramUtama(DataAplikasi dataAplikasi, Scanner input) {
        this.input = input;
        autentikasi = new Autentikasi(dataAplikasi);
        pengelolaanUnit = new PengelolaanUnit(dataAplikasi);
        pengelolaanTransaksi = new PengelolaanTransaksi(dataAplikasi, pengelolaanUnit);
        laporan = new Laporan(dataAplikasi);
    }

    public static void main(String[] argumen) {
        Scanner input = new Scanner(System.in);
        DataAplikasi dataAplikasi = new DataAplikasi();
        ProgramUtama program = new ProgramUtama(dataAplikasi, input);
        program.jalankan();
    }

    public void jalankan() {
        System.out.println("PlayRent masih dalam pengembangan.");
    }

    public void tampilkanMenuUtama() {
        System.out.println("Menu utama belum tersedia.");
    }

    public void keluarDariAkun() {
        System.out.println("Keluar dari akun belum tersedia.");
    }
}
