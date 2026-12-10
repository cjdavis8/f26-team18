package com.example.petpal.repository;

import com.example.petpal.model.ServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {
    List<ServiceEntity> findAllByProviderId(Long providerId);
}
