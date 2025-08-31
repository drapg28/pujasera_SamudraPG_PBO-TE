public class Makanan {
    private String nama;
    private double harga;
    private String kategori;

    // Constructor untuk membuat objek Makanan baru
    public Makanan(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // --- GETTER METHODS ---
    public String getNama() {
        return this.nama;
    }

    public double getHarga() {
        return this.harga;
    }

    public String getKategori() {
        return this.kategori;
    }

    // --- SETTER METHODS ---
    public void setHarga(double harga) {
        if (harga >= 0) {
            this.harga = harga;
        } else {
            System.out.println("Harga tidak boleh negatif.");
        }
    }

    // Method untuk menampilkan informasi item makanan
    public void info() {
        System.out.println(this.nama + " (" + this.kategori + ") - Rp" + this.harga);
    }
}