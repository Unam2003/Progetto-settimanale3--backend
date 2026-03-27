package emanuelepiemonte.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.LocalDate;

@Entity
public class Libro extends Catalogo {
    private String autore;
    @Enumerated(EnumType.STRING)
    // --> ovviamente devo convertirla a stringa perché di default gli enum vengono letti come numeri
    private Genere genere; // --> ho preferito fare un enum per genere (l'ho reputo più pulito e sensato)

    protected Libro() {
    }

    public Libro(String codiceISBN, String titolo, LocalDate date, int numeroPagine, String autore, Genere genere) {
        super(codiceISBN, titolo, date, numeroPagine);
        this.autore = autore;
        this.genere = genere;
    }

    public String getAutore() {
        return autore;
    }

    public Genere getGenere() {
        return genere;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "autore='" + autore + '\'' +
                ", genere=" + genere +
                '}';
    }
}
