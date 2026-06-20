# PAD Lab Web Automation Test Suite - Hasil Pengujian Terbaru

Repository ini berisi kode pengujian otomatis end-to-end (E2E) untuk aplikasi **PAD Lab / Laboratory of Plant Systematic** menggunakan **Java**, **Selenium WebDriver**, **Cucumber BDD**, **JUnit Platform**, dan **Maven**.

Pengujian dilakukan melalui browser Chrome secara otomatis, sehingga proses yang diuji menyerupai aktivitas pengguna asli, mulai dari login, membuka dashboard, membuka form, mengisi data, melakukan submit pengajuan, hingga memvalidasi pembatasan akses berdasarkan role pengguna.

---

## 1. Penjelasan Singkat SUT (System Under Test)

**PAD Lab / Laboratory of Plant Systematic** adalah aplikasi berbasis web yang digunakan untuk mendukung pengelolaan layanan laboratorium, khususnya pada proses pengajuan mahasiswa, pengelolaan dashboard berdasarkan role, serta kontrol akses pengguna.

### Fitur utama aplikasi

1. Login dan logout
2. Dashboard Mahasiswa
3. Dashboard Asisten
4. Dashboard Admin
5. Research Request
6. Plant Identification
7. Equipment Loan
8. Overtime Request
9. Role Access Control

Aplikasi dijalankan secara lokal melalui:

```text
http://localhost:3000
```

---

## 2. Penjelasan Singkat Test Suite

Test suite ini menggunakan pendekatan **Behavior-Driven Development (BDD)** dengan format skenario **Gherkin**, yaitu:

```gherkin
Given ...
When ...
Then ...
```

### Teknologi yang digunakan

| Komponen | Fungsi |
|---|---|
| Java | Bahasa pemrograman automation test |
| Selenium WebDriver | Mengontrol browser Chrome secara otomatis |
| Cucumber | Menulis skenario test dalam format BDD |
| JUnit Platform | Menjalankan test suite |
| Maven | Mengelola dependency dan menjalankan pengujian |
| Page Object Model | Memisahkan logic halaman dengan step pengujian |

### Jenis pengujian

1. **End-to-End Testing**  
   Sistem diuji dari awal hingga akhir melalui browser, menyerupai perilaku pengguna nyata.

2. **Black Box Testing**  
   Pengujian fokus pada input, proses, dan output aplikasi, bukan struktur kode internal aplikasi.

3. **Role-Based Access Testing**  
   Pengujian dilakukan untuk memastikan hak akses sesuai dengan role pengguna.

---

## 3. Hasil Pengujian Terbaru

Berdasarkan hasil automation test terakhir, seluruh skenario berhasil dijalankan.

```text
19 Scenarios passed
71 Steps passed
0 Failed
0 Skipped
Status: Success
```

### Ringkasan hasil

| Indikator | Hasil |
|---|---:|
| Total Scenario | 19 |
| Scenario Berhasil | 19 |
| Scenario Gagal | 0 |
| Total Step | 71 |
| Step Berhasil | 71 |
| Step Gagal | 0 |
| Status Akhir | BUILD SUCCESS / Passed |

Dengan hasil tersebut, automation test dinyatakan **berhasil** dan dapat digunakan sebagai bukti pengujian pada saat presentasi.

---

## 4. Fitur yang Diuji

### A. Authentication and Dashboard

File feature:

```text
authentication-and-dashboard.feature
```

Skenario yang diuji:

1. User tanpa login diarahkan ke halaman login saat membuka dashboard.
2. Login sebagai Mahasiswa menggunakan akun demo.
3. Login sebagai Asisten menggunakan akun demo.
4. Login sebagai Admin menggunakan akun demo.
5. Password salah ditolak oleh sistem.
6. User dapat logout dari dashboard.

---

### B. Request Form Visibility

File feature:

```text
request-form-visibility.feature
```

Skenario yang diuji:

1. Membuka form Research Request.
2. Membuka form Plant Identification.
3. Membuka form Equipment Loan.
4. Membuka form Overtime Request.

Tujuan pengujian ini adalah memastikan setiap halaman request dapat dibuka dan form utama tampil dengan benar.

---

### C. Request Submission

File feature:

```text
request-submission.feature
```

Skenario yang diuji:

1. Submit Research Request.
2. Submit Plant Identification Request.
3. Submit Equipment Loan Request.
4. Submit Overtime Request.

Tujuan pengujian ini adalah memastikan pengguna dapat mengisi form, melakukan submit, dan menerima pesan berhasil dari sistem.

---

### D. Role Based Access Control

