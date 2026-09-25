package com.aegis.incidentservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aegis.incidentservice.entity.Incident;

public interface IncidentRepository extends JpaRepository<Incident, Long> {
}