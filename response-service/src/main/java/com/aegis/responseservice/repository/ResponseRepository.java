package com.aegis.responseservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aegis.responseservice.entity.Response;

public interface ResponseRepository extends JpaRepository<Response, Long> {

}