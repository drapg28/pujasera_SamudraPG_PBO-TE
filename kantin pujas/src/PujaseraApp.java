import java.util.Scanner;
public class PujaseraApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Membuat object dari class Kantin
        Kantin kantin = new Kantin();
        boolean berjalan = true;

        System.out.println("Selamat Datang di Sistem Kasir Pujasera!");

        while (berjalan) {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Tambah Pesanan");
            System.out.println("2. Lihat Total Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilih opsi: ");

            int pilihan = scanner.nextInt();
            scanner.nextLine(); // Membersihkan buffer

            switch (pilihan) {
                case 1:
                    kantin.tampilkanMenu();
                    System.out.print("Pilih nomor makanan untuk dipesan: ");
                    int nomorMenu = scanner.nextInt();
                    kantin.tambahPesanan(nomorMenu);
                    break;
                case 2:
                    kantin.lihatPesanan();
                    break;
                case 0:
                    berjalan = false;
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
                    break;
            }
        }
        scanner.close();
    }
}