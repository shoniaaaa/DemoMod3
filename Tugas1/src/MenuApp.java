import java.util.Scanner;

// Class untuk menyimpan data menu makanan (atribut)
class Menu {
    int id;
    String nama;
    double harga;

    // Constructor
    public Menu(int id, String nama, double harga) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
    }
}

// Class utama
public class MenuApp {

    // Method untuk menampilkan daftar menu
    public static void tampilkanMenu(Menu[] daftar) {
        System.out.println("\n========== DAFTAR MENU ==========");
        for (Menu menu : daftar) {
            System.out.printf("%d. %-15s Rp%.0f%n", menu.id, menu.nama, menu.harga);
        }
        System.out.println("=================================");
    }

    // Method untuk menghitung total harga (bisa dijadikan Custom Live Template)
    public static double hitungTotal(double harga, int jumlah) {
        return harga * jumlah;
    }

    // Method untuk menghitung diskon
    public static double hitungDiskon(double total) {
        if (total > 50000) {
            return total * 0.10; // diskon 10%
        } else {
            return 0;
        }
    }

    // Method utama
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Menu[] daftarMenu = {
                new Menu(1, "Nasi Goreng", 12000),
                new Menu(2, "Mie Goreng", 10000),
                new Menu(3, "Ayam Bakar", 15000),
                new Menu(4, "Es Teh Manis", 4000),
                new Menu(5, "Jus Jeruk", 5000)
        };

        System.out.println("=== Aplikasi Nota Pemesanan Makanan ===");
        System.out.print("Masukkan nama pembeli: ");
        String namaPembeli = input.nextLine();

        tampilkanMenu(daftarMenu);

        System.out.print("Pilih menu (1-5): ");
        int pilihan = input.nextInt();

        System.out.print("Jumlah pesanan: ");
        int jumlah = input.nextInt();

        // Perhitungan dan nota pembelian
        if (pilihan >= 1 && pilihan <= daftarMenu.length) {
            Menu menuDipilih = daftarMenu[pilihan - 1];
            double total = hitungTotal(menuDipilih.harga, jumlah);
            double diskon = hitungDiskon(total);
            double totalBayar = total - diskon;

            System.out.println("\n========== NOTA PEMBELIAN ==========");
            System.out.println("Nama Pembeli  : " + namaPembeli);
            System.out.println("Pesanan       : " + menuDipilih.nama);
            System.out.println("Harga Satuan  : Rp" + menuDipilih.harga);
            System.out.println("Jumlah        : " + jumlah);
            System.out.println("Subtotal      : Rp" + total);
            if (diskon > 0) {
                System.out.println("Diskon (10%)  : Rp" + diskon);
            }
            System.out.println("Total Bayar   : Rp" + totalBayar);
            System.out.println("=====================================");
            System.out.println("Terima kasih telah memesan!");
        } else {
            System.out.println("Pilihan menu tidak valid!");
            dis
        }

        input.close();
    }
}
