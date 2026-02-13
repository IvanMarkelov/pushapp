//package org.pushapp.controller;
//
//import org.pushapp.PushAppSystem;
//import org.pushapp.mapper.DtoMapper;
//import org.pushapp.model.dto.EvaluationSessionDto;
//import org.pushapp.model.dto.TrainingSessionDto;
//import org.pushapp.model.dto.UserSkillDto;
//import org.pushapp.model.skill.Skill;
//import org.pushapp.model.user.ProgressInfo;
//import org.pushapp.model.user.User;
//import org.pushapp.provider.SkillProvider;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping(value = "/mock/pushapp")
//public class PushAppMockController {
//
//    private final SkillProvider skillProvider;
//    private final PushAppSystem pushAppSystem;
//    private final DtoMapper dtoMapper;
//
//    public PushAppMockController(SkillProvider skillProvider,
//                                 PushAppSystem pushAppSystem,
//                                 DtoMapper dtoMapper) {
//        this.skillProvider = skillProvider;
//        this.pushAppSystem = pushAppSystem;
//        this.dtoMapper = dtoMapper;
//    }
//
////    @GetMapping(value = "/viewSkills")
////    public List<SkillDto> viewSkills() {
////        return skillProvider.getAllSkills().stream()
////                .map(s -> new SkillDto(s.getSkillId(), s.getName()))
////                .toList();
////    }
//
//    @PostMapping(value = "/addSkillsToLearn")
//    public ProgressInfo addSkillsToLearn(@RequestBody UserSkillDto skills) {
//        User user = new User(skills.getUserId(), "");
//        List<Skill> list = skills.getSkillIds().stream().map(s -> new Skill(s, "")).toList();
//        pushAppSystem.learnNewSkills(user, list);
//        return pushAppSystem.viewProgress(user, list);
//    }
//
//    // TODO trying to get training for skills that aren't added leads to npe
//    @PostMapping(value = "/trainingSession")
//    public TrainingSessionDto getTrainingSession(@RequestBody UserSkillDto skills) {
//        User user = new User(skills.getUserId(), "");
//        List<Skill> list = skills.getSkillIds().stream().map(s -> new Skill(s, "")).toList();
//        return dtoMapper.mapToTrainingSessionDto(pushAppSystem.createTrainingSession(user, list));
//    }
//
//    @PostMapping(value = "/evaluationSession")
//    public EvaluationSessionDto getEvaluationSession(@RequestBody UserSkillDto skills) {
//        User user = new User(skills.getUserId(), "");
//        List<Skill> list = skills.getSkillIds().stream().map(s -> new Skill(s, "")).toList();
//        return dtoMapper.mapToEvaluationSessionDto(pushAppSystem.createEvaluationSession(user, list));
//    }
//
//}
