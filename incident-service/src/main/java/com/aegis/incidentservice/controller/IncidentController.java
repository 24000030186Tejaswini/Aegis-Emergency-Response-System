package com.aegis.incidentservice.controller;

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

import com.aegis.incidentservice.entity.Incident;
import com.aegis.incidentservice.service.IncidentService;

@RestController
@RequestMapping("/incidents")
public class IncidentController {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    // POST - Create Incident
    @PostMapping
    public ResponseEntity<Incident> createIncident(
            @RequestBody Incident incident) {

        return ResponseEntity.ok(
                incidentService.createIncident(incident)
        );
    }

    // GET - Get All Incidents
    @GetMapping
    public ResponseEntity<List<Incident>> getAllIncidents() {

        return ResponseEntity.ok(
                incidentService.getAllIncidents()
        );
    }

    // GET - Get Incident By ID
    @GetMapping("/{id}")
    public ResponseEntity<Incident> getIncidentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                incidentService.getIncidentById(id)
        );
    }

    // PUT - Update Incident
    @PutMapping("/{id}")
    public ResponseEntity<Incident> updateIncident(
            @PathVariable Long id,
            @RequestBody Incident incident) {

        return ResponseEntity.ok(
                incidentService.updateIncident(id, incident)
        );
    }

    // DELETE - Delete Incident
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteIncident(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                incidentService.deleteIncident(id)
        );
    }
}