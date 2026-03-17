package org.pushapp.controller;


import org.pushapp.model.PushAppRequest;
import org.pushapp.model.dto.SkillDto;
import org.pushapp.model.dto.UserDto;
import org.pushapp.service.SkillService;
import org.pushapp.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/skills")
public class SkillController {

    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    @GetMapping(value = "/all")
    public List<SkillDto> getSkills() {
        return skillService.findAllSkills();
    }

    @GetMapping(value = "/{skillId}")
    public SkillDto getSkillById(@PathVariable String skillId) {
        return skillService.findSkillById(Long.valueOf(skillId));
    }

    private static class SkillAndroidDto {
        public String id;
        public String name;

        public SkillAndroidDto(String id, String name) {
            this.id = id;
            this.name = name;
        }
    }
}
