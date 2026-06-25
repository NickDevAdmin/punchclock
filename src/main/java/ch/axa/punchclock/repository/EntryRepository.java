package ch.axa.punchclock.repository;

import org.springframework.data.repository.CrudRepository;

import ch.axa.punchclock.entities.Entry;

public interface EntryRepository extends CrudRepository<Entry, Long> {

}