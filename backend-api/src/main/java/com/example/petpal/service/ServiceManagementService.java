package com.example.petpal.service;

import com.example.petpal.model.ServiceEntity;
import com.example.petpal.repository.ServiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceManagementService {

    private final ServiceRepository serviceRepository;

    ServiceManagementService(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public List<ServiceEntity> listForProvider(Long providerId) {
        return serviceRepository.findAllByProviderId(providerId);
    }

    public ServiceEntity createService(ServiceEntity serviceEntity) {
        return serviceRepository.save(serviceEntity);
    }
}
