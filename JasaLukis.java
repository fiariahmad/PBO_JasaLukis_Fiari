public class JasaLukis {

    // Atribut utama untuk jasa lukis
    private String namaJasa;
    private String alamat;
    private String[] daftarBarang;

    // Constructor
    public JasaLukis(String namaJasa, String alamat, String[] daftarBarang) {
        this.namaJasa = namaJasa;
        this.alamat = alamat;
        this.daftarBarang = daftarBarang;
    }

    // Method untuk menampilkan info jasa
    public void tampilkanInfoJasa() {
        System.out.println("===== INFORMASI JASA LUKIS =====");
        System.out.println("Nama Jasa   : " + namaJasa);
        System.out.println("Alamat      : " + alamat);
        System.out.println("Barang yang dapat dilukis:");
        for (String barang : daftarBarang) {
            System.out.println(" - " + barang);
        }
        System.out.println();
    }

    // ===================== INNER CLASS =====================
    public class Pemesanan {

        private String namaPelanggan;
        private String jenisBarang;
        private String desainLukisan;
        private int harga;

        // Constructor
        public Pemesanan(String namaPelanggan, String jenisBarang, String desainLukisan, int harga) {
            this.namaPelanggan = namaPelanggan;
            this.jenisBarang = jenisBarang;
            this.desainLukisan = desainLukisan;
            this.harga = harga;
        }

        // Method menampilkan detail pemesanan
        public void tampilkanDetailPemesanan() {
            System.out.println("===== DETAIL PEMESANAN =====");
            System.out.println("Jasa         : " + namaJasa); // Akses ke outer class
            System.out.println("Pelanggan    : " + namaPelanggan);
            System.out.println("Barang       : " + jenisBarang);
            System.out.println("Desain       : " + desainLukisan);
            System.out.println("Harga        : Rp " + harga);
            System.out.println();
        }

        public int getHarga() {
            return harga;
        }
    }

    // Method untuk membuat pemesanan dari inner class
    public Pemesanan buatPemesanan(String nama, String barang, String desain, int harga) {
        return new Pemesanan(nama, barang, desain, harga);
    }

}
