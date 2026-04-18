package com.salon.salonproject.controller;

import com.salon.salonproject.model.Service;
import com.salon.salonproject.service.ServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/services") // ← add /api
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class ServiceController {

    @Autowired
    private ServiceService service;

    // 🔹 GET all services
    @GetMapping
    public List<Service> getAllServices() {
        return service.getAllServices();
    }

    // 🔹 ADD new service
    @PostMapping
    public Service addService(@RequestBody Service s) {
        return service.addService(s);
    }

    // 🔹 UPDATE service
    @PutMapping
    public Service updateService(@RequestBody Service s) {
        return service.updateService(s);
    }

    // 🔹 DELETE service
    @DeleteMapping("/{id}")
    public void deleteService(@PathVariable Long id) {
        service.deleteService(id.intValue());
    }
}