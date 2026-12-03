<<<<<<< HEAD
git add README.md
git commit -m "Menambahkan dokumentasi README"
git push origin master
=======
# Project Mandiri — Sistem Manajemen Event dan Kepanitiaan (PBO Java)

Repositori ini berisi kumpulan kode sumber (*source code*) tugas praktikum dan proyek mandiri mata kuliah **Pemrograman Berorientasi Objek (PBO)** yang dikembangkan secara bertahap dari **Pertemuan 1 hingga Pertemuan 8**.

Studi kasus yang diangkat dalam proyek mandiri ini adalah **Sistem Manajemen Event dan Kepanitiaan**, yaitu sebuah program berbasis Java yang dirancang untuk membantu proses pengelolaan data acara, kepanitiaan, pembagian tanggung jawab, sponsor, serta status pelaksanaan acara.

Proyek ini dikembangkan sebagai penerapan konsep Pemrograman Berorientasi Objek, mulai dari struktur dasar program, penggunaan variabel dan method, percabangan, pengelolaan data, *encapsulation*, hingga konsep pengelolaan memori dan *inheritance* sesuai materi perkuliahan.

## Identitas Mahasiswa

- **Nama:** Ela Eliawati
- **NIM:** 20250801087
- **Program Studi:** Teknik Informatika
- **Fakultas:** Ilmu Komputer
- **Universitas:** Universitas Esa Unggul
- **Mata Kuliah:** Pemrograman Berorientasi Objek (Java)

## Struktur Direktori & Perkembangan Materi

Setiap folder di dalam repositori ini berisi kumpulan tugas praktikum sesuai materi yang dipelajari pada setiap pertemuan.

| Folder Pertemuan  | Topik / Materi                        | Daftar File                                                                                                                                                   | Konsep yang Dipelajari                                                                                  |
| ----------------- | ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------- |
| `SRC/pertemuan 1` | Pengenalan Java                       | `LuasBangun.java`, laporan praktikum                                                                                                                          | Struktur dasar program Java, class, method main(), dan operasi perhitungan luas bangun.                 |
| `SRC/pertemuan 2` | Tipe Data dan Variabel                | `pertemuan2.java`                                                                                                                                             | Pengenalan tipe data, deklarasi variabel, penggunaan operator, dan dasar pemrograman Java.              |
| `SRC/pertemuan 3` | Control Statement                     | `Ganjil_genap3.java`, `bilanganTerbesar_3.java`, `diskon_terbatas3.java`, `penentuanHari3.java`, dan file lainnya                                             | Percabangan, pengambilan keputusan, kondisi if-else, switch-case, serta pengolahan input.               |
| `SRC/pertemuan 4` | Function dan Method                   | `proyek_peribadi.java`                                                                                                                                        | Pembuatan fungsi, method, pemanggilan method, dan pengorganisasian instruksi program.                   |
| `SRC/pertemuan 5` | Konsep Pemrograman Berorientasi Objek | `ivecode.java`                                                                                                                                                | Pengenalan penerapan konsep class, object, atribut, dan method.                                         |
| `SRC/pertemuan 6` | Encapsulation dan Studi Kasus         | `dataacara.java`, `main.java`                                                                                                                                 | Pemisahan class, pengelolaan atribut dan method, serta penerapan konsep objek dalam studi kasus.        |
| `SRC/pertemuan 7` | Memory Management                     | `contoh_A_TypicalCallingSequence.java`, `contoh_Call_Frames_ReferenceVariables.java`, `contoh_Call_Frames_SimpleVariables.java`, `tugas1.java`, `tugas2.java` | Pemahaman Call Stack, Typical Calling Sequence, Stack Frame, Simple Variables, dan Reference Variables. |
| `SRC/pertemuan 8` | Evaluasi Materi PBO                   | `quis8.java`, `quis8_2.java`, `quis8_3.java`                                                                                                                  | Penerapan dan evaluasi pemahaman materi Pemrograman Berorientasi Objek.                                 |

