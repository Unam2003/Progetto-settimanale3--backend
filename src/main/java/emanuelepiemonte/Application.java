package emanuelepiemonte;

import emanuelepiemonte.dao.CatalogoDAO;
import emanuelepiemonte.dao.PrestitoDAO;
import emanuelepiemonte.dao.UtenteDAO;
import emanuelepiemonte.entities.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Application {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("progetto_settimanale3");

    public static void main(String[] args) {
        EntityManager entityManager = emf.createEntityManager();
        CatalogoDAO cDao = new CatalogoDAO(entityManager);
        UtenteDAO uDAO = new UtenteDAO(entityManager);
        PrestitoDAO pDAO = new PrestitoDAO(entityManager);

        Libro harryPotter = new Libro("978-884-5325232", "Harry Potter e il calice di fuoco", LocalDate.of(2000, 8, 1), 256, "J.K. Rowling", Genere.FANTASY);
        Libro it = new Libro("978-888-7417561", "It", LocalDate.of(1986, 9, 15), 300, "Stephen King", Genere.HORROR);

        Rivista focus = new Rivista("4669-5461849", "Focus", LocalDate.of(2024, 11, 10), 32, Periodicità.SETTIMANALE);

        Utente utente1 = new Utente("Emanuele", "Piemonte", LocalDate.of(2003, 1, 21), 24663362);


//        cDao.save(harryPotter);
//        cDao.save(it);
//        cDao.save(focus);
//
//        uDAO.save(utente1);

//        Utente utente1FromDB = uDAO.findById("4709ae01-9033-4e26-a2ac-42d982b74e94");
//        Catalogo harryPotterFromDB = cDao.findLibroById("2ce66611-01ea-48f5-8862-ff55f6d95e32");
//        Prestito partecipazioneDB = new Prestito("libro", LocalDate.now(), LocalDate.now().plusDays(30), LocalDate.of(2026, 3, 31), utente1FromDB, harryPotterFromDB);
//
//        pDAO.save(partecipazioneDB);

        cDao.deleteElementByISBN("978-888-7417561");

        System.out.println(cDao.findByISBN("4669-5461849"));

        System.out.println(cDao.findByYear(LocalDate.of(1986, 9, 15)));

        System.out.println(cDao.findByAuthor("Stephen King"));

        entityManager.close();
        emf.close();
    }
}
