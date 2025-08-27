package com.example.auth_api.service;

import com.example.auth_api.dto.ProcessDTO;
import com.example.auth_api.dto.ProcessingLogDTO;
import com.example.auth_api.exception.SecurityPrincipalClassException;
import com.example.auth_api.exception.UserNotFoundException;
import com.example.auth_api.mapper.ProcessingLogMapper;
import com.example.auth_api.model.ProcessingLog;
import com.example.auth_api.model.User;
import com.example.auth_api.repository.ProcessingLogRepository;
import com.example.auth_api.repository.UserRepository;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProcessService {

    private final WebClient webClient;

    private final UserRepository userRepository;

    private final ProcessingLogMapper processingLogMapper;

    private final ProcessingLogRepository processingLogRepository;

    public ProcessingLogDTO process(ProcessDTO processDTO) {
        final Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (!(principal instanceof String email)) {
            throw new SecurityPrincipalClassException("Principal class unsupported");
        }

        final User user = userRepository.findUserByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User is not found"));

        final String output = transformRequest(processDTO);

        final ProcessingLog processingLog = new ProcessingLog(
                null, user, processDTO.getText(), output, LocalDateTime.now()
        );

        final ProcessingLogDTO result = processingLogMapper.toProcessingLogDTO(
                processingLogRepository.save(processingLog)
        );

        log.debug("Processing log was saved: {}", result);

        return result;
    }

    private String transformRequest(ProcessDTO processDTO) {
        return webClient.post()
                .uri("/api/transform")
                .bodyValue(processDTO)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .map(json -> json.get("result").asText())
                .block();
    }

}
