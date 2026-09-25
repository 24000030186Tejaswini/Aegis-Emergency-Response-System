package com.aegis.incidentservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.aegis.incidentservice.entity.Incident;
import com.aegis.incidentservice.repository.IncidentRepository;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;

    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    // CREATE
    public Incident createIncident(Incident incident) {

        if (incident.getStatus() == null || incident.getStatus().isBlank()) {
            incident.setStatus("REPORTED");
        }

        return incidentRepository.save(incident);
    }

    // READ ALL
    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }

    // READ ONE
    public Incident getIncidentById(Long id) {

        return incidentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Incident not found with id: " + id));
    }

    // UPDATE
    public Incident updateIncident(Long id, Incident updatedIncident) {

        Incident existingIncident = incidentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Incident not found with id: " + id));

        existingIncident.setTitle(updatedIncident.getTitle());
        existingIncident.setDescription(updatedIncident.getDescription());
        existingIncident.setLocation(updatedIncident.getLocation());
        existingIncident.setPriority(updatedIncident.getPriority());
        existingIncident.setStatus(updatedIncident.getStatus());

        return incidentRepository.save(existingIncident);
    }

    // DELETE
    public String deleteIncident(Long id) {

        Incident existingIncident = incidentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Incident not found with id: " + id));

        incidentRepository.delete(existingIncident);

        return "Incident deleted successfully";
    }
}