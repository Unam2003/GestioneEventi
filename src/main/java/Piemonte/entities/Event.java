package Piemonte.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "events") // --> personalizzazione nome tabella <--
public class Event {
    @Id // --> OBBLIGATORIO
    @GeneratedValue(strategy = GenerationType.IDENTITY) // -->  questa è una BEST PRACTICE
    @Column(name = "event_id")
    private long id;

    @Column(name = "title", length = 30)
    private String titolo;
    @Column(name = "event_date")
    private LocalDate dataEvento;
    @Column(name = "description", nullable = false)
    private String descrizione;
    @Enumerated(EnumType.STRING) // --> di default gli ENUM sono numeri. Questa annotazione serve per convertire
    @Column(name = "event_type")
    private TipoEvento eventType;
    @Column(name = "max_num_part")
    private int numeroMassimoPartecipanti;


    public Event() {
    } // -----> OBBLIGATORIO!!! SERVE A JPA!! <-----


    public Event(String titolo, LocalDate dataEvento, String descrizione, TipoEvento type, int numeroMassimoPartecipanti) {
        this.titolo = titolo;
        this.dataEvento = dataEvento;
        this.descrizione = descrizione;
        this.eventType = type;
        this.numeroMassimoPartecipanti = numeroMassimoPartecipanti;
    }

    public long getId() {
        return id;
    }

    public String getTitolo() {
        return titolo;
    }

    public LocalDate getDataEvento() {
        return dataEvento;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public TipoEvento getEventType() {
        return eventType;
    }

    public int getNumeroMassimoPartecipanti() {
        return numeroMassimoPartecipanti;
    }

    @Override
    public String toString() {
        return "Event{" +
                "id=" + id +
                ", titolo='" + titolo + '\'' +
                ", dataEvento=" + dataEvento +
                ", descrizione='" + descrizione + '\'' +
                ", eventType=" + eventType +
                ", numeroMassimoPartecipanti=" + numeroMassimoPartecipanti +
                '}';
    }
}
