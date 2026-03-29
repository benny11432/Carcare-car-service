package org.example.carcareservice.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServiceRequest {
//Car ID that the service is linked too and must be provided in the request for the job
    @NotNull(message = "Car ID is required")
    private Long carId;
//Description of what srvices are being carried out
    @NotBlank(message = "Service description is required")
    private String description;
//date of service
    @NotBlank(message = "Service date is required")
    private String date;
// name of the garage
    @NotBlank(message = "Garage name is required")
    private String garage;
}
