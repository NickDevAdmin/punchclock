package ch.axa.punchclock.repository;

import ch.axa.punchclock.entities.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {
}