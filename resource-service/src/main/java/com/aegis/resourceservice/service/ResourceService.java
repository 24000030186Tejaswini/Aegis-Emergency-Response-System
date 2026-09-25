package com.aegis.resourceservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.aegis.resourceservice.entity.Resource;
import com.aegis.resourceservice.repository.ResourceRepository;

@Service
public class ResourceService {

    private final ResourceRepository resourceRepository;

    public ResourceService(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }

    public Resource createResource(Resource resource) {
        if (resource.getAvailability() == null || resource.getAvailability().isBlank()) {
            resource.setAvailability("AVAILABLE");
        }

        return resourceRepository.save(resource);
    }

    public List<Resource> getAllResources() {
        return resourceRepository.findAll();
    }

    public Resource getResourceById(Long id) {
        return resourceRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Resource not found with id: " + id));
    }

    public Resource updateResource(Long id, Resource updatedResource) {

        Resource existingResource = resourceRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Resource not found with id: " + id));

        existingResource.setName(updatedResource.getName());
        existingResource.setType(updatedResource.getType());
        existingResource.setLocation(updatedResource.getLocation());
        existingResource.setAvailability(updatedResource.getAvailability());

        return resourceRepository.save(existingResource);
    }

    public String deleteResource(Long id) {

        Resource existingResource = resourceRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Resource not found with id: " + id));

        resourceRepository.delete(existingResource);

        return "Resource deleted successfully";
    }
}