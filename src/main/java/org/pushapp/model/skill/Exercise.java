package org.pushapp.model.skill;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Exercise {

    private long exerciseId;
    private String title;
    private String description;
    private int setsAmount;
    private int minimalValue;
    private int goalValue;

    public Integer getMinimalValue() {
        return minimalValue;
    }
}
