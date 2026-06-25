package ch.axa.punchclock.controller;

import ch.axa.punchclock.entities.Entry;
import ch.axa.punchclock.repository.EntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    private EntryRepository entryRepository;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("entries", entryRepository.findAll());
        return "index";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("entry", new Entry());
        return "add";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute Entry entry) {
        entryRepository.save(entry);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        var entry = entryRepository.findById(id);
        if (entry.isPresent()) {
            model.addAttribute("entry", entry.get());
            return "edit";
        }
        return "redirect:/";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Entry entry) {
        entry.setId(id);
        entryRepository.save(entry);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        entryRepository.deleteById(id);
        return "redirect:/";
    }
}