
package org.example.carcareservice.controller;

import jakarta.validation.Valid;
import org.example.carcareservice.model.ServiceRecord;
import org.example.carcareservice.model.ServiceRequest;
import org.example.carcareservice.service.RecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/services") // this is the route  where all records inforamtion is stored
public class ServiceRecordController {

    private final RecordService service;

    public ServiceRecordController(RecordService service) {
        this.service = service;
    }
// this handles all the post requestes that adds a new service record
    @PostMapping
    public ServiceRecord addService(@Valid @RequestBody ServiceRequest request) {
        return service.addService(request);
    }

    @GetMapping("/car/{carId}") // gets all the service records for a specific car using the carID
    public List<ServiceRecord> getServicesForCar(@PathVariable Long carId) {
        return service.getServicesForCar(carId);
    }

    @GetMapping("/{id}") // this gives a service record a unique ID
    public ServiceRecord getService(@PathVariable Long id) {
        return service.getServiceById(id);
    }
}