package com.aegis.resource.controller;

import com.aegis.resource.entity.Resource;
import com.aegis.resource.repository.ResourceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ResourceControllerTest {

    private ResourceRepository repository;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        repository = mock(ResourceRepository.class);

        ResourceController controller = new ResourceController(repository);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();
    }

    @Test
    void shouldReturnAvailableResources() throws Exception {
        Resource resource = new Resource();
        resource.setAvailability("AVAILABLE");

        when(repository.findAll()).thenReturn(List.of(resource));

        mockMvc.perform(get("/resources/availability"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.availableCount").value(1))
                .andExpect(jsonPath("$.message")
                        .value("Emergency resources are available"));
    }

    @Test
    void shouldReturnAlertWhenNoResourcesAreAvailable() throws Exception {
        when(repository.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/resources/availability"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.availableCount").value(0))
                .andExpect(jsonPath("$.message")
                        .value("ALERT: No emergency resources are available"));
    }
}
