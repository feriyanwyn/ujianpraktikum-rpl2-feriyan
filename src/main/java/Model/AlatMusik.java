package Model;

import jakarta.persistence.*;

/**
 * Entity JPA yang merepresentasikan tabel tbl_alat_musik di database.
 */
@Entity
@Table(name = "tbl_alat_musik")
public class AlatMusik {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idAlat;

    @Column(name = "namaAlat", nullable = false, length = 100)
    private String namaAlat;

    // Jenis alat: Petik, Gesek, Tiup, Pukul, Keyboard, Elektrik
    @Column(name = "jenisAlat", nullable = false, length = 50)
    private String jenisAlat;

    // Kondisi alat: Baik, Rusak Ringan, Rusak Berat
    @Column(name = "kondisi", nullable = false, length = 30)
    private String kondisi;

    public AlatMusik() {
    }

    public AlatMusik(String namaAlat, String jenisAlat, String kondisi) {
        this.namaAlat = namaAlat;
        this.jenisAlat = jenisAlat;
        this.kondisi = kondisi;
    }

    public int getIdAlat() {
        return idAlat;
    }

    public void setIdAlat(int idAlat) {
        this.idAlat = idAlat;
    }

    public String getNamaAlat() {
        return namaAlat;
    }

    public void setNamaAlat(String namaAlat) {
        this.namaAlat = namaAlat;
    }

    public String getJenisAlat() {
        return jenisAlat;
    }

    public void setJenisAlat(String jenisAlat) {
        this.jenisAlat = jenisAlat;
    }

    public String getKondisi() {
        return kondisi;
    }

    public void setKondisi(String kondisi) {
        this.kondisi = kondisi;
    }
}
