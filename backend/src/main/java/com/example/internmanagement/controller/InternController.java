package com.example.internmanagement.controller;

import com.example.internmanagement.dto.InternRequest;
import com.example.internmanagement.dto.InternResponse;
import com.example.internmanagement.service.InternService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interns")
public class InternController {

    private final InternService internService;

    public InternController(InternService internService) {
        this.internService = internService;
    }

    @PostMapping
    public ResponseEntity<InternResponse> addIntern(@Valid @RequestBody InternRequest request) {
        return new ResponseEntity<>(internService.addIntern(request), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<InternResponse>> getAllInterns() {
        return ResponseEntity.ok(internService.getAllInterns());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InternResponse> getInternById(@PathVariable Long id) {
        return ResponseEntity.ok(internService.getInternById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InternResponse> updateIntern(@PathVariable Long id, @Valid @RequestBody InternRequest request) {
        return ResponseEntity.ok(internService.updateIntern(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIntern(@PathVariable Long id) {
        internService.deleteIntern(id);
        return ResponseEntity.noContent().build();
    }
}
