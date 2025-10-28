# 🍽️ Food Order App (Java)

Program ini merupakan aplikasi pemesanan makanan sederhana yang dibuat menggunakan bahasa Java.  
Aplikasi ini dapat menghitung total harga pesanan, memberikan diskon otomatis sebesar 10%, dan menampilkan nota pembelian dengan format rapi.  
Kode ditulis menggunakan konsep **Object-Oriented Programming (OOP)** dan telah dilengkapi dengan **dokumentasi JavaDoc** pada setiap class dan method.

---

## 📦 Kelas: FoodOrder
Kelas ini digunakan untuk merepresentasikan satu pesanan makanan dalam sistem.  
Memiliki atribut dan method yang berfungsi untuk melakukan perhitungan harga serta menampilkan detail pesanan.

### 🧱 Atribut:
- `name` → Nama makanan yang dipesan
- `price` → Harga satuan makanan
- `quantity` → Jumlah makanan yang dipesan

### ⚙️ Method:
- `calculateTotal()` → Menghitung total harga pesanan (harga × jumlah)
- `calculateDiscount()` → Menghitung potongan harga (diskon 10%)
- `calculateFinalPayment()` → Menghitung total pembayaran akhir setelah diskon
- `displayInfo()` → Menampilkan informasi lengkap pesanan ke layar

---

## 🧩 Contoh Penggunaan
```java
FoodOrder order = new FoodOrder("Nasi Goreng", 15000, 2);
order.displayInfo();
