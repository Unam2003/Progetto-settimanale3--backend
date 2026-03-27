package emanuelepiemonte.dao;

import emanuelepiemonte.entities.Prestito;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.UUID;

public class PrestitoDAO {
    private final EntityManager em;

    public PrestitoDAO(EntityManager em) {
        this.em = em;
    }

    public void save(Prestito newPrestito) {
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();
        em.persist(newPrestito);
        transaction.commit();
        System.out.println("Il prestito " + newPrestito.getPrestitoId() + " è stato salvato correttamente!");
    }

    public Prestito findById(String prestitoId) {
        Prestito found = em.find(Prestito.class, UUID.fromString(prestitoId));
        if (found == null) throw new Error(prestitoId);
        return found;
    }
}

