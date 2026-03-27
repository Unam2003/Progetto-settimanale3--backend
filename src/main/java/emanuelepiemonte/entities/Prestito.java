package emanuelepiemonte.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "prestiti")
public class Prestito {
    @Id
    @GeneratedValue
    @Column(name = "prestito_id")
    private UUID prestitoId;
    @Column(name = "elemento_prestrato")
    private String elementoPrestrato;
    @Column(name = "data_inizio_prestrito")
    private LocalDate dataInizioPrestito;
    @Column(name = "data_restituzione_prevista")
    private LocalDate dataRestituzionePrevista;
    @Column(name = "data_restituazione_effettiva")
    private LocalDate dataRestituazioneEffettiva;

    @ManyToOne
    @JoinColumn(name = "utente_id", nullable = false)
    private Utente utente;

    @ManyToOne
    @JoinColumn(name = "catalogo_id", nullable = false)
    private Catalogo catalogo;

    protected Prestito() {
    }

    public Prestito(String elementoPrestrato, LocalDate dataInizioPrestito, LocalDate dataRestituzionePrevista, LocalDate dataRestituazioneEffettiva, Utente utente, Catalogo catalogo) {
        this.elementoPrestrato = elementoPrestrato;
        this.dataInizioPrestito = dataInizioPrestito;
        this.dataRestituzionePrevista = dataInizioPrestito.plusDays(30);      // --> volevo fare così ma da errore -> dataInizioPrestito.plusDays(30);
        this.dataRestituazioneEffettiva = dataRestituazioneEffettiva;
        this.utente = utente;
        this.catalogo = catalogo;
    }


    public UUID getPrestitoId() {
        return prestitoId;
    }

    public String getElementoPrestrato() {
        return elementoPrestrato;
    }

    public LocalDate getDataInizioPrestito() {
        return dataInizioPrestito;
    }

    public LocalDate getDataRestituzionePrevista() {
        return dataRestituzionePrevista;
    }

    public LocalDate getDataRestituazioneEffettiva() {
        return dataRestituazioneEffettiva;
    }

    public Utente getUtente() {
        return utente;
    }

    public Catalogo getCatalogo() {
        return catalogo;
    }

    @Override
    public String toString() {
        return "Prestito{" +
                "prestitoId=" + prestitoId +
                ", elementoPrestrato='" + elementoPrestrato + '\'' +
                ", dataInizioPrestito=" + dataInizioPrestito +
                ", dataRestituzionePrevista=" + dataRestituzionePrevista +
                ", dataRestituazioneEffettiva=" + dataRestituazioneEffettiva +
                ", catalogo=" + catalogo +
                '}';
    }
}
