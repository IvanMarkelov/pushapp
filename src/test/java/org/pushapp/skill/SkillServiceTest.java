package org.pushapp.skill;

import org.junit.jupiter.api.Test;
import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.PhysicalExerciseDto;
import org.pushapp.model.dto.SkillDto;
import org.pushapp.model.entity.enums.MuscleGroup;
import org.pushapp.model.entity.enums.ProgressionType;
import org.pushapp.model.entity.enums.RequirementType;
import org.pushapp.model.entity.enums.TrainingGroup;
import org.pushapp.service.SkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
public class SkillServiceTest {

    @Autowired
    SkillService skillService;

    @Test
    public void testFindAllSkills() {
        assertEquals(0L, skillService.findAllSkills().size());
    }

    @Test
    @Rollback
    public void testAddSkill() {
        SkillDto skill1 = new SkillDto("Push-ups");
        List<ExerciseDto> list1 = new ArrayList<>();
        ExerciseDto exercise1 = new PhysicalExerciseDto(ProgressionType.MAIN, "Wall Push-ups", "Wall Push-ups",
                3, RequirementType.REPS, 8, 30,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST), false);
        list1.add(exercise1);
        skill1.setExercises(list1);

        skillService.addSkill(skill1);


        SkillDto skill2 = new SkillDto("Dips");
        List<ExerciseDto> list2 = new ArrayList<>();
        ExerciseDto exercise2 = new PhysicalExerciseDto(ProgressionType.MAIN, "Assisted Hold", "Assisted Hold",
                3, RequirementType.TIME, 30, 60,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST), false);
        list2.add(exercise2);
        skill2.setExercises(list2);

        skillService.addSkill(skill2);

        assertEquals(2L, skillService.findAllSkills().size());
    }

    @Test
    @Rollback
    public void testFindSkillById() {
        SkillDto skill1 = new SkillDto("Push-ups");
        List<ExerciseDto> list = new ArrayList<>();
        ExerciseDto exercise = new PhysicalExerciseDto(ProgressionType.MAIN, "Wall Push-ups", "Wall Push-ups",
                3, RequirementType.REPS, 8, 30,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST), false);
        list.add(exercise);
        skill1.setExercises(list);
        skillService.addSkill(skill1);
        List<SkillDto> allSkills = skillService.findAllSkills();
        Long id = allSkills.get(0).getId();

        assertEquals("Push-ups", skillService.findSkillById(id).getName());
    }

    @Test
    public void testRemoveSkill() {
        SkillDto skill = new SkillDto("Push-ups");
        List<ExerciseDto> list = new ArrayList<>();
        ExerciseDto exercise = new PhysicalExerciseDto(ProgressionType.MAIN, "Wall Push-ups", "Wall Push-ups",
                3, RequirementType.REPS, 8, 30,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST), false);
        list.add(exercise);
        skill.setExercises(list);
        skillService.addSkill(skill);
        List<SkillDto> allSkills = skillService.findAllSkills();
        assertEquals(1L, allSkills.size());
        SkillDto skillToDelete = allSkills.get(0);

        skillService.removeSkill(skillToDelete.getId());

        assertEquals(0L, skillService.findAllSkills().size());
    }

    @Test
    @Rollback
    public void testUpdateSkill() {
        SkillDto skill = new SkillDto("Push-ups");
        List<ExerciseDto> list1 = new ArrayList<>();
        ExerciseDto exercise1 = new PhysicalExerciseDto(ProgressionType.MAIN, "Wall Push-ups", "Wall Push-ups",
                3, RequirementType.REPS, 8, 30,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST), false);
        list1.add(exercise1);
        skill.setExercises(list1);
        skillService.addSkill(skill);
        SkillDto skillToUpdate = skillService.findAllSkills().get(0);
        skillToUpdate.setName("Standard Push-ups");
        Long skillId = skillToUpdate.getId();

        skillService.updateSkill(skillToUpdate);

        assertEquals("Standard Push-ups", skillService.findSkillById(skillId).getName());
    }
}