File feature:

```text
role-access.feature
```

Skenario yang diuji:

1. User tanpa login diarahkan ke login saat membuka halaman admin approval.
2. Mahasiswa tidak dapat mengakses halaman user management.
3. Asisten dapat mengakses halaman approval queue.
4. Admin dapat mengakses halaman user management.
5. Admin dapat mengakses halaman reports.

Tujuan pengujian ini adalah memastikan sistem membatasi akses berdasarkan role pengguna.

---

## 5. Pembagian Tugas Kelompok

Materi dan pengujian ini dapat dijelaskan sebagai hasil kerja kelompok dengan pembagian tugas sebagai berikut:

| Anggota | Tugas |
|---|---|
| Anggota 1 | Menyusun test plan dan menentukan fitur yang diuji |
| Anggota 2 | Membuat skenario Cucumber dengan format Given, When, Then |
| Anggota 3 | Mengimplementasikan Page Object Model untuk halaman login dan dashboard |
| Anggota 4 | Mengimplementasikan Page Object Model untuk halaman request dan form |
| Anggota 5 | Menjalankan test, mengecek report, screenshot, dan menyusun dokumentasi hasil |

---

## 6. Struktur Repository

Struktur folder automation test:

```text
padlab-web-automation-tests-presentasi-v6/
├── pom.xml
├── README.md
├── README_PRESENTASI.md
├── README_FAST.md
├── README_FIX_LOG.md
├── README_V6.md
├── run-presentasi-aman.bat
├── run-full-cepat.bat
├── src/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── pad2lab/
│       │           ├── driver/
│       │           │   └── DriverFactory.java
│       │           ├── hooks/
│       │           │   └── Hooks.java
│       │           ├── pages/
│       │           │   ├── BasePage.java
│       │           │   ├── DashboardPage.java
│       │           │   ├── LoginPage.java
│       │           │   └── RequestPage.java
│       │           ├── runners/
│       │           │   └── RunCucumberTest.java
│       │           ├── steps/
│       │           │   ├── AuthAndDashboardSteps.java
│       │           │   ├── RequestSubmissionSteps.java
│       │           │   └── RoleAccessSteps.java
│       │           └── support/
│       │               ├── TestConfig.java
│       │               └── TestData.java
│       └── resources/
│           └── features/
│               ├── authentication-and-dashboard.feature
│               ├── request-form-visibility.feature
│               ├── request-submission.feature
│               └── role-access.feature
└── target/
    ├── cucumber-report.html
    ├── screenshots/
    └── surefire-reports/
```

---

## 7. Prasyarat Menjalankan Test

Sebelum menjalankan automation test, pastikan perangkat sudah memiliki:

1. **Node.js LTS**  
   Digunakan untuk menjalankan aplikasi web PAD Lab.

2. **Java JDK 17 atau lebih baru**  
   Digunakan untuk menjalankan automation test berbasis Java.

3. **Apache Maven**  
   Digunakan untuk menjalankan perintah `mvn test`.

4. **Google Chrome**  
   Digunakan sebagai browser untuk pengujian Selenium.

5. **Visual Studio Code / IntelliJ IDEA**  
   Digunakan untuk membuka dan mengedit project jika diperlukan.

---

## 8. Cara Menjalankan Web

Buka terminal pertama, lalu masuk ke folder web:

```powershell
cd D:\pppl\padlab-web
```

Jalankan aplikasi web:

```powershell
npm run dev
```

Pastikan aplikasi dapat dibuka pada browser:

```text
http://localhost:3000
```

Jika halaman login PAD Lab tampil, maka web sudah siap diuji.

---

## 9. Cara Menjalankan Automation Test

Buka terminal kedua, lalu masuk ke folder automation test:

```powershell
cd D:\pppl\padlab-web-automation-tests-presentasi-v6
```

Jalankan test:

```powershell
mvn test "-DbaseUrl=http://localhost:3000" "-Dheadless=false" "-DdemoDelayMs=150" "-DtimeoutSeconds=10"
```

### Keterangan parameter

| Parameter | Fungsi |
|---|---|
| `-DbaseUrl=http://localhost:3000` | Menentukan alamat web yang diuji |
| `-Dheadless=false` | Browser Chrome akan terlihat saat test berjalan |
| `-DdemoDelayMs=150` | Memberi jeda kecil agar proses test terlihat saat presentasi |
| `-DtimeoutSeconds=10` | Waktu maksimal menunggu elemen tampil |

---

## 10. Mode Presentasi

Untuk presentasi, disarankan menggunakan mode visual agar dosen dapat melihat browser bergerak otomatis.

