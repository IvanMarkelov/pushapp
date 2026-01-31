package org.pushapp.model;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public abstract class Exercise {

    private long id;
    private String title;
    private String description;
    private int difficultyLevel;
    private Exercise previous;
    private Exercise next;
}
