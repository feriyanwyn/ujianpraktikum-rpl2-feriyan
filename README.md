## Data Music Management

Aplikasi desktop berbasis Java untuk mengelola data alat musik. Aplikasi ini menyediakan fitur CRUD (Create, Read, Update, Delete) dengan antarmuka Java Swing serta menggunakan Hibernate untuk menghubungkan aplikasi ke database MySQL.

## Fitur

- **Tambah Data**: Menambahkan data alat musik baru.
- **Lihat Data**: Menampilkan seluruh data alat musik dalam tabel.
- **Ubah Data**: Memperbarui informasi alat musik yang dipilih.
- **Hapus Data**: Menghapus data alat musik setelah konfirmasi.
- **Pilih Jenis Alat**: Petik, Gesek, Tiup, Pukul, Keyboard, dan Elektrik.
- **Pilih Kondisi**: Baik, Rusak Ringan, dan Rusak Berat.
- **Logging AOP**: Mencatat pemanggilan method pada service melalui Spring AOP.

## Teknologi yang Digunakan

| Teknologi | Kegunaan |
|---|---|
| Java 21 | Bahasa pemrograman |
| Java Swing | Membangun antarmuka desktop |
| MySQL | Database penyimpanan data |
| Hibernate ORM 6.4.4 | Pemetaan objek Java ke tabel database |
| Spring Context 6.1.4 | Dependency Injection dan pengelolaan bean |
| Spring AOP 6.1.4 | Logging pemanggilan method |
| Maven | Manajemen dependensi dan build project |

## Arsitektur Project

Project menggunakan pola **Model-View-Controller (MVC)** yang dipisahkan dengan lapisan DAO dan Service.

```text
DataMusicManagement/
├── src/
│   └── main/
│       ├── java/
│       │   ├── Main/
│       │   │   └── Main.java
│       │   ├── Model/
│       │   │   └── AlatMusik.java
│       │   ├── View/
│       │   │   └── ViewAlatMusik.java
│       │   ├── Controller/
│       │   │   └── ControllerAlatMusik.java
│       │   ├── dao/
│       │   │   └── AlatMusikDAO.java
│       │   ├── service/
│       │   │   └── AlatMusikService.java
│       │   ├── config/
│       │   │   └── HibernateUtil.java
│       │   └── aspect/
│       │       └── LoggingAspect.java
│       └── resources/
│           ├── applicationContext.xml
│           └── hibernate.cfg.xml
├── pom.xml
└── README.md
```

### Penjelasan Struktur

- **Model**: Menyimpan representasi data alat musik dan pemetaan entity ke tabel database.
- **View**: Menampilkan antarmuka aplikasi menggunakan Java Swing.
- **Controller**: Menghubungkan interaksi pengguna dengan service.
- **DAO (Data Access Object)**: Menangani operasi database menggunakan Hibernate.
- **Service**: Menjadi lapisan penghubung antara controller dan DAO.
- **Config**: Mengelola konfigurasi dan pembuatan Hibernate SessionFactory.
- **Aspect**: Menangani pencatatan log menggunakan Spring AOP.
- **Resources**: Menyimpan konfigurasi Spring dan Hibernate.

## Struktur Database

Nama database yang digunakan:

```sql
db_alat_musik
```

Buat database melalui MySQL:

```sql
CREATE DATABASE db_alat_musik;
```

Hibernate dikonfigurasi menggunakan `hibernate.hbm2ddl.auto=update`, sehingga tabel entity dapat dibuat atau diperbarui secara otomatis ketika aplikasi dijalankan.

### Tabel `tbl_alat_musik`

| Kolom | Tipe Data | Keterangan |
|---|---|---|
| idAlat | Integer | Primary Key, Auto Increment |
| namaAlat | VARCHAR(100) | Nama alat musik |
| jenisAlat | VARCHAR(50) | Jenis alat musik |
| kondisi | VARCHAR(30) | Kondisi alat musik |

## Persyaratan

Pastikan perangkat sudah memiliki:

- JDK 21 atau versi yang sesuai dengan konfigurasi project.
- MySQL Server.
- Apache Maven.
- IDE Java seperti IntelliJ IDEA, NetBeans, atau Eclipse.

## Cara Menjalankan Project

### 1. Clone Repository

```bash
git clone https://github.com/USERNAME/DataMusicManagement.git
```

Masuk ke direktori project:

```bash
cd DataMusicManagement
```

### 2. Siapkan Database

Jalankan MySQL, kemudian buat database:

```sql
CREATE DATABASE db_alat_musik;
```

### 3. Konfigurasi Koneksi Database

Buka file:

```text
src/main/resources/hibernate.cfg.xml
```

Sesuaikan konfigurasi koneksi MySQL dengan perangkat masing-masing:

```xml
<property name="hibernate.connection.url">jdbc:mysql://localhost:3306/db_alat_musik</property>
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password"></property>
```

Jika MySQL menggunakan password, isi bagian `hibernate.connection.password` sesuai konfigurasi lokal.

### 4. Build Project

Jalankan perintah berikut pada terminal:

```bash
mvn clean install
```

### 5. Jalankan Aplikasi

```bash
mvn exec:java
```

Aplikasi akan membuka jendela **Pendataan Alat Musik**.

## Alur Penggunaan

1. Jalankan aplikasi.
2. Masukkan nama alat musik.
3. Pilih jenis alat musik.
4. Pilih kondisi alat musik.
5. Klik **Simpan** untuk menambahkan data.
6. Pilih salah satu baris pada tabel untuk mengubah atau menghapus data.
7. Klik **Ubah** untuk memperbarui data atau **Hapus** untuk menghapusnya.

## Konfigurasi Maven

Dependensi utama project dikelola melalui file `pom.xml`, meliputi:

- MySQL Connector/J 8.3.0
- Hibernate Core 6.4.4.Final
- Spring Context 6.1.4
- Spring AOP 6.1.4

## Catatan

- Pastikan MySQL Server aktif sebelum menjalankan aplikasi.
- Pastikan nama database dan kredensial koneksi sudah sesuai.
- Tabel database dikelola melalui konfigurasi Hibernate.
- Konfigurasi koneksi database pada project ini menggunakan pengaturan lokal. Sesuaikan sebelum digunakan di perangkat lain.

## Author & Contributors

- **Feriyan Eka Nanda** ([@feriyanwyn](https://github.com/feriyanwyn)) — *Author*
- **Kimi Sholihudin Sha Jahan Bashori** ([@iiiikimii](https://github.com/iiiikimii)) — *Contributor (UI/UX Redesign & Documentation)*

Mahasiswa Teknik Informatika  
Universitas Gunadarma

---

Dibuat sebagai project aplikasi pendataan alat musik berbasis Java.
