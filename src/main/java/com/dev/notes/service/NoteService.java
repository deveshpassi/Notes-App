package com.dev.notes.service;

import com.dev.notes.dto.NoteRequest;
import com.dev.notes.dto.NoteResponse;
import com.dev.notes.entity.Note;
import com.dev.notes.exception.NoteNotFoundException;
import com.dev.notes.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoteService {

      private final NoteRepository noteRepository;

      public NoteResponse createNote(NoteRequest noteRequest) {
            Note note = Note.builder().title(noteRequest.getTitle()).content(noteRequest.getContent()).build();

            Note saved = noteRepository.save(note);
            return toResponse(saved);
      }

      public List<NoteResponse> getAllNotes() {
            return noteRepository.findAll()
                      .stream()
                      .map(this::toResponse)
                      .collect(Collectors.toList());
      }

      public NoteResponse getNoteByID(Long id) {
            Note note = noteRepository.findById(id).orElseThrow(()-> new NoteNotFoundException(id));

            return toResponse(note);
      }

      public NoteResponse updateNote(Long id, NoteRequest noteRequest) {
            Note note = noteRepository.findById(id).orElseThrow(()-> new NoteNotFoundException(id));

            note.setTitle(noteRequest.getTitle());
            note.setContent(noteRequest.getContent());

            Note updated = noteRepository.save(note);
            return toResponse(updated);
      }

      public void deleteNote(Long id) {
            if(!noteRepository.existsById(id)) {
                  throw new NoteNotFoundException(id);
            }
            noteRepository.deleteById(id);

      }

      private NoteResponse toResponse(Note note) {
            return NoteResponse.builder()
                      .id(note.getId())
                      .title(note.getTitle())
                      .content(note.getContent())
                      .created(note.getCreatedAt())
                      .updated(note.getUpdatedAt())
                      .build();
      }
}
