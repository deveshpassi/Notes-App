package com.dev.notes.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "notes")
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Note {

      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long id;

      @Column(nullable = false)
      private String title;

      @Column(columnDefinition = "TEXT")
      private String content;

      @CreationTimestamp
      @Column(name = "created_at", nullable = false, updatable = false)
      private LocalDateTime createdAt;

      @UpdateTimestamp
      @Column(name = "updated_at", nullable = false)
      private LocalDateTime updatedAt;
}
