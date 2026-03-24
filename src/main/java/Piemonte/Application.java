package Piemonte;

import Piemonte.dao.EventDAO;
import Piemonte.entities.Event;
import Piemonte.entities.TipoEvento;
import Piemonte.exceptions.NotFoudException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Application {
    private static EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("u4w3d2");

    public static void main(String[] args) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EventDAO eventDAO = new EventDAO(entityManager);

        Event concerto = new Event("concerto Imagine Dragons", LocalDate.of(2027, 1, 21), "concerto", TipoEvento.PUBBLICO, 50000);
        Event visitaMedica = new Event("controllo medico generale", LocalDate.of(2026, 4, 1), "controllo e esami di vario tipo", TipoEvento.PRIVATO, 50000);

        eventDAO.save(concerto);
        eventDAO.save(visitaMedica);

        try {
            Event concertoFromDB = eventDAO.findById(1);
            System.out.println(concertoFromDB);
        } catch (NotFoudException ex) {
            System.out.println(ex.getMessage());
        }

        try {
            eventDAO.findByIdAndDelete(2);
        } catch (NotFoudException ex) {
            System.out.println(ex.getMessage());
        }


        entityManager.close();
        entityManagerFactory.close();
    }
}
