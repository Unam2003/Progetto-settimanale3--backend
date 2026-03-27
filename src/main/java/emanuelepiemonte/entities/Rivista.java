package emanuelepiemonte.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.LocalDate;

@Entity
public class Rivista extends Catalogo {
    @Enumerated(EnumType.STRING)
    // --> ovviamente devo convertirla a stringa perché di default gli enum vengono letti come numeri
    private Periodicità periodicità;

    protected Rivista() {

    }

    public Rivista(String codiceISBN, String titolo, LocalDate date, int numeroPagine, Periodicità periodicità) {
        super(codiceISBN, titolo, date, numeroPagine);
        this.periodicità = periodicità;
    }

    public Periodicità getPeriodicità() {
        return periodicità;
    }

    @Override
    public String toString() {
        return "Rivista{" +
                "periodicità=" + periodicità +
                '}';
    }
}
