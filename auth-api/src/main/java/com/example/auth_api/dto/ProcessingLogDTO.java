package com.example.auth_api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProcessingLogDTO {

    private Long id;

    private Long userId;

    private String inputText;

    private String outputText;

    private LocalDateTime createdAt;

}
