package ch.axa.punchclock.repository;

import ch.axa.punchclock.entities.Tag;
import org.springframework.data.repository.CrudRepository;

public interface TagRepository extends CrudRepository<Tag, Long> {
}