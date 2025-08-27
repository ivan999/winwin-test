package com.example.auth_api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "processing_log")
public class ProcessingLog {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "processing_log_seq")
    @SequenceGenerator(name = "processing_log_seq", sequenceName = "processing_log_seq", allocationSize = 1)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String inputText;

    @Column(nullable = false)
    private String outputText;

    @Column(nullable = false)
    private LocalDateTime createdAt;

}
