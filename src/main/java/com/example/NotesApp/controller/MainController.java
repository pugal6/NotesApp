package com.example.NotesApp.controller;

import com.example.NotesApp.service.NotesService;
import model.Notes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class MainController {

    @Autowired
    private NotesService service;

    @GetMapping({"/","/home"})
    public String home() {
        return "home";
    }

    @GetMapping("/addNote")
    public String addNotes() {
        return "addNote";
    }

    @PostMapping("/addNote")
    public String addNotes(Model model, Notes note) {
        service.addNote(note);
        model.addAttribute("message","added");
        return "success";
    }

    @GetMapping("/notes")
    public String getNotes(Model model) {
        List<Notes> notes = service.getNotes();
        model.addAttribute("notes", notes);
        return "notes";
    }

    @GetMapping("/updateNote/{id}")
    public String updateNote(@PathVariable int id, Model model) {
        Notes note = service.getNoteById(id);
        model.addAttribute("note", note);
        return "updateNote";
    }

    @PostMapping("/updateNote/{id}")
    public String updateNote(@PathVariable int id, Model model,  Notes note) {
        note.setNoteId(id);
        service.updateNote(note);
        model.addAttribute("message","updated");
        return "success";
    }

    @PostMapping("/deleteNote/{id}")
    public String deleteNote(Model model, @PathVariable int id) {
        service.deleteNote(id);
        model.addAttribute("message","deleted");
        return "success";
    }
}
