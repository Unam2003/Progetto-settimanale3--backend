package emanuelepiemonte.entities;

import jakarta.persistence.Entity;

import java.time.LocalDate;

@Entity
public class Rivista extends Catalogo {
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
