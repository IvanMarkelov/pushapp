package org.pushapp.model.dto.skill;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class SkillDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String id;
    private String name;

    public SkillDto(String name) {
        this.name = name;
    }

    public SkillDto(String id, String name) {
        this.id = id;
        this.name = name;
    }
}