Selain folder praktikum, terdapat folder `projek_pbo` yang digunakan untuk mengembangkan proyek mandiri Sistem Manajemen Event dan Kepanitiaan.

## Proyek Mandiri — Sistem Manajemen Event dan Kepanitiaan

Proyek ini merupakan implementasi konsep PBO dalam bentuk program pengelolaan acara dan kepanitiaan.

Program dikembangkan untuk mengelola informasi acara, data panitia, pembagian tugas, sponsor, dan status kegiatan melalui sistem berbasis menu pada terminal.

### Fitur Utama Program

1. **Input Data Acara:** Memasukkan informasi acara yang akan diselenggarakan ke dalam sistem.
2. **Menampilkan Data Acara:** Menampilkan seluruh data acara yang telah dimasukkan.
3. **Edit Data Acara:** Memperbarui informasi acara yang sudah tersimpan.
4. **Manajemen Kepanitiaan:** Mengelola informasi ketua, jabatan, divisi, dan anggota panitia.
5. **Pembagian Tanggung Jawab:** Mengelola tugas dan tanggung jawab masing-masing bagian kepanitiaan.
6. **Manajemen Sponsor:** Menyimpan dan mengelola informasi sponsor yang mendukung penyelenggaraan acara.
7. **Pengelolaan Status Acara:** Mengelola informasi status kegiatan agar perkembangan acara dapat diketahui.

### Konsep PBO yang Diterapkan

- **Class dan Object:** Membentuk objek berdasarkan kelas yang merepresentasikan data acara dan kepanitiaan.
- **Encapsulation:** Mengelola atribut dan method dalam kelas untuk menjaga pengaturan akses data.
- **ArrayList:** Menyimpan dan mengelola kumpulan data secara dinamis.
- **Method:** Memisahkan proses program ke dalam fungsi-fungsi tertentu agar kode lebih terstruktur.
- **Object Interaction:** Menghubungkan beberapa objek untuk menjalankan proses pengelolaan acara.
- **Constructor:** Menginisialisasi objek dengan nilai awal yang diperlukan.

## Teknologi dan Bahasa Pemrograman

Teknologi yang digunakan dalam pengembangan tugas dan proyek ini:

- **Bahasa Pemrograman:** Java
- **IDE / Code Editor:** Visual Studio Code dan Apache NetBeans
- **Version Control:** Git
- **Repository Hosting:** GitHub
- **Data Structure:** ArrayList

## Cara Menjalankan Program

1. Clone repository ini atau unduh seluruh source code ke komputer.
2. Buka folder repository menggunakan Visual Studio Code atau Apache NetBeans.
3. Pastikan Java Development Kit (JDK) sudah terpasang dan dikonfigurasi.
4. Buka folder pertemuan atau folder proyek yang ingin dijalankan.
5. Pastikan file Java yang saling berhubungan berada dalam struktur package yang sesuai.
6. Jalankan file utama (`main.java` atau class yang memiliki method `main()`).
7. Ikuti instruksi yang ditampilkan pada terminal untuk menggunakan program.

## Tujuan Pengembangan

Melalui tugas praktikum dan proyek mandiri ini, diharapkan dapat memahami dan menerapkan konsep Pemrograman Berorientasi Objek menggunakan bahasa Java, meningkatkan kemampuan dalam menyusun program secara terstruktur, serta memahami hubungan antara class, object, atribut, method, dan pengelolaan data.

Proyek ini juga menjadi dokumentasi perkembangan pembelajaran selama mengikuti mata kuliah Pemrograman Berorientasi Objek di Universitas Esa Unggul.

---

**Dikembangkan oleh:** Ela Eliawati

**Program Studi Teknik Informatika — Universitas Esa Unggul**

*Mata Kuliah Pemrograman Berorientasi Objek (PBO)*
>>>>>>> 99ad272 (Menambahkan README)
