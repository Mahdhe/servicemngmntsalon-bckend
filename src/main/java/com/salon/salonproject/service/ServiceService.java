package com.salon.salonproject.service;

import com.salon.salonproject.model.Service;
import com.salon.salonproject.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@org.springframework.stereotype.Service
public class ServiceService {

    @Autowired
    private ServiceRepository repository;

    // 🔹 Get all services
    public List<Service> getAllServices() {
        return repository.findAll();
    }

    // 🔹 Add new service
    public Service addService(Service service) {
        return repository.save(service);
    }

    // 🔹 Update service
    public Service updateService(Service service) {
        return repository.save(service);
    }

    // 🔹 Delete service
    public void deleteService(int id) {
        repository.deleteById((long) id);
    }
}