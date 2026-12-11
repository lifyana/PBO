# PERTEMUAN 11 – EXCEPTION HANDLING

---

## SOAL 1 – TEBAK OUTPUT

### Soal

Perhatikan kode program berikut dan tentukan output yang dihasilkan.

```java
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
```

### Jawaban

Output:

```text
A
C
D
E
```

### Penjelasan

1. Huruf A ditampilkan karena perintah pertama berhasil dijalankan.
2. `angka[3]` menyebabkan `ArrayIndexOutOfBoundsException` karena indeks array hanya 0, 1, dan 2.
3. Program masuk ke blok `catch` dan menampilkan C.
4. Blok `finally` tetap dijalankan dan menampilkan D.
5. Setelah itu, program melanjutkan perintah berikutnya dan menampilkan E.

Huruf B tidak ditampilkan karena terjadi exception sebelum perintah tersebut dijalankan.

---

## SOAL 2 – IDENTIFY EXCEPTION CLASS

### Soal

Identifikasi jenis exception yang terjadi pada setiap potongan kode berikut.

### Jawaban

**1. Pembagian dengan nol**

```java
int hasil = 15 / 0;
```

Exception: `ArithmeticException`

Penjelasan: Terjadi karena program melakukan operasi pembagian bilangan bulat dengan nol.

**2. Mengakses panjang String bernilai null**

```java
String nama = null;
System.out.println(nama.length());
```

Exception: `NullPointerException`

Penjelasan: Terjadi karena program memanggil method `length()` pada variabel yang bernilai `null`.

**3. Mengubah String menjadi integer**

```java
int nilai = Integer.parseInt("sepuluh");
```

Exception: `NumberFormatException`

Penjelasan: Terjadi karena teks `"sepuluh"` tidak dapat dikonversi menjadi tipe data integer.

**4. Mengakses indeks array di luar batas**

```java
int[] data = {1, 2};
System.out.println(data[5]);
```

Exception: `ArrayIndexOutOfBoundsException`

Penjelasan: Terjadi karena program mengakses indeks ke-5, sedangkan array hanya memiliki indeks 0 dan 1.

---

## SOAL 3 – DEBUGGING

### Soal

Perbaiki kode program yang memiliki kesalahan pada urutan blok `catch` dan penanganan input yang tidak sesuai.

### Jawaban

Kode program setelah diperbaiki:

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.next();

            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
            }
        }

        sc.close();
    }
}
```

### Penjelasan

Terdapat dua kesalahan pada kode awal:

1. Urutan blok `catch` tidak tepat. `Exception` merupakan kelas induk sehingga harus diletakkan setelah `InputMismatchException`.
2. Input yang salah tidak dibersihkan. Oleh karena itu, digunakan `sc.next()` untuk membuang input yang tidak sesuai agar program dapat meminta input kembali.

### Contoh Output

```text
Masukkan umur: abc
Harus berupa angka!
Masukkan umur: 19
Umur: 19
```

---

## SOAL 4 – THROW DAN THROWS

### Soal

Buat method `tarikSaldo()` dengan ketentuan:

1. Jika jumlah penarikan kurang dari atau sama dengan nol, lempar exception dengan pesan "Jumlah penarikan harus lebih dari 0".
2. Jika jumlah penarikan melebihi saldo, lempar exception dengan pesan "Saldo tidak mencukupi".
3. Jika penarikan berhasil, tampilkan sisa saldo.
4. Panggil method tersebut menggunakan `try-catch` pada method `main()`.

### Jawaban

```java
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {

        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }

        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }

        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
```

### Output

```text
Saldo tidak mencukupi
```

### Penjelasan

- `throws Exception` digunakan untuk mendeklarasikan bahwa method dapat menghasilkan exception.
- `throw new Exception()` digunakan untuk melempar exception secara manual.
- `e.getMessage()` digunakan untuk mengambil pesan kesalahan dari exception.

Pada contoh tersebut, saldo yang tersedia adalah Rp50.000, sedangkan jumlah penarikan adalah Rp100.000. Karena jumlah penarikan melebihi saldo, program menampilkan pesan "Saldo tidak mencukupi".

---

## SOAL 5 – MULTIPLE CATCH, LOOP, DAN FINALLY

### Soal

Buat program yang meminta pengguna memasukkan dua bilangan integer untuk operasi pembagian. Program harus menangani kesalahan input menggunakan `InputMismatchException`, menangani pembagian dengan nol menggunakan `ArithmeticException`, mengulangi input sampai berhasil, dan menampilkan pesan pada blok `finally`.

### Jawaban

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                sc.next();

            } catch (ArithmeticException e) {
                System.out.println("Tidak bisa membagi dengan nol!");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

### Contoh Output

```text
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Tidak bisa membagi dengan nol!
--- Proses pengecekan selesai ---
```

### Penjelasan

1. `try` digunakan untuk menjalankan proses input dan pembagian.
2. `catch (InputMismatchException e)` menangani kesalahan ketika pengguna memasukkan input selain angka.
3. `catch (ArithmeticException e)` menangani kesalahan ketika terjadi pembagian dengan nol.
4. `while (true)` digunakan untuk mengulangi proses input sampai berhasil.
5. `break` digunakan untuk menghentikan perulangan ketika proses berhasil.
6. `finally` digunakan untuk menampilkan pesan setelah setiap percobaan.

---

## KESIMPULAN

Exception Handling merupakan mekanisme dalam Java yang digunakan untuk menangani kesalahan ketika program dijalankan.

Melalui praktikum ini, dipelajari penggunaan `try`, `catch`, `finally`, `throw`, dan `throws`, serta cara menangani berbagai jenis exception.

Dengan menerapkan Exception Handling, program dapat menangani kesalahan secara lebih terstruktur dan memberikan pesan yang sesuai ketika terjadi kesalahan input maupun proses.

---
