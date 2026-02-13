package org.pushapp.mapper;

import org.pushapp.model.dto.ProgressDto;
import org.pushapp.model.dto.UserDto;
import org.pushapp.model.entity.AppUser;
import org.pushapp.model.entity.Progress;
import org.springframework.stereotype.Component;

@Component
public class ProgressMapper {

    private final UserMapper userMapper;
    private final SkillMapper skillMapper;

    public ProgressMapper(UserMapper userMapper, SkillMapper skillMapper) {
        this.userMapper = userMapper;
        this.skillMapper = skillMapper;
    }

    public ProgressDto mapEntityToUserDto(Progress entity) {
        ProgressDto progressDto = new ProgressDto();
        progressDto.setProgressId(entity.getProgressId());
        progressDto.setCompleted(entity.isCompleted());
        progressDto.setTotalAttempts(entity.getTotalAttempts());
        progressDto.setCurrentValue(entity.getCurrentValue());
        progressDto.setUser(userMapper.mapEntityToUserDto(entity.getUser()));
        progressDto.setExercise(skillMapper.mapEntityToExerciseDto(entity.getExercise()));

        return progressDto;
    }

//    public Progress mapDtoToEntity(ProgressDto userDto) {
//        Progress entity = new Progress();
//        entity.
//
//        return entity;
//    }
}
