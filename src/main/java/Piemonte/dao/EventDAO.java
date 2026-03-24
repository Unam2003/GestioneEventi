package Piemonte.dao;

import Piemonte.entities.Event;
import Piemonte.exceptions.NotFoudException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class EventDAO {
    private final EntityManager entityManager;

    public EventDAO(EntityManager entityManager) {
        this.entityManager = entityManager;

    }

    public void save(Event newEvent) {
        // 1. Chiediamo all'Entity Manager di creare una nuova transazione
        EntityTransaction transaction = this.entityManager.getTransaction();

        // 2. Facciamo partire la transazione
        transaction.begin();

        // 3. Aggiungiamo newStudent (oggetto NON MANAGED) al PersistenceContext, facendolo quindi diventare MANAGED (cioè monitorato dall'EntityManager). Non sarà ancora parte del DB però
        entityManager.persist(newEvent); // --> lo rende MANAGED

        // 4. Per far sì che l'oggetto managed diventi una nuova riga della tabella dobbiamo fare il commit della transazione
        transaction.commit();

        // 5. Log di avvenuto salvataggio
        System.out.println("L'evento " + newEvent.getTitolo() + " è stato salvato con successo!");

    }

    public Event findById(long eventId) {
        Event found = entityManager.find(Event.class, eventId);
        if (found == null) throw new NotFoudException(eventId);
        return found;
    }

    public void findByIdAndDelete(long eventId) {

        // 1. Cerco l'evento tramite id
        Event found = this.findById(eventId);

        // 2. Chiediamo all'Entity Manager di creare una nuova transazione
        EntityTransaction transaction = this.entityManager.getTransaction();

        // 3. Facciamo partire la transazione
        transaction.begin();

        // 4. Rimuoviamo l'utente trovato dal PersistenceContext tramite metodo .remove() dell'EntityManager. Non sarà ancora parte del DB però
        entityManager.remove(found);

        // 5. Per far sì che l'oggetto diventi effettivamente cancellato dalla tabella dobbiamo fare il commit della transazione
        transaction.commit();

        // 6. Log di avvenuto cancellazione
        System.out.println("L'evento " + found.getId() + " è stato eliminato con successo!");

    }

}