```powershell
mvn test "-DbaseUrl=http://localhost:3000" "-Dheadless=false" "-DdemoDelayMs=200" "-DtimeoutSeconds=10"
```

Jika ingin menjalankan test lebih cepat tanpa melihat browser:

```powershell
mvn test "-DbaseUrl=http://localhost:3000" "-Dheadless=true" "-DdemoDelayMs=0" "-DtimeoutSeconds=8"
```

---

## 11. Cara Melihat Hasil Test

Setelah test selesai dijalankan, hasil pengujian dapat dilihat melalui file HTML report:

```powershell
start target\cucumber-report.html
```

Atau buka manual melalui File Explorer:

```text
D:\pppl\padlab-web-automation-tests-presentasi-v6\target\cucumber-report.html
```

### Isi laporan

1. Jumlah scenario yang berhasil dan gagal.
2. Jumlah step yang berhasil dan gagal.
3. Detail setiap skenario pengujian.
4. Status setiap step: passed atau failed.
5. Screenshot otomatis jika ada kegagalan.

---

## 12. Screenshot Kegagalan

Jika ada test yang gagal, screenshot otomatis akan tersimpan pada folder:

```text
target/screenshots/
```

Folder tersebut dapat dibuka dengan perintah:

```powershell
explorer target\screenshots
```

Pada hasil pengujian terakhir, seluruh test berhasil, sehingga screenshot kegagalan tidak menjadi bukti utama. Namun fitur screenshot tetap tersedia jika pada pengujian berikutnya terjadi error.

---

## 13. Catatan Warning Selenium

Saat test berjalan, kemungkinan muncul warning seperti:

```text
Unable to find CDP implementation matching 149
```

Warning tersebut berasal dari Selenium karena versi Chrome yang digunakan lebih baru dari dukungan CDP dependency Selenium. Warning ini dapat diabaikan selama browser tetap terbuka dan test tetap berjalan.

---

## 14. Alur Presentasi yang Disarankan

Urutan presentasi:

```text
1. Jelaskan tujuan automation testing.
2. Jelaskan tools yang digunakan.
3. Jalankan web PAD Lab di localhost:3000.
4. Jalankan automation test menggunakan Maven.
5. Tunjukkan browser Chrome bergerak otomatis.
6. Tunjukkan hasil test di terminal.
7. Buka cucumber-report.html.
8. Jelaskan jumlah scenario dan step yang berhasil.
9. Jelaskan manfaat automation testing.
```

---

## 15. Narasi Presentasi Singkat

Sebelum pengujian dimulai, aplikasi PAD Lab dijalankan terlebih dahulu pada `localhost:3000`. Setelah aplikasi berhasil dibuka, automation testing dijalankan menggunakan Java, Selenium WebDriver, Cucumber, JUnit, dan Maven.

Pengujian ini termasuk end-to-end testing karena sistem diuji langsung dari sisi pengguna melalui browser. Pengujian ini juga termasuk black box testing karena fokus pengujian berada pada input, proses, dan output sistem, bukan pada struktur kode internal aplikasi.

Fitur yang diuji meliputi login, logout, dashboard berdasarkan role pengguna, request form, submit pengajuan, dan role access control. Pada saat test dijalankan, Selenium membuka browser Chrome secara otomatis, kemudian menjalankan langkah-langkah pengujian seperti membuka halaman login, memasukkan akun demo, membuka menu, mengisi form, melakukan submit, serta memvalidasi hasil yang muncul.

Setelah proses testing selesai, hasil pengujian dapat dilihat melalui Cucumber HTML Report. Berdasarkan hasil pengujian terakhir, seluruh skenario berhasil dijalankan dengan total **19 scenario passed** dan **71 steps passed**. Dengan demikian, automation testing ini dapat menjadi bukti bahwa fitur utama PAD Lab telah diuji secara otomatis dan terdokumentasi.

---

## 16. Kesimpulan

Berdasarkan hasil pengujian terbaru, automation testing pada aplikasi PAD Lab berhasil dijalankan dengan hasil:

```text
19 Scenarios passed
71 Steps passed
0 Failed
```

Dengan demikian, fitur login, dashboard role, request submission, form visibility, dan role access control telah berhasil diuji secara otomatis menggunakan Selenium, Cucumber, Java, JUnit, dan Maven.

Automation testing ini membantu proses pengujian menjadi lebih cepat, konsisten, dan terdokumentasi, sehingga cocok digunakan sebagai bahan demonstrasi pada presentasi mata kuliah PPPL.
