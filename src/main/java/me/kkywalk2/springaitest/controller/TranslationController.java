package me.kkywalk2.springaitest.controller;

import me.kkywalk2.springaitest.dto.TranslationRequest;
import me.kkywalk2.springaitest.dto.TranslationResponse;
import me.kkywalk2.springaitest.service.TranslationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/translations")
public class TranslationController {

    private final TranslationService translationService;

    public TranslationController(TranslationService translationService) {
        this.translationService = translationService;
    }

    @PostMapping
    public ResponseEntity<TranslationResponse> translate(@RequestBody TranslationRequest request) {
        if (request.getText() == null || request.getText().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        TranslationResponse response = translationService.translate(request);
        return ResponseEntity.ok(response);
    }
}
