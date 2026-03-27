package emanuelepiemonte.dao;

import emanuelepiemonte.entities.Catalogo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.UUID;

public class CatalogoDAO {
    private final EntityManager em;

    public CatalogoDAO(EntityManager em) {
        this.em = em;
    }

    public void save(Catalogo newCatalogo) {
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();
        em.persist(newCatalogo);
        transaction.commit();
        System.out.println("L'elemento del catalogo " + newCatalogo.getTitolo() + " è stato salvato correttamente!");
    }

    public Catalogo findById(String catalogoId) {
        Catalogo found = em.find(Catalogo.class, UUID.fromString(catalogoId));
        if (found == null) throw new Error(catalogoId);
        return found;
    }

}
