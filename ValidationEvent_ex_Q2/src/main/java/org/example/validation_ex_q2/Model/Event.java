package org.example.validation_ex_q2.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
public class Event {

    @NotEmpty(message = "ID cannot be empty")
    @Size(min = 3, message = "ID length must be more than 2 characters")
    private String id;

    @NotEmpty(message = "Description cannot be empty")
    @Size(min = 16, message = "Description length must be more than 15 characters")
    private String description;

    @NotNull(message = "Capacity cannot be null")
    @Min(value = 26, message = "Capacity must be a number and more than 25")
    private Integer capacity;

    @NotNull(message = "Start date cannot be null")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime startDate;

    @NotNull(message = "End date cannot be null")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime endDate;
}

