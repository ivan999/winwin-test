package com.example.auth_api.controller;

import com.example.auth_api.dto.ProcessDTO;
import com.example.auth_api.dto.ProcessingLogDTO;
import com.example.auth_api.service.ProcessService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/process")
public class ProcessController {

    private final ProcessService processService;

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ProcessingLogDTO process(@RequestBody ProcessDTO processDTO) {
        log.info("Process attempt: {}", processDTO);

        final ProcessingLogDTO result = processService.process(processDTO);

        log.info("Data was processed: {}", processDTO);

        return result;
    }

}
