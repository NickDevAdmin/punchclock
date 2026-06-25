package ch.axa.punchclock.services;

import ch.axa.punchclock.entities.Entry;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntryService {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public Entry create(Entry entry) {
        em.persist(entry);
        return entry;
    }

    public Entry read(long id) {
        return em.find(Entry.class, id);
    }

    public List<Entry> readAll() {
        return em.createQuery("SELECT e FROM Entry e", Entry.class)
                .getResultList();
    }

    public void update(Entry entry) {
        em.merge(entry);
    }

    @Transactional
    public void delete(long id) {
        Entry entry = em.find(Entry.class, id);
        if (entry != null) {
            em.remove(entry);
        }
    }
}