package com.codeWithProjects.fitnessTrackerServer.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ActivityDTO {

    private Long id;

    @NotNull(message = "Date cannot be null")
    private LocalDate date;

    @Positive(message = "Steps must be a positive number")
    private int steps;

    @Positive(message = "Distance must be a positive number")
    private double distance;

    @Positive(message = "Calories burned must be a positive number")
    private int caloriesBurned;
}

