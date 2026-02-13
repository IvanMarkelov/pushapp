package org.pushapp.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.pushapp.model.entity.enums.ProgressionType;
import org.pushapp.model.entity.enums.RequirementType;

@Data
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "EX_TYPE")
public abstract class Exercise {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private Long exerciseId;
    @ManyToOne
    @JoinColumn(name = "skillId", nullable = false)
    private Skill skill;
    private ProgressionType progressionType;
    private String title;
    private String description;
    private int setsAmount;
    private RequirementType requirementType;
    private int minimalValue;
    private int requiredValue;
    private int difficultyOrder;

    public Exercise() {}

    public Exercise(Skill skill, ProgressionType progressionType, String title, String description, int setsAmount, RequirementType requirementType, int minimalValue, int requiredValue, int difficultyOrder) {
        this.skill = skill;
        this.progressionType = progressionType;
        this.title = title;
        this.description = description;
        this.setsAmount = setsAmount;
        this.requirementType = requirementType;
        this.minimalValue = minimalValue;
        this.requiredValue = requiredValue;
        this.difficultyOrder = difficultyOrder;
    }
}
