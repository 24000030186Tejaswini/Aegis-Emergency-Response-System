package com.aegis.responseservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.aegis.responseservice.dto.IncidentDTO;

@FeignClient(name = "incident-service")
public interface IncidentClient {

    @GetMapping("/incidents/{id}")
    IncidentDTO getIncidentById(@PathVariable("id") Long id);
}