# Pertemuan 7 – Memory Management

## Materi Pembelajaran

Memory Management merupakan proses pengelolaan memori yang digunakan oleh program selama proses eksekusi. Dalam Java, memori digunakan untuk menyimpan data, menjalankan method, dan membuat object.

Materi yang dipelajari:
- **Call Stack (Runtime Stack):** Area memori yang digunakan untuk menyimpan informasi pemanggilan method, seperti variabel lokal, parameter, dan alamat kembali.
- **Heap:** Area memori yang digunakan untuk menyimpan object yang dibuat selama program berjalan.
- **Call Frame:** Bagian dari Call Stack yang menyimpan informasi setiap pemanggilan method, termasuk parameter, variabel lokal, dan return address.
- **Typical Calling Sequence:** Urutan pemanggilan method dari satu method ke method lainnya selama program dijalankan.
- **Simple Variables:** Variabel sederhana yang menyimpan nilai secara langsung, seperti tipe data `int`, `double`, dan `boolean`.
- **Reference Variables:** Variabel yang menyimpan referensi atau alamat untuk mengakses object yang berada di Heap.
- **Object Creation:** Proses pembuatan object menggunakan keyword `new`.
- **Garbage Collection:** Mekanisme Java untuk membersihkan object yang sudah tidak dapat dijangkau oleh program.

## Implementasi pada Project

### Sistem Manajemen Pelayanan Kependudukan

Materi Memory Management diterapkan dengan mengamati proses pemanggilan method dan penggunaan object dalam project pelayanan kependudukan.

Penerapannya meliputi:
1. **Typical Calling Sequence:** Proses pemanggilan method dimulai dari `main()`, kemudian memanggil constructor, setter, dan method `tampilkanData()`.
2. **Simple Variables:** Variabel lokal seperti `int pilih` digunakan untuk menyimpan pilihan dokumen dalam Call Frame method `main()`.
3. **Reference Variables:** Variabel `data` digunakan sebagai referensi untuk mengakses object `SistemKependudukan`.
4. **Heap:** Object `SistemKependudukan` dibuat menggunakan keyword `new` dan disimpan di Heap.
5. **Call Frame:** Setiap pemanggilan method memiliki Call Frame yang menyimpan informasi selama method tersebut dijalankan.

## Kesimpulan

Melalui pertemuan ini, saya mempelajari bagaimana Java mengelola memori melalui Call Stack dan Heap. Saya juga memahami hubungan antara Call Frame, pemanggilan method, variabel sederhana, reference variable
