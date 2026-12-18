import java.time.LocalDate;
import java.util.Scanner;

public class BantuanMasukan {
    public Scanner pemindai;

    public BantuanMasukan(Scanner pemindai) {
        this.pemindai = pemindai;
    }

    public String bacaTeks(String pesan) {
        // TODO Tampilkan pesan dan baca satu baris teks yang tidak kosong.
        System.out.println("Pembacaan teks belum diimplementasikan.");
        return null;
    }

    public int bacaBilanganBulat(String pesan) {
        // TODO Baca ulang masukan sampai dapat diubah menjadi int.
        System.out.println("Pembacaan bilangan bulat belum diimplementasikan.");
        return 0;
    }

    public int bacaNominal(String pesan) {
        // TODO Gunakan bacaBilanganBulat untuk membaca nominal dalam rupiah.
        System.out.println("Pembacaan nominal belum diimplementasikan.");
        return 0;
    }

    public LocalDate bacaTanggal(String pesan) {
        // TODO Baca tanggal dengan format tahun-bulan-hari.
        System.out.println("Pembacaan tanggal belum diimplementasikan.");
        return null;
    }
}
