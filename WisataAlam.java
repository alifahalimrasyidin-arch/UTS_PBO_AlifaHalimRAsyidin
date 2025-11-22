public class WisataAlam extends PaketWisata {

    // private atribut 
    private String lokasi;
    private boolean adaPemandu;
    private String tingkatKesulitan;
    // Constructor berparameter
    // Memanggil constructor superclass
    public WisataAlam(String namaPaket, double harga, int durasiHari,
                      String lokasi, boolean adaPemandu, String tingkatKesulitan) {
        super(namaPaket, harga, durasiHari);
        this.lokasi = lokasi;
        this.adaPemandu = adaPemandu;
        this.tingkatKesulitan = tingkatKesulitan;
    }

    // Getter dan Setter
    public String getLokasi() {
        return lokasi;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public boolean isAdaPemandu() {
        return adaPemandu;
    }

      public void setAdaPemandu(boolean adaPemandu) {
        this.adaPemandu = adaPemandu;
    }

    public String getTingkatKesulitan() {
        return tingkatKesulitan;
    }

    public void setTingkatKesulitan(String tingkatKesulitan) {
        this.tingkatKesulitan = tingkatKesulitan;
    }

    // Method tambahan

    // Menampilkan info khusus wisata alam
    public void tampilkanInfoAlam() {
        System.out.println("Lokasi        : " + lokasi);
        System.out.println("Ada Pemandu   : " + (adaPemandu ? "Ya" : "Tidak"));
        System.out.println("Kesulitan     : " + tingkatKesulitan);
    }

    // perkiraan cuaaca
    public void cekCuaca() {
        System.out.println("Perkiraan cuaca di " + lokasi + " sedang cerah.");
    }
}
