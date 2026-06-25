package ch.axa.punchclock.services;

import ch.axa.punchclock.entities.Entry;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class EntryServiceTest {

    @Autowired
    private EntryService entryService;

    @Test
    void testIfEntryCanBeSaved() {

        Entry entry = new Entry();
        entry.setCheckIn(LocalDateTime.now());
        entry.setDuration(120);

        Entry savedEntry = entryService.create(entry);

        assertNotNull(savedEntry.getId());
    }

    @Test
    void testIfEntryCanBeRead() {

        Entry entry = new Entry();
        entry.setCheckIn(LocalDateTime.now());
        entry.setDuration(120);

        Entry savedEntry = entryService.create(entry);

        Entry loadedEntry = entryService.read(savedEntry.getId());

        assertNotNull(loadedEntry);
        assertEquals(120, loadedEntry.getDuration());
    }

    @Test
    void testIfEntryCanBeUpdated() {

        Entry entry = new Entry();
        entry.setCheckIn(LocalDateTime.now());
        entry.setDuration(120);

        Entry savedEntry = entryService.create(entry);

        savedEntry.setDuration(240);
        entryService.update(savedEntry);

        Entry updatedEntry = entryService.read(savedEntry.getId());

        assertNotNull(updatedEntry);
        assertEquals(240, updatedEntry.getDuration());
    }

    @Test
    void testIfEntryCanBeDeleted() {

        Entry entry = new Entry();
        entry.setCheckIn(LocalDateTime.now());
        entry.setDuration(120);
        Entry savedEntry = entryService.create(entry);
        entryService.delete(savedEntry.getId());

        Entry deletedEntry = entryService.read(savedEntry.getId());
        assertNull(deletedEntry);
    }
}