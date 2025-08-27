package com.example.data_api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TransformController {

    private final String internalToken;

    public TransformController(
            @Value("${internal.token}")
            String internalToken
    ) {
        this.internalToken = internalToken;
    }

    @PostMapping("/api/transform")
    public ResponseEntity<?> transform(
            @RequestBody TransformDTO transformDTO,
            @RequestHeader("X-Internal-Token") String internalTokenHeader
    ) {
        final Map<String, String> result = Map.of(
                "result",
                transformDTO.getText() + " This is certainly transformed text"
        );
        return internalTokenHeader.equals(internalToken)
                ? new ResponseEntity<>(result, HttpStatus.OK)
                : new ResponseEntity<>("Forbidden", HttpStatus.FORBIDDEN);
    }

}
