package com.example.auth_api.mapper;

import com.example.auth_api.dto.ProcessingLogDTO;
import com.example.auth_api.model.ProcessingLog;
import org.springframework.stereotype.Component;

@Component
public class ProcessingLogMapper {

    public ProcessingLogDTO toProcessingLogDTO(ProcessingLog log) {
        return new ProcessingLogDTO(
                log.getId(),
                log.getUser().getId(),
                log.getInputText(),
                log.getOutputText(),
                log.getCreatedAt()
        );
    }

}
