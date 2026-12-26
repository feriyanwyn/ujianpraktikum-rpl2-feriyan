package dao;

import Model.AlatMusik;
import config.HibernateUtil;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 * Data Access Object (DAO) untuk operasi CRUD entitas AlatMusik menggunakan Hibernate.
 */
public class AlatMusikDAO {

    public void simpan(AlatMusik alat) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(alat);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            throw new RuntimeException("Gagal menyimpan data alat musik: " + e.getMessage(), e);
        }
    }

    public List<AlatMusik> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM AlatMusik", AlatMusik.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Gagal mengambil data alat musik: " + e.getMessage(), e);
        }
    }

    public void update(AlatMusik alat) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(alat);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            throw new RuntimeException("Gagal memperbarui data alat musik: " + e.getMessage(), e);
        }
    }

    public void hapus(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            AlatMusik alat = session.get(AlatMusik.class, id);
            if (alat != null) {
                session.remove(alat);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            throw new RuntimeException("Gagal menghapus data alat musik: " + e.getMessage(), e);
        }
    }
}
