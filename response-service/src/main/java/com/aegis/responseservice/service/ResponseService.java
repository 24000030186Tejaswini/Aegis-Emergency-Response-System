package com.aegis.responseservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.aegis.responseservice.client.IncidentClient;
import com.aegis.responseservice.client.ResourceClient;
import com.aegis.responseservice.entity.Response;
import com.aegis.responseservice.repository.ResponseRepository;

@Service
public class ResponseService {

    private final ResponseRepository responseRepository;
    private final IncidentClient incidentClient;
    private final ResourceClient resourceClient;

    public ResponseService(
            ResponseRepository responseRepository,
            IncidentClient incidentClient,
            ResourceClient resourceClient) {

        this.responseRepository = responseRepository;
        this.incidentClient = incidentClient;
        this.resourceClient = resourceClient;
    }

    public Response createResponse(Response response) {

        // Check whether the incident exists
        incidentClient.getIncidentById(response.getIncidentId());

        // Check whether the resource exists
        resourceClient.getResourceById(response.getResourceId());

        // Set default status
        if (response.getStatus() == null || response.getStatus().isBlank()) {
            response.setStatus("DISPATCHED");
        }

        return responseRepository.save(response);
    }

    public List<Response> getAllResponses() {
        return responseRepository.findAll();
    }

    public Response getResponseById(Long id) {
        return responseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Response not found with id: " + id));
    }

    public Response updateResponse(Long id, Response updatedResponse) {

        // Check whether the new incident exists
        incidentClient.getIncidentById(updatedResponse.getIncidentId());

        // Check whether the new resource exists
        resourceClient.getResourceById(updatedResponse.getResourceId());

        Response existingResponse = responseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Response not found with id: " + id));

        existingResponse.setIncidentId(updatedResponse.getIncidentId());
        existingResponse.setResourceId(updatedResponse.getResourceId());
        existingResponse.setResponseTeam(updatedResponse.getResponseTeam());
        existingResponse.setStatus(updatedResponse.getStatus());

        return responseRepository.save(existingResponse);
    }

    public String deleteResponse(Long id) {

        Response existingResponse = responseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Response not found with id: " + id));

        responseRepository.delete(existingResponse);

        return "Response deleted successfully";
    }
}