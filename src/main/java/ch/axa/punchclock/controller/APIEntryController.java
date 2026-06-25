package ch.axa.punchclock.controller;

import ch.axa.punchclock.entities.Entry;
import ch.axa.punchclock.repository.EntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/entry")
public class APIEntryController {

    @Autowired
    private EntryRepository personRepository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Entry create(@RequestBody @Valid Entry person) {
        return personRepository.save(person);
    }

    @GetMapping
    public Iterable<Entry> index() {
        return personRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Entry> read(@PathVariable Long id) {
        return ResponseEntity.of(personRepository.findById(id));
    }

    @PutMapping("/{id}")
    public Entry update(@PathVariable Long id, @RequestBody @Valid Entry person) {
        person.setId(id);
        return personRepository.save(person);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Entry> delete(@PathVariable Long id) {
        var person = personRepository.findById(id);
        if(person.isPresent()) {
            personRepository.delete(person.get());
            return new ResponseEntity<>(HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
