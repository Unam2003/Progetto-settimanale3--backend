package emanuelepiemonte.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "catalogo")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_catalogo")
public abstract class Catalogo {
    @Id
    @GeneratedValue
    @Column(name = "catalogo_id")
    private UUID catalogoId;
    @Column(name = "codice_isbn", nullable = false)
    private String codiceISBN;
    @Column(nullable = false)
    private String titolo;
    @Column(name = "anno_pubblicazione", nullable = false)
    private LocalDate date;
    @Column(name = "numero_pagine")
    private int numeroPagine;

    protected Catalogo() {
    }

    public Catalogo(String codiceISBN, String titolo, LocalDate date, int numeroPagine) {
        this.codiceISBN = codiceISBN;
        this.titolo = titolo;
        this.date = date;
        this.numeroPagine = numeroPagine;
    }

    public UUID getCatalogo_id() {
        return catalogoId;
    }

    public String getCodiceISBN() {
        return codiceISBN;
    }

    public String getTitolo() {
        return titolo;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getNumeroPagine() {
        return numeroPagine;
    }

    @Override
    public String toString() {
        return "Catalogo{" +
                "catalogo_id=" + catalogoId +
                ", codiceISBN='" + codiceISBN + '\'' +
                ", titolo='" + titolo + '\'' +
                ", date=" + date +
                ", numeroPagine=" + numeroPagine +
                '}';
    }
}
