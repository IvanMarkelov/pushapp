package org.pushapp.model.dto.skill;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Data
public class UserSkillDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String userId;
    private List<String> skillIds;
}
