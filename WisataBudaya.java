public class WisataBudaya extends PaketWisata {

    // Atribut tambahan private
    private String daerah;
    private String jenisBudaya;
    private int jumlahAcara;

    // Constructor berparameter
    // Memanggil constructor superclass
    public WisataBudaya(String namaPaket, double harga, int durasiHari,
                        String daerah, String jenisBudaya, int jumlahAcara) {
        super(namaPaket, harga, durasiHari);  
        this.daerah = daerah;
        this.jenisBudaya = jenisBudaya;
        this.jumlahAcara = jumlahAcara;
    }
    // Getter dan Setter
    public String getDaerah() {
        return daerah;
    }
    public void setDaerah(String daerah) {
        this.daerah = daerah;
    }

    public String getJenisBudaya() {
        return jenisBudaya;
    }
    public void setJenisBudaya(String jenisBudaya) {
        this.jenisBudaya = jenisBudaya;
    }

    public int getJumlahAcara() {
        return jumlahAcara;
    }

    public void setJumlahAcara(int jumlahAcara) {
        this.jumlahAcara = jumlahAcara;
    }

    // Method tambahan 
    // Informasi khusus paket wisata budaya
    public void tampilkanInfoBudaya() {
        System.out.println("Daerah Budaya : " + daerah);
        System.out.println("Jenis Budaya  : " + jenisBudaya);
         System.out.println("Jumlah Acara  : " + jumlahAcara);
    }
    // mengecek festival
    public void cekFestival() {
        System.out.println("Cek agenda festival di " + daerah + "...");
    }
}
