# Pertemuan 6 – Implementation of Encapsulation

## Materi Pembelajaran

Pada pertemuan ini, materi Encapsulation diterapkan ke dalam program Java dengan menggunakan class, atribut, dan method. Penerapan ini bertujuan untuk melindungi data serta mengatur bagaimana data dapat diakses dan diubah.

Materi yang diterapkan:
- **Private Attribute:** Menggunakan access modifier `private` untuk membatasi akses langsung terhadap atribut dalam class.
- **Getter:** Digunakan untuk mengambil atau membaca nilai atribut.
- **Setter:** Digunakan untuk mengubah nilai atribut dengan validasi tertentu.
- **Constructor:** Digunakan untuk menginisialisasi atribut ketika object dibuat.
- **Public Method:** Digunakan sebagai perantara agar data dapat diakses melalui method yang telah disediakan.

## Implementasi pada Project

### Sistem Manajemen Pelayanan Kependudukan

Pada project ini, konsep Encapsulation diterapkan untuk mengelola data kependudukan, seperti nama, alamat, NIK, dan jenis dokumen yang diajukan.

Penerapannya meliputi:
1. Atribut nama, alamat, NIK, dan dokumen dibuat menggunakan access modifier `private`.
2. Method setter digunakan untuk mengisi dan mengubah data, termasuk melakukan validasi NIK agar terdiri dari 16 digit.
3. Method getter digunakan untuk mengambil data yang telah tersimpan.
4. Constructor digunakan untuk menginisialisasi data nama dan alamat ketika object dibuat.
5. Method `tampilkanData()` digunakan untuk menampilkan informasi kependudukan.

## Kesimpulan

Melalui pertemuan ini, saya mempelajari cara menerapkan konsep Encapsulation ke dalam sebuah project Java. Dengan menggunakan atribut `private`, getter, setter, dan constructor, data dapat dikelola dengan lebih terkontrol sehingga program menjadi lebih terstruktur dan mudah dikembangkan.
