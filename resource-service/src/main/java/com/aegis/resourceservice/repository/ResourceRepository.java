package com.aegis.resourceservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aegis.resourceservice.entity.Resource;

public interface ResourceRepository extends JpaRepository<Resource, Long> {

}