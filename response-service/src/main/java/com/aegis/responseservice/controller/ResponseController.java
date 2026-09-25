package com.aegis.responseservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aegis.responseservice.entity.Response;
import com.aegis.responseservice.service.ResponseService;

@RestController
@RequestMapping("/responses")
public class ResponseController {

    private final ResponseService responseService;

    public ResponseController(ResponseService responseService) {
        this.responseService = responseService;
    }

    @PostMapping
    public ResponseEntity<Response> createResponse(
            @RequestBody Response response) {

        return ResponseEntity.ok(
                responseService.createResponse(response));
    }

    @GetMapping
    public ResponseEntity<List<Response>> getAllResponses() {

        return ResponseEntity.ok(
                responseService.getAllResponses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response> getResponseById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                responseService.getResponseById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response> updateResponse(
            @PathVariable Long id,
            @RequestBody Response response) {

        return ResponseEntity.ok(
                responseService.updateResponse(id, response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteResponse(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                responseService.deleteResponse(id));
    }
}