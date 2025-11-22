import java.util.ArrayList;

public class Pelanggan {
    
    // Atribut private
    private String nama;
    private String nomorHP;
    private ArrayList<PaketWisata> daftarPesanan;//relasi aggregation

    // Constructor berparameter
    public Pelanggan(String nama, String nomorHP) {
        this.nama = nama;
        this.nomorHP = nomorHP;
        this.daftarPesanan = new ArrayList<>();
    }

    // Getter dan Setter
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNomorHP() {
        return nomorHP;
    }
    public void setNomorHP(String nomorHP) {
        this.nomorHP = nomorHP;
    }

    public ArrayList<PaketWisata> getDaftarPesanan() {
        return daftarPesanan;
    }
    // Method tambahan (minimal 2)
    // Tambah paket wisata ke pesanan pelanggan
    public void tambahPaket(PaketWisata paket) {
        daftarPesanan.add(paket);
        System.out.println("Paket \"" + paket.getNamaPaket() + "\" berhasil ditambahkan!");
    }

    // Menampilkan semua pesanan
    public void tampilkanPesanan() {
        if (daftarPesanan.isEmpty()) {
            System.out.println("Belum ada paket yang dipesan.");
            return;
        }

        System.out.println("Daftar Pesanan " + nama + ":");
        for (int i = 0; i < daftarPesanan.size(); i++) {
            PaketWisata p = daftarPesanan.get(i);
            System.out.println((i + 1) + ". " + p.getNamaPaket() 
                               + " - Rp " + p.getHarga()
                               + " (" + p.getDurasiHari() + " hari)");
        }
    }

    // Menghitung total harga pesanan
    public double hitungTotalHarga() {
        double total = 0;
        for (PaketWisata p : daftarPesanan) {
            total += p.getHarga();
        }
        return total;
    }
}
