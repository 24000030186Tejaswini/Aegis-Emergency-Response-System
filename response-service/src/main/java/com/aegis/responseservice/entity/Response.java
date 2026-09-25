package com.aegis.responseservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "responses")
public class Response {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long incidentId;
    private Long resourceId;
    private String responseTeam;
    private String status;

    public Response() {
    }

    public Response(Long id, Long incidentId, Long resourceId,
                    String responseTeam, String status) {
        this.id = id;
        this.incidentId = incidentId;
        this.resourceId = resourceId;
        this.responseTeam = responseTeam;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(Long incidentId) {
        this.incidentId = incidentId;
    }

    public Long getResourceId() {
        return resourceId;
    }

    public void setResourceId(Long resourceId) {
        this.resourceId = resourceId;
    }

    public String getResponseTeam() {
        return responseTeam;
    }

    public void setResponseTeam(String responseTeam) {
        this.responseTeam = responseTeam;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}