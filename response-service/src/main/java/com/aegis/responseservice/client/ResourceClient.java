package com.aegis.responseservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.aegis.responseservice.dto.ResourceDTO;

@FeignClient(name = "resource-service")
public interface ResourceClient {

    @GetMapping("/resources/{id}")
    ResourceDTO getResourceById(@PathVariable("id") Long id);
}