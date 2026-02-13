package org.pushapp.model.dto;

import jakarta.persistence.*;
import lombok.Data;
import org.pushapp.model.entity.AppUser;
import org.pushapp.model.entity.Exercise;

import java.time.LocalDate;

@Data
public class ProgressDto {

    private Long progressId;
    private UserDto user;
    private ExerciseDto exercise;
    private int currentValue;
    private boolean completed;
    private LocalDate lastAttempted;
    private int totalAttempts;

    @Override
    public String toString() {
        return "ProgressDto{" +
                "exercise=" + exercise.getTitle() +
                ", currentValue=" + currentValue +
                ", completed=" + completed +
                ", lastAttempted=" + lastAttempted +
                ", totalAttempts=" + totalAttempts +
                '}';
    }
}
