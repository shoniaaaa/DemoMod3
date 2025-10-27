package after_refactor;

/**
 * Kelas {@code FoodOrder} digunakan untuk merepresentasikan pesanan makanan
 * dalam sistem pemesanan sederhana. Kelas ini menyimpan informasi tentang
 * nama makanan, harga satuan, jumlah pesanan, serta menyediakan method
 * untuk menghitung total harga, diskon, dan total akhir pembayaran.
 * <p>
 * Contoh penggunaan:
 * <pre>
 * FoodOrder order = new FoodOrder("Nasi Goreng", 15000, 2);
 * order.displayInfo();
 * </pre>
 * </p>
 *
 * @author Shonia Ardhy Prastiwi
 * @version 1.0
 */
public class FoodOrder {

    /** Nama makanan yang dipesan */
    private String name;

    /** Harga satuan makanan */
    private double price;

    /** Jumlah pesanan */
    private int quantity;

    /** Besar persentase diskon (10%) */
    private static final double DISCOUNT_RATE = 0.1;

    /**
     * Konstruktor untuk membuat objek FoodOrder baru.
     *
     * @param name     nama makanan yang dipesan
     * @param price    harga satuan makanan
     * @param quantity jumlah pesanan
     */
    public FoodOrder(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    /**
     * Menghitung total harga pesanan sebelum diskon.
     *
     * @return total harga (price * quantity)
     */
    public double calculateTotal() {
        return price * quantity;
    }

    /**
     * Menghitung jumlah diskon berdasarkan total harga.
     *
     * @return nilai diskon sebesar 10% dari total harga
     */
    public double calculateDiscount() {
        return calculateTotal() * DISCOUNT_RATE;
    }

    /**
     * Menghitung total pembayaran akhir setelah diskon diterapkan.
     *
     * @return total harga setelah dikurangi diskon
     */
    public double calculateFinalPayment() {
        return calculateTotal() - calculateDiscount();
    }

    /**
     * Menampilkan informasi lengkap tentang pesanan makanan,
     * termasuk nama, harga, jumlah, total, diskon, dan total akhir pembayaran.
     */
    public void displayInfo() {
        System.out.println("=== Detail Pesanan ===");
        System.out.println("Nama Makanan  : " + name);
        System.out.println("Harga Satuan  : " + price);
        System.out.println("Jumlah Pesan  : " + quantity);
        System.out.println("Total Harga   : " + calculateTotal());
        System.out.println("Diskon (10%)  : " + calculateDiscount());
        System.out.println("Total Bayar   : " + calculateFinalPayment());
    }
}
