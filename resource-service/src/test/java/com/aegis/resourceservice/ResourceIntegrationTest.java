package com.aegis.resource.controller;

import com.aegis.resource.entity.Resource;
import com.aegis.resource.repository.ResourceRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class ResourceIntegrationTest {

    @Autowired
    private ResourceRepository repository;

    @Test
    void shouldSaveAndRetrieveResourceFromDatabase() {

        Resource resource = new Resource();
        resource.setType("Integration Test Ambulance");
        resource.setAvailability("AVAILABLE");
        resource.setLocation("Integration Test Location");

        Resource savedResource = repository.save(resource);

        assertThat(savedResource.getType())
                .isEqualTo("Integration Test Ambulance");

        assertThat(repository.findAll())
                .anyMatch(item ->
                        "Integration Test Ambulance".equals(item.getType()));
    }
}
