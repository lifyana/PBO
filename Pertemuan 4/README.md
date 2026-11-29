# Pertemuan 4 – Function and Parameter

## Materi Pembelajaran

Function and Parameter merupakan materi dalam Java yang membahas penggunaan function atau method untuk membagi program menjadi beberapa bagian berdasarkan tugasnya. Parameter digunakan untuk mengirimkan data ke dalam function agar dapat diproses.

Materi yang dipelajari:
- **Function Declaration:** Mendefinisikan function yang berisi perintah untuk menjalankan tugas tertentu.
- **Function Call:** Memanggil function agar perintah di dalamnya dijalankan.
- **Parameter:** Variabel yang digunakan untuk menerima data dari pemanggil function.
- **Return Value:** Nilai yang dikembalikan oleh function menggunakan perintah `return`.
- **Void:** Tipe method yang tidak mengembalikan nilai.
- **Recursion:** Function yang memanggil dirinya sendiri.

## Live Coding

### NilaiMahasiswa.java

Program Sistem Pengelolaan Nilai Mahasiswa digunakan untuk memasukkan data mahasiswa, memilih mata kuliah, menentukan grade berdasarkan nilai, serta menampilkan hasil penilaian.

Konsep Function and Parameter yang diterapkan:

1. **Function `tentukanGrade(Double pNilai)`**
   - Digunakan untuk menentukan grade mahasiswa berdasarkan nilai yang dimasukkan.
   - Memiliki parameter `pNilai` sebagai data nilai mahasiswa.
   - Menggunakan percabangan `if-else if` untuk menentukan grade A, B, C, D, atau E.
   - Menggunakan `return` untuk mengembalikan hasil grade.

2. **Function `tampilHasil(...)`**
   - Digunakan untuk menampilkan hasil pengelolaan nilai mahasiswa.
   - Memiliki lima parameter, yaitu `pNama`, `pMatkul`, `pNilai`, `pGrade`, dan `pStatus`.
   - Menggunakan tipe `void` karena hanya menampilkan data dan tidak mengembalikan nilai.

3. **Function Call**
   - `grade = tentukanGrade(nilai);` digunakan untuk memanggil function `tentukanGrade()` dan menyimpan hasilnya ke variabel `grade`.
   - `tampilHasil(nama, matkul, nilai, grade, status);` digunakan untuk memanggil function `tampilHasil()` dengan mengirimkan data mahasiswa sebagai parameter.

## Kesimpulan

Melalui pertemuan ini, saya mempelajari cara membuat dan memanggil function dalam Java, menggunakan parameter untuk mengirimkan data, serta memahami perbedaan function yang menggunakan `return` dan `void`. Penerapan materi ini membuat program lebih terstruktur karena setiap function memiliki tugas masing-masing.
