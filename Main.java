public class Main {

    public static void main(String[] args) {

        // Inisialisasi Jasa Lukis
        String[] barang = {"Sepatu", "Tas", "Dompet", "Jaket"};
        JasaLukis jasa = new JasaLukis("Fiari Art Studio", "Lampung", barang);

        jasa.tampilkanInfoJasa();

        // Membuat 2 pemesanan
        JasaLukis.Pemesanan p1 = jasa.buatPemesanan(
                "Ahmad",
                "Sepatu",
                "Grafitti Warna",
                150000
        );

        JasaLukis.Pemesanan p2 = jasa.buatPemesanan(
                "Juli",
                "Tas Branded",
                "Motif Anime",
                250000
        );

        // Menampilkan hasil pesanan
        p1.tampilkanDetailPemesanan();
        p2.tampilkanDetailPemesanan();

        // Hitung total biaya
        int totalBiaya = p1.getHarga() + p2.getHarga();
        System.out.println("Total Biaya Semua Pesanan: Rp " + totalBiaya);
    }
}
