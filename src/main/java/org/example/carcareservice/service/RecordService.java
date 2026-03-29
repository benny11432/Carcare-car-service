package org.example.carcareservice.service;

import org.example.carcareservice.model.ServiceRecord;
import org.example.carcareservice.model.ServiceRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service //marks this class as a service component in Springboot
public class RecordService {

    private final List<ServiceRecord> serviceList = new ArrayList<>(); //this stores all the service
    private Long nextId = 1L; // generartes the carID for each service record

    //creates a new service record based on the service request
    public ServiceRecord addService(ServiceRequest request) {
        ServiceRecord record = new ServiceRecord();
        record.setId(nextId++); // this creates a unique ID in increments for the next record
        record.setCarId(request.getCarId()); // this code gets data from the request and creates a new record
        record.setDescription(request.getDescription());
        record.setDate(request.getDate());
        record.setGarage(request.getGarage());
        serviceList.add(record); //adds a new record of the list
        return record;
    }
// this returns all the serivce records for a specific carID
    public List<ServiceRecord> getServicesForCar(Long carId) {
        List<ServiceRecord> results = new ArrayList<>(); //loops through all the records and finds the match
        for (ServiceRecord record : serviceList) {
            if (record.getCarId().equals(carId)) {
                results.add(record);
            }
        }
        return results;
    }

    public ServiceRecord getServiceById(Long id) { // this finds the single record by the ID
        for (ServiceRecord record : serviceList) {
            if (record.getId().equals(id)) {
                return record;
            }
        }
        return null; //returns nothing if no record is found
    }
}
