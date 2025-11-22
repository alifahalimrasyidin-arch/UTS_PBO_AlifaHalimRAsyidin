public class PaketWisata {
    // Private atribut miniamal 3
    private String namaPaket;
    private double harga;
    private int durasiHari;

    // Constructor berparameter
    public PaketWisata(String namaPaket, double harga, int durasiHari) {
        this.namaPaket = namaPaket;
        this.harga = harga;
        this.durasiHari = durasiHari;
    }

    // Getter sama Setter
    public String getNamaPaket() {
        return namaPaket;
    }
    public void setNamaPaket(String namaPaket) {
        this.namaPaket = namaPaket;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public int getDurasiHari() {
        return durasiHari;
    }
    public void setDurasiHari(int durasiHari) {
        this.durasiHari = durasiHari;
    }

    // Method tambahan minimal 2

    // Menampilkan informasi paket wisata
    public void tampilkanInfo() {
        System.out.println("Nama Paket   : " + namaPaket);
        System.out.println("Harga        : Rp " + harga);
        System.out.println("Durasi       : " + durasiHari + " hari");
    }

    // Contoh method tambahan untuk hitung diskon
    public double hitungDiskon(double persen) {
        return harga - (harga * persen / 100);
    }
}
