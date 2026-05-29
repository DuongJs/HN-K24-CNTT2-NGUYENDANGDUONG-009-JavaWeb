package com.example.demo.controller;


import com.example.demo.model.dto.request.requestDto;
import com.example.demo.model.dto.response.responseDto;
import com.example.demo.model.entity.patient;
import com.example.demo.service.patientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class patientController {
    private final patientService patientService;

    @GetMapping
    public ResponseEntity<responseDto<List<patient>>> getAll() {
        responseDto<List<patient>> body = patientService.getAll();
        return ResponseEntity.status(body.getHttpStatus()).body(body);
    }

    @PostMapping
    public ResponseEntity<responseDto<patient>> create(@Valid @RequestBody requestDto request) {
        responseDto<patient> body = patientService.create(request);
        return ResponseEntity.status(body.getHttpStatus()).body(body);
    }

    @PutMapping("/{id}")
    public ResponseEntity<responseDto<patient>> update(@PathVariable Long id, @Valid @RequestBody requestDto request) {
        responseDto<patient> body = patientService.update(id, request);
        return ResponseEntity.status(body.getHttpStatus()).body(body);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<responseDto<patient>> patch(@PathVariable Long id, @RequestBody requestDto request) {
        responseDto<patient> body = patientService.patch(id, request);
        return ResponseEntity.status(body.getHttpStatus()).body(body);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<responseDto<Void>> delete(@PathVariable Long id) {
        responseDto<Void> body = patientService.delete(id);
        return ResponseEntity.status(body.getHttpStatus()).body(body);
    }
}
