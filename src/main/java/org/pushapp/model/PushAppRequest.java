package org.pushapp.model;

import lombok.Data;
import org.pushapp.model.dto.SkillDto;
import org.pushapp.model.dto.UserDto;

import java.util.List;

@Data
public class PushAppRequest {

    private UserDto user;
    private List<SkillDto> skills;
}
