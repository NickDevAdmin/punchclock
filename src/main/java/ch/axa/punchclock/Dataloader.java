package ch.axa.punchclock;

import ch.axa.punchclock.entities.*;
import ch.axa.punchclock.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class Dataloader implements ApplicationRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private TagRepository tagRepository;

    @Autowired
    private EntryRepository entryRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {

        // Users
        var user1 = new User();
        user1.setFirstName("Max");
        user1.setLastName("Mustermann");
        user1.setEmail("max.mustermann@axa.ch");
        userRepository.save(user1);

        var user2 = new User();
        user2.setFirstName("Anna");
        user2.setLastName("Muster");
        user2.setEmail("anna.muster@axa.ch");
        userRepository.save(user2);

        var user3 = new User();
        user3.setFirstName("Peter");
        user3.setLastName("Schmidt");
        user3.setEmail("peter.schmidt@axa.ch");
        userRepository.save(user3);

        var user4 = new User();
        user4.setFirstName("Laura");
        user4.setLastName("Meier");
        user4.setEmail("laura.meier@axa.ch");
        userRepository.save(user4);

        var user5 = new User();
        user5.setFirstName("Jonas");
        user5.setLastName("Weber");
        user5.setEmail("jonas.weber@axa.ch");
        userRepository.save(user5);

        var user6 = new User();
        user6.setFirstName("Rouven");
        user6.setLastName("Bindööörrs");
        user6.setEmail("rouven.bindör@hacker.ch");
        userRepository.save(user6);

        // Categories
        var cat1 = new Category();
        cat1.setName("Entwicklung");
        categoryRepository.save(cat1);

        var cat2 = new Category();
        cat2.setName("Meeting");
        categoryRepository.save(cat2);

        var cat3 = new Category();
        cat3.setName("Support");
        categoryRepository.save(cat3);

        var cat4 = new Category();
        cat4.setName("Design");
        categoryRepository.save(cat4);

        var cat5 = new Category();
        cat5.setName("Testing");
        categoryRepository.save(cat5);

        // Tags
        var tag1 = new Tag();
        tag1.setName("Wichtig");
        tagRepository.save(tag1);

        var tag2 = new Tag();
        tag2.setName("Dringend");
        tagRepository.save(tag2);

        var tag3 = new Tag();
        tag3.setName("Intern");
        tagRepository.save(tag3);

        var tag4 = new Tag();
        tag4.setName("Extern");
        tagRepository.save(tag4);

        var tag5 = new Tag();
        tag5.setName("Rückfrage");
        tagRepository.save(tag5);

        var tag6 = new Tag();
        tag6.setName("Wollen");
        tagRepository.save(tag6);

        // Entries
        var entry1 = new Entry();
        entry1.setCheckIn(LocalDateTime.of(2026, 6, 24, 8, 0));
        entry1.setDuration(120);
        entry1.setUser(user1);
        entry1.setCategory(cat1);
        entry1.setTags(List.of(tag1));
        entryRepository.save(entry1);

        var entry2 = new Entry();
        entry2.setCheckIn(LocalDateTime.of(2026, 6, 24, 10, 0));
        entry2.setDuration(60);
        entry2.setUser(user2);
        entry2.setCategory(cat2);
        entry2.setTags(List.of(tag1, tag2));
        entryRepository.save(entry2);
    }
}