package com.example.NotesApp.service;

import com.example.NotesApp.repo.NotesRepo;
import model.Notes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotesService {

    @Autowired
    private NotesRepo repo;

    public void addNote(Notes note) {
        repo.addNote(note);
    }

    public void updateNote(Notes note) {
        repo.updateNote(note);
    }

    public List<Notes> getNotes() {
        return repo.getNotes();
    }

    public Notes getNoteById(int id) {
        return repo.getNoteById(id);
    }
    public void deleteNote(int noteId) {
        repo.deleteNote(noteId);
    }
}
