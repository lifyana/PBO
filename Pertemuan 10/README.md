# Pertemuan 10 – Polymorphism

## Materi Pembelajaran

**Polymorphism** merupakan salah satu konsep dalam Object-Oriented Programming (OOP) yang berarti banyak bentuk. Polymorphism memungkinkan suatu method memiliki perilaku yang berbeda meskipun menggunakan nama method yang sama.

Dengan polymorphism, beberapa objek dari subclass yang berbeda dapat diperlakukan menggunakan satu referensi dari superclass.

### Konsep Polymorphism

- **Method Overriding:** Proses ketika subclass mendefinisikan kembali method yang diwarisi dari superclass dengan implementasi yang berbeda.
- **Dynamic Binding:** Proses ketika Java menentukan method yang dijalankan berdasarkan objek sebenarnya saat program berjalan.
- **Superclass Reference:** Referensi dari superclass yang dapat digunakan untuk menampung objek dari subclass.
- **Code Reusability:** Memungkinkan penggunaan kode yang lebih fleksibel dan mengurangi pengulangan kode.

## Implementasi pada Project

### Sistem Informasi Adaptasi Hewan

Pada pertemuan ini, konsep polymorphism diterapkan melalui program Sistem Informasi Adaptasi Hewan. Program ini menggambarkan beberapa jenis hewan yang memiliki cara beradaptasi berbeda sesuai dengan lingkungannya.

### Struktur Class

- **animal:** Berperan sebagai superclass yang memiliki atribut nama, habitat, dan suhu lingkungan serta method `info()` dan `caraBeradaptasi()`.
- **HewanGurun:** Subclass yang memiliki atribut `caraMenghematAir`.
- **HewanKutub:** Subclass yang memiliki atribut `lapisanPelindung`.
- **HewanHutan:** Subclass yang memiliki atribut `kemampuanMemanjat`.
- **Main:** Class utama yang menjalankan program dan menerima input dari pengguna.

### Penerapan Polymorphism

**1. Inheritance**

Pada project ini digunakan Hierarchical Inheritance (Pewarisan Hierarkis), yaitu kondisi ketika beberapa subclass mewarisi atribut dan method dari satu superclass yang sama.

Struktur pewarisannya:

Superclass: animal

Subclass: HewanGurun

Subclass: HewanKutub

Subclass: HewanHutan

Ketiga subclass tersebut menggunakan extends animal untuk mewarisi atribut dan method dari class animal.

Dengan inheritance, setiap subclass dapat menggunakan atribut dan method umum dari superclass, sekaligus memiliki atribut dan perilaku khusus masing-masing..

**2. Method Overriding**

Ketiga subclass menggunakan `@Override` untuk mendefinisikan ulang method `caraBeradaptasi()` dengan perilaku yang berbeda.

- HewanGurun: Menampilkan cara adaptasi dengan menghemat air.
- HewanKutub: Menampilkan cara adaptasi dengan menjaga suhu tubuh.
- HewanHutan: Menampilkan kemampuan beradaptasi dengan memanjat pohon.

**3. Superclass Reference**

Pada class `Main`, terdapat deklarasi:

`animal hewan = null;`

Variabel `hewan` merupakan referensi superclass yang digunakan untuk menampung objek dari subclass yang dipilih pengguna.

**4. Dynamic Binding**

Objek dari subclass dimasukkan ke dalam variabel `hewan` melalui pilihan pengguna. Ketika program memanggil:

`hewan.caraBeradaptasi();`

Java akan menjalankan method `caraBeradaptasi()` sesuai dengan objek sebenarnya, yaitu `HewanGurun`, `HewanKutub`, atau `HewanHutan`.

Dengan demikian, satu nama method dapat menghasilkan perilaku yang berbeda berdasarkan objek yang digunakan.

## Kesimpulan

Polymorphism memungkinkan beberapa objek dari subclass yang berbeda menggunakan referensi superclass yang sama, tetapi tetap memiliki perilaku masing-masing.

Pada project Sistem Informasi Adaptasi Hewan, konsep ini diterapkan melalui method overriding pada method `caraBeradaptasi()` dan penggunaan referensi superclass `animal` untuk menampung objek dari berbagai subclass.
