package service;

import Model.AlatMusik;
import dao.AlatMusikDAO;
import java.util.List;

/**
 * Lapisan Service untuk mengelola logika bisnis pendataan alat musik.
 * Menerima AlatMusikDAO melalui Spring Setter Injection.
 */
public class AlatMusikService {

    private AlatMusikDAO alatMusikDAO;

    // Constructor kosong wajib ada untuk inisialisasi bean Spring
    public AlatMusikService() {
    }

    // Setter untuk Dependency Injection via applicationContext.xml
    public void setAlatMusikDAO(AlatMusikDAO alatMusikDAO) {
        this.alatMusikDAO = alatMusikDAO;
    }

    public void simpan(AlatMusik alat) {
        alatMusikDAO.simpan(alat);
    }

    public List<AlatMusik> getAll() {
        return alatMusikDAO.getAll();
    }

    public void update(AlatMusik alat) {
        alatMusikDAO.update(alat);
    }

    public void hapus(int id) {
        alatMusikDAO.hapus(id);
    }
}
