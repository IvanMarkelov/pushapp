package org.pushapp.controller;

import org.pushapp.handler.PushAppSystem;
import org.pushapp.model.PushAppRequest;
import org.pushapp.model.dto.SkillDto;
import org.pushapp.model.dto.UserDto;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.TrainingSession;
import org.pushapp.model.training.TrainingSubmission;
import org.pushapp.model.training.UserExerciseProgress;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/pushapp")
public class PushAppController {

    private final PushAppSystem pushAppSystem;

    public PushAppController(PushAppSystem pushAppSystem) {
        this.pushAppSystem = pushAppSystem;
    }

    @PostMapping(value = "/addSkillsToLearn")
    public UserExerciseProgress addSkillsToLearn(@RequestBody PushAppRequest rq) {
        UserDto user = rq.getUser();
        List<SkillDto> skills = rq.getSkills();
        pushAppSystem.addSkillsToTrain(rq.getUser(), skills);
        return pushAppSystem.getProgressForSkills(user, skills);
    }

    @PostMapping(value = "/trainingSession")
    public TrainingSession getTrainingSession(@RequestBody PushAppRequest rq) {
        return pushAppSystem.createTrainingSession(rq.getUser(), rq.getSkills());
    }

    @PostMapping(value = "/processTrainingSession")
    public TrainingResult processTrainingSession(@RequestBody TrainingSubmission session) {
        return pushAppSystem.processTrainingSessionResults(session.getUser(), session);
    }

    @PostMapping(value = "/getProgress")
    public UserExerciseProgress getProgress(@RequestBody PushAppRequest rq) {
        return pushAppSystem.getProgressForSkills(rq.getUser(), rq.getSkills());
    }

    @PostMapping(value = "/userSkills")
    public List<SkillDto> getUserSkills(@RequestBody PushAppRequest rq) {
        return pushAppSystem.getUserSkills(rq.getUser());
    }
}
