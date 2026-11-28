
package com.aegis.resource.controller;

import com.aegis.resource.entity.Resource;
import com.aegis.resource.repository.ResourceRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/resources")
public class ResourceController {

    private final ResourceRepository repository;

    public ResourceController(ResourceRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Resource create(@Valid @RequestBody Resource resource) {
        return repository.save(resource);
    }

    @GetMapping
    public List<Resource> all() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Resource one(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Resource not found: " + id));
    }

    @PutMapping("/{id}")
    public Resource update(
            @PathVariable Long id,
            @Valid @RequestBody Resource input) {

        Resource resource = one(id);

        resource.setType(input.getType());
        resource.setAvailability(input.getAvailability());
        resource.setLocation(input.getLocation());

        return repository.save(resource);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }

    // EXTRA FEATURE: RESOURCE AVAILABILITY ALERT
    @GetMapping("/availability")
    public Map<String, Object> checkAvailability() {

        List<Resource> availableResources =
                repository.findAll()
                        .stream()
                        .filter(resource ->
                                "AVAILABLE".equalsIgnoreCase(
                                        resource.getAvailability()))
                        .toList();

        Map<String, Object> result = new HashMap<>();

        result.put("availableCount", availableResources.size());

        if (availableResources.isEmpty()) {
            result.put("message",
                    "ALERT: No emergency resources are available");
        } else {
            result.put("message",
                    "Emergency resources are available");
        }

        result.put("resources", availableResources);

        return result;
    }
}
