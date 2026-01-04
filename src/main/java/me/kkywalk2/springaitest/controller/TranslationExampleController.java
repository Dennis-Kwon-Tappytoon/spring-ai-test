package me.kkywalk2.springaitest.controller;

import me.kkywalk2.springaitest.dto.TranslationExampleRequest;
import me.kkywalk2.springaitest.dto.TranslationExampleResponse;
import me.kkywalk2.springaitest.service.TranslationExampleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/translation-examples")
public class TranslationExampleController {

    private final TranslationExampleService translationExampleService;

    public TranslationExampleController(TranslationExampleService translationExampleService) {
        this.translationExampleService = translationExampleService;
    }

    @PostMapping
    public ResponseEntity<TranslationExampleResponse> addExample(@RequestBody TranslationExampleRequest request) {
        if (request.getEnglish() == null || request.getEnglish().isBlank() ||
            request.getFrench() == null || request.getFrench().isBlank() ||
            request.getGerman() == null || request.getGerman().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        TranslationExampleResponse response = translationExampleService.addExample(request);
        return ResponseEntity.ok(response);
    }
}
