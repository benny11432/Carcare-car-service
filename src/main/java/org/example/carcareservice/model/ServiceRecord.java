
package org.example.carcareservice.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServiceRecord {
// creates a unique ID for each service record
    private Long id;

    // this is the ID given to each service record
    @NotNull(message = "Car ID is required")
    private Long carId;
//description of what service will be carried out on the car
    @NotBlank(message = "Service description is required")
    private String description;
//this is stored as a string, this is the date when the service is done
    @NotBlank(message = "Service date is required")
    private String date;
//name of garage that will do the service
    @NotBlank(message = "Garage name is required")
    private String garage;
}