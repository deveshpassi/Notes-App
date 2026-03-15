package com.dev.notes.controller;

import com.dev.notes.dto.NoteRequest;
import com.dev.notes.dto.NoteResponse;
import com.dev.notes.entity.Note;
import com.dev.notes.repository.NoteRepository;
import com.dev.notes.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

      private final NoteService noteService;

      @PostMapping
      public ResponseEntity<NoteResponse> createNote(@Valid @RequestBody NoteRequest noteRequest) {

            NoteResponse noteResponse = new NoteResponse();

            return ResponseEntity.status(HttpStatus.CREATED).body(noteResponse);
      }

      @GetMapping
      public ResponseEntity <List<NoteResponse>> getNote(){
            return ResponseEntity.ok(noteService.getAllNotes());
      }

      @GetMapping("/{id}")
      public ResponseEntity<NoteResponse> getNoteById(@PathVariable Long id){
            return ResponseEntity.ok(noteService.getNoteByID(id));
      }

      @PutMapping("/{id}")
      public ResponseEntity<NoteResponse> updateNote(@PathVariable Long id, @Valid @RequestBody NoteRequest noteRequest){
            return ResponseEntity.ok(noteService.updateNote(id, noteRequest));
      }

      @DeleteMapping("/{id}")
      public ResponseEntity<Void> deleteNote(@PathVariable Long id){
            noteService.deleteNote(id);
            return ResponseEntity.noContent().build();
      }
}
