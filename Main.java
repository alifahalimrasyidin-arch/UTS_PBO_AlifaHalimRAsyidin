import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // menyimpan data paket dan pelanggan
        ArrayList<PaketWisata> listPaket = new ArrayList<>();
        ArrayList<Pelanggan> listPelanggan = new ArrayList<>();

        while (true) {
            System.out.println("\n=== MENU APLIKASI PAKET WISATA ===");
            System.out.println("1. Tambah Paket Wisata");
            System.out.println("2. Tambah Pelanggan");
            System.out.println("3. Tampilkan Data");
            System.out.println("4. Cari Data");
            System.out.println("5. Ubah Data");
            System.out.println("6. Cek Status Pesanan Pelanggan");
            System.out.println("7. Keluar");
            System.out.print("Pilih menu: ");
            int pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                // TAMBAH PAKET
                case 1:
                    System.out.println("\nJenis paket:");
                    System.out.println("1. Wisata Alam");
                    System.out.println("2. Wisata Budaya");
                    System.out.print("Pilih: ");
                    int jp = input.nextInt();
                    input.nextLine();

                    System.out.print("Nama Paket: ");
                    String nama = input.nextLine();

                    System.out.print("Harga: ");
                    double harga = input.nextDouble();

                    System.out.print("Durasi (hari): ");
                    int durasi = input.nextInt();
                    input.nextLine();

                    if (jp == 1) {
                        System.out.print("Lokasi: ");
                        String lokasi = input.nextLine();

                        System.out.print("Ada pemandu? (ya/tidak): ");
                        String jawab = input.nextLine();
                       boolean pemandu = jawab.equalsIgnoreCase("ya");

                        System.out.print("Tingkat kesulitan: ");
                        String sulit = input.nextLine();

                        listPaket.add(new WisataAlam(nama, harga, durasi, lokasi, pemandu, sulit));
                        System.out.println("Paket Wisata Alam berhasil ditambahkan!");

                    } else if (jp == 2) {
                        System.out.print("Daerah budaya: ");
                        String daerah = input.nextLine();

                        System.out.print("Jenis budaya: ");
                        String jenis = input.nextLine();

                        System.out.print("Jumlah acara: ");
                        int acara = input.nextInt();

                        listPaket.add(new WisataBudaya(nama, harga, durasi, daerah, jenis, acara));
                        System.out.println("Paket Wisata Budaya berhasil ditambahkan!");
                    }
                    break;

                // TAMBAH PELANGGAN
                case 2:
                    System.out.print("\nNama pelanggan: ");
                    String np = input.nextLine();

                    System.out.print("Nomor HP: ");
                    String hp = input.nextLine();

                    Pelanggan pel = new Pelanggan(np, hp);

                    // memilih paket
                     System.out.println("\nIngin pesan paket sekarang? (y/n): ");
                    String pesan = input.nextLine();

                    if (pesan.equalsIgnoreCase("y")) {
                         if (listPaket.isEmpty()) {
                            System.out.println("Tidak ada paket tersedia!");
                        } else {
                            System.out.println("\nPilih paket:");
                             for (int i = 0; i < listPaket.size(); i++) {
                                System.out.println((i + 1) + ". " + listPaket.get(i).getNamaPaket());
                            }

                             System.out.print("Input nomor paket: ");
                             int idx = input.nextInt();
                            input.nextLine();

                            if (idx > 0 && idx <= listPaket.size()) {
                                pel.tambahPaket(listPaket.get(idx - 1));
                            }
                        }
                    }

                    listPelanggan.add(pel);
                    System.out.println("Pelanggan berhasil ditambahkan.");

                    break;

                // TAMPILKAN DATA
                case 3:
                    System.out.println("\n=== DATA PAKET ===");
                    for (PaketWisata p : listPaket) {
                        p.tampilkanInfo();
                        System.out.println("-----------------");
                    }

                    System.out.println("\n=== DATA PELANGGAN ===");
                    for (Pelanggan pl : listPelanggan) {
                        System.out.println("Nama  : " + pl.getNama());
                         System.out.println("Nomor : " + pl.getNomorHP());
                        System.out.println("-----------------");
                    }
                    break;

                // CARI DATA
                case 4:
                    System.out.print("\nCari nama paket: ");
                    String cari = input.nextLine();

                    boolean ketemu = false;
                    for (PaketWisata p : listPaket) {
                        if (p.getNamaPaket().equalsIgnoreCase(cari)) {
                            ketemu = true;
                            p.tampilkanInfo();
                        }
                    }

                    if (!ketemu)
                        System.out.println("Paket tidak ditemukan.");
                    break;

                // UBAH DATA (contoh ubah harga)
                case 5:
                    System.out.print("\nMasukkan nama paket yang ingin diubah harganya: ");
                    String ubah = input.nextLine();

                    boolean ada = false;
                    for (PaketWisata p : listPaket) {
                        if (p.getNamaPaket().equalsIgnoreCase(ubah)) {
                            ada = true;
                            System.out.print("Harga baru: ");
                            double hBaru = input.nextDouble();
                            input.nextLine();

                            p.setHarga(hBaru);
                            System.out.println("Harga berhasil diubah.");
                        }
                    }

                    if (!ada)
                        System.out.println("Paket tidak ditemukan.");
                    break;

                // CEK STATUS
                case 6:
                    System.out.print("\nMasukkan nama pelanggan: ");
                    String namaPel = input.nextLine();

                     boolean found = false;
                    for (Pelanggan pl : listPelanggan) {
                        if (pl.getNama().equalsIgnoreCase(namaPel)) {
                            found = true;
                            pl.tampilkanPesanan();
                            System.out.println("Total harga: Rp " + pl.hitungTotalHarga());
                        }
                    }

                    if (!found)
                        System.out.println("Pelanggan tidak ditemukan.");
                    break;
                // KELUAR
                case 7:
                    System.out.println("Keluar...");
                    return;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
}
