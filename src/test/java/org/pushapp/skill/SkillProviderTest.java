package org.pushapp.skill;

import org.junit.jupiter.api.Test;
import org.pushapp.factory.EntityTestFactory;
import org.pushapp.model.entity.*;
import org.pushapp.model.entity.Skill;
import org.pushapp.provider.SkillProvider;
import org.pushapp.provider.impl.SkillProviderImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(includeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE,
        classes = SkillProviderImpl.class))
public class SkillProviderTest {

    @Autowired
    private SkillProvider skillProvider;

    @Test
    public void testGetAllUsers() {
        assertEquals(0L, skillProvider.getAllSkills().size());
    }

    @Test
    public void testAddSkill() {
        Skill pushUps = EntityTestFactory.pushUpSkill();
        skillProvider.insert(pushUps);
        Skill dips = EntityTestFactory.dipsSkill();
        skillProvider.insert(dips);

        assertEquals(2L, skillProvider.getAllSkills().size());
    }

    @Test
    public void testGetSkillById() {
        Skill pushUps = EntityTestFactory.pushUpSkill();
        skillProvider.insert(pushUps);

        List<Skill> allSkills = skillProvider.getAllSkills();
        Skill skill = allSkills.get(0);

        Skill requestedUser = skillProvider.getSkillById(pushUps.getSkillId());
        assertEquals(pushUps, requestedUser);
    }

    @Test
    public void testDeleteSkill() {
        Skill pushUps = EntityTestFactory.pushUpSkill();
        skillProvider.insert(pushUps);
        Skill dips = EntityTestFactory.dipsSkill();
        skillProvider.insert(dips);

        assertEquals(2L, skillProvider.getAllSkills().size());

        skillProvider.delete(dips);

        assertEquals(1L, skillProvider.getAllSkills().size());
    }

    @Test
    public void testUpdateSkill() {
        Skill pushUps = EntityTestFactory.pushUpSkill();
        skillProvider.insert(pushUps);

        List<Skill> allSkills = skillProvider.getAllSkills();
        Skill skillToUpdate = allSkills.get(0);
        skillToUpdate.setName("Changed Push-ups");

        skillProvider.update(skillToUpdate);

        List<Skill> allUsers2 = skillProvider.getAllSkills();
        Skill updatedSkill = allUsers2.get(0);

        assertEquals("Changed Push-ups", updatedSkill.getName());
    }

}
