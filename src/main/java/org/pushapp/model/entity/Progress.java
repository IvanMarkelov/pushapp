package org.pushapp.model.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "progress", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "exercise_id"})
})
public class Progress {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private Long progressId;
    @ManyToOne
    private AppUser user;
    @ManyToOne
    private Exercise exercise;
    private int currentValue;
    private boolean completed;
    private LocalDate lastAttempted;
    private int totalAttempts;
}
