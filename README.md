## 📌 Deskripsi Aplikasi

MoodQuote merupakan aplikasi Graphical User Interface (GUI) berbasis Java Swing yang digunakan untuk menampilkan kata-kata motivasi secara acak. Aplikasi ini dibuat untuk memberikan inspirasi melalui kumpulan kutipan motivasi yang dapat diganti dengan menekan tombol.

Aplikasi ini dikembangkan sebagai latihan dan eksplorasi materi Graphical User Interface pada Java dengan menerapkan lima komponen utama GUI.

## ✨ Fitur Aplikasi

- **Random Motivation:** Menampilkan kata-kata motivasi secara acak.
- **Inspirasi Baru:** Mengganti kutipan motivasi dengan kutipan lainnya.
- **Reset:** Mengembalikan tampilan kutipan ke kondisi awal.
- **Simple Interface:** Memiliki tampilan sederhana dengan kombinasi warna pastel ungu dan putih.

## 📚 Penerapan 5 Komponen Utama GUI

### 1. Top-Level Container Class

**Class: `JFrame`**

`JFrame` digunakan sebagai jendela utama aplikasi yang menampung seluruh komponen GUI. Pada aplikasi MoodQuote, `JFrame` digunakan untuk mengatur judul aplikasi, ukuran jendela, posisi, dan operasi penutupan aplikasi.

### 2. Intermediate Container Class

**Class: `JPanel`**

`JPanel` digunakan sebagai wadah untuk mengelompokkan beberapa komponen GUI agar tampilan aplikasi lebih terstruktur.

Pada aplikasi MoodQuote, `JPanel` digunakan dalam beberapa bagian, yaitu:

- `utama`: Sebagai panel utama aplikasi.
- `panelAtas`: Untuk menampilkan judul dan deskripsi.
- `panelTengah`: Untuk menampilkan kutipan motivasi.
- `panelTombol`: Untuk menempatkan tombol interaksi.

### 3. Atomic Component Class

Komponen yang digunakan untuk menampilkan informasi dan menerima interaksi dari pengguna, yaitu:

| Class | Fungsi |
|---|---|
| `JLabel` | Menampilkan judul, deskripsi, dan sumber kutipan. |
| `JTextArea` | Menampilkan kata-kata motivasi. |
| `JButton` | Menyediakan tombol untuk mengganti dan mengatur ulang kutipan. |

### 4. Layout Classes

Aplikasi MoodQuote menggunakan tiga jenis Layout untuk mengatur posisi komponen GUI, yaitu:

- **BorderLayout:** Mengatur posisi panel atas, tengah, dan tombol pada panel utama.
- **GridLayout:** Mengatur judul dan deskripsi dalam susunan baris dan kolom.
- **FlowLayout:** Mengatur posisi tombol secara berurutan.

### 5. Event Listener

**Interface: `ActionListener`**

`ActionListener` digunakan untuk menangani tindakan pengguna ketika menekan tombol. Implementasinya menggunakan method override `actionPerformed()`.

Terdapat dua interaksi utama pada aplikasi MoodQuote:

- **Tombol Inspirasi Baru:** Menggunakan `Math.random()` untuk memilih dan menampilkan kutipan motivasi secara acak dari array.
- **Tombol Reset:** Mengembalikan teks kutipan ke tampilan awal.

Meskipun MoodQuote hanya aplikasi sederhana yang menampilkan kutipan secara acak dan kode nya juga hanya 100 san, saya sebagai newbie bisa untuk memahaminya sedikit demi sedikit.