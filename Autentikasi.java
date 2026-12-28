public class Autentikasi {
    public DataAplikasi dataAplikasi;

    public Autentikasi(DataAplikasi dataAplikasi) {
        this.dataAplikasi = dataAplikasi;
    }

    public Pengguna masuk(String namaPengguna, String kataSandi) {
        for (Pengguna pengguna : dataAplikasi.daftarPengguna) {
            if (pengguna.namaPengguna.equals(namaPengguna) && pengguna.kataSandi.equals(kataSandi)) {
                return pengguna;
            }
        }
        return null;
    }
}
