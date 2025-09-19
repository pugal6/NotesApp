package com.example.NotesApp.repo;

import model.Notes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class NotesRepo {

    @Autowired
    private JdbcTemplate jdbc;
    public void addNote(Notes note) {
        String sql = "insert into notes (noteId, note) values(?,?)";
        int rows = jdbc.update(sql,note.getNoteId(),note.getNote());
        System.out.println("rows affected: " + rows);
    }

    public void updateNote(Notes note) {
        String sql = "UPDATE notes SET note = ? WHERE noteId = ?";
        jdbc.update(sql,note.getNote(),note.getNoteId());
    }

    public List<Notes> getNotes() {
        String sql = "SELECT * FROM notes ORDER BY noteId";
        RowMapper<Notes> mapper = new RowMapper<Notes>() {
            @Override
            public Notes mapRow(ResultSet rs, int rowNum) throws SQLException {
                Notes note = new Notes();
                note.setNoteId(rs.getInt("noteid"));
                note.setNote(rs.getString("note"));
                return note;
            }
        };
        return jdbc.query(sql,mapper);
    }

    public Notes getNoteById(int id) {
        List<Notes> notes = getNotes();
        for(Notes note : notes) {
            if(note.getNoteId() == id) {
                return note;
            }
        }
        return null;
     }

    public void deleteNote(int noteId) {
        String sql = "DELETE FROM notes WHERE noteId = ?";
        List<Notes> notes = getNotes();
        for(Notes note : notes) {
            if(note.getNoteId() == noteId) {
                jdbc.update(sql,noteId);
            }
        }
    }
}
