package emanuelepiemonte.dao;

import emanuelepiemonte.entities.Catalogo;
import emanuelepiemonte.entities.Libro;
import emanuelepiemonte.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

import java.time.LocalDate;
import java.util.UUID;

public class CatalogoDAO {
    private final EntityManager em;

    public CatalogoDAO(EntityManager em) {
        this.em = em;
    }

    // 1) aggiunta elemento
    public void save(Catalogo newCatalogo) {
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();
        em.persist(newCatalogo);
        transaction.commit();
        System.out.println("L'elemento del catalogo " + newCatalogo.getTitolo() + " è stato salvato correttamente!");
    }

    public Catalogo findById(String catalogoId) {
        Catalogo found = em.find(Catalogo.class, UUID.fromString(catalogoId));
        if (found == null) throw new NotFoundException(catalogoId);
        return found;
    }

    public Libro findLibroById(String libroId) {
        Libro found = em.find(Libro.class, UUID.fromString(libroId));
        if (found == null) throw new NotFoundException(libroId);
        return found;
    }

    // 2) rimozione di un elemento del catalogo dato un codice ISBN
    public void deleteElementByISBN(String isbn) {
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();
        Query query = em.createQuery("DELETE FROM Catalogo WHERE codiceISBN = :isbn");
        query.setParameter("isbn", isbn);
        query.executeUpdate();
        transaction.commit();
        System.out.println("Elemento cancellato con successo!");
    }

    // 3) ricerca per ISBN
    public Catalogo findByISBN(String isbn) {
        TypedQuery<Catalogo> query = em.createQuery("SELECT c FROM Catalogo c WHERE c.codiceISBN = :isbn", Catalogo.class);
        query.setParameter("isbn", isbn);
        return query.getSingleResult();
    }

    // 4) ricerca per anno pubblicazione
    public Catalogo findByYear(LocalDate year) {
        TypedQuery<Catalogo> query = em.createQuery("SELECT c FROM Catalogo c WHERE c.date = :year", Catalogo.class);
        query.setParameter("year", year);
        return query.getSingleResult();
    }


    // 5) ricerca per autore
    public Catalogo findByAuthor(String author) {
        TypedQuery<Libro> query = (TypedQuery<Libro>) em.createQuery("SELECT c FROM Libro c WHERE c.autore = :author", Libro.class);
        query.setParameter("author", author);
        return query.getSingleResult();
    }

}
