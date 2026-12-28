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
        boolean aplikasiBerjalan = true;

        while (aplikasiBerjalan) {
            penggunaAktif = null;

            while (penggunaAktif == null) {
                System.out.println("\n=== LOGIN PLAYRENT ===");

                System.out.print("Username: ");
                String namaPengguna = input.nextLine();

                System.out.print("Password: ");
                String password = input.nextLine();

                penggunaAktif = autentikasi.masuk(namaPengguna, password);

                if (penggunaAktif == null) {
                    System.out.println("Username atau password salah!");
                } else {
                    System.out.println("Selamat datang, " + penggunaAktif.namaLengkap + "\n");
                }
            }

            aplikasiBerjalan = tampilkanMenuUtama();
        }
    }

    public boolean tampilkanMenuUtama() {
        while (true) {
            System.out.println("=== MENU UTAMA PLAYRENT ===");
            System.out.println("1. Kelola Unit PlayStation");
            System.out.println("2. Transaksi Penyewaan");
            System.out.println("3. Laporan");
            System.out.println("4. Logout");
            System.out.println("0. Keluar dari aplikasi");
            System.out.print("Pilih menu: ");

            int pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 0:
                    keluarDariAkun();
                    System.out.println("Aplikasi ditutup.");
                    return false;
                case 1:
                    pengelolaanUnit.tampilkanMenuDataPlayStation(input);
                    break;
                case 2:
                    pengelolaanTransaksi.tampilkanMenuTransaksi(input);
                    break;
                case 3:
                    laporan.tampilkanMenuLaporan(input);
                    break;
                case 4:
                    keluarDariAkun();
                    return true;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    public void keluarDariAkun() {
        penggunaAktif = null;
        System.out.println("Anda telah logout.");
    }
}
