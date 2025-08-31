import java.util.ArrayList;
public class Kantin {
    private ArrayList<Makanan> menu;
    private ArrayList<Makanan> pesanan;

    // Constructor
    public Kantin() {
        this.menu = new ArrayList<>();
        this.pesanan = new ArrayList<>();
        // Inisialisasi menu default
        initMenu();
    }

    // Method untuk mengisi menu dengan data awal
    private void initMenu() {
        menu.add(new Makanan("Nasi Goreng", 15000, "Makanan Berat"));
        menu.add(new Makanan("Mie Ayam", 12000, "Makanan Berat"));
        menu.add(new Makanan("Baso Tahu", 10000, "Makanan Ringan"));
        menu.add(new Makanan("Es Teh Manis", 5000, "Minuman"));
        menu.add(new Makanan("Jus Alpukat", 8000, "Minuman"));
    }

    // Menampilkan semua item di menu
    public void tampilkanMenu() {
        System.out.println("--- MENU PUJASERA ---");
        for (int i = 0; i < menu.size(); i++) {
            System.out.print((i + 1) + ". ");
            menu.get(i).info();
        }
        System.out.println("---------------------");
    }

    // Menambahkan pesanan berdasarkan nomor menu
    public void tambahPesanan(int nomorMenu) {
        if (nomorMenu > 0 && nomorMenu <= menu.size()) {
            Makanan makananDipesan = menu.get(nomorMenu - 1);
            pesanan.add(makananDipesan);
            System.out.println(makananDipesan.getNama() + " berhasil ditambahkan ke pesanan.");
        } else {
            System.out.println("Nomor menu tidak valid!");
        }
    }

    // Menampilkan pesanan saat ini dan total harga
    public void lihatPesanan() {
        if (pesanan.isEmpty()) {
            System.out.println("Anda belum memesan apapun.");
            return;
        }

        System.out.println("\n--- PESANAN ANDA ---");
        double totalHarga = 0;
        for (Makanan item : pesanan) {
            item.info();
            totalHarga += item.getHarga();
        }
        System.out.println("---------------------");
        System.out.println("TOTAL BAYAR: Rp" + totalHarga);
        System.out.println("---------------------");
    }
}