package org.pushapp.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.io.Serial;
import java.io.Serializable;

@Getter
@AllArgsConstructor
public class ExerciseResultDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String exerciseId;
    private int achievedValue;
}
