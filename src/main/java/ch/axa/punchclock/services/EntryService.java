package ch.axa.punchclock.services;

import ch.axa.punchclock.entities.Entry;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

public class EntryService {

    @PersistenceContext
    private EntityManager em;

    public void create(Entry entry) {
        this.em.persist(entry);
    }

    public Entry read(int id) {
        return this.em.find(Entry.class, id);
    }

    public List<Entry> readAll() {
        return this.em.createQuery("SELECT e FROM Entry e", Entry.class)
                .getResultList();
    }

    public void update(Entry entry) {
        this.em.merge(entry);
    }

    public void delete(Entry entry) {
        this.em.remove(entry);
    }
}
