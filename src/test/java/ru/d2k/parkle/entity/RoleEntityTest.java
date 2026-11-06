package ru.d2k.parkle.entity;

import org.junit.jupiter.api.Test;
import ru.d2k.parkle.utils.generator.UuidGeneratorUtil;
import static ru.d2k.parkle.test.consts.TestConstants.*;
import static org.junit.jupiter.api.Assertions.*;

public class RoleEntityTest {

    // create.
    @Test
    void create_checkCorrectAssignDataByFactoryMethod() {
        RoleEntity entity = new RoleEntity(ROLE_ID, ROLE_NAME);

        assertEquals(ROLE_ID, entity.getId());
        assertEquals(ROLE_NAME, entity.getName());
    }

    // hashCode.
    @Test
    void hashCode_shouldBeSameHashCodeWithSameDataInDifferentObjects() {
        RoleEntity entity1 = new RoleEntity(ROLE_ID, ROLE_NAME);
        RoleEntity entity2 = new RoleEntity(ROLE_ID, ROLE_NAME);

        assertEquals(entity1.hashCode(), entity2.hashCode());
    }

    @Test
    void hashCode_shouldBeDifferentOfDifferentObjectWithDifferentData() {
        RoleEntity entity1 = RoleEntity.create("NAME1");
        RoleEntity entity2 = RoleEntity.create("NAME2");

        assertNotEquals(entity1.hashCode(), entity2.hashCode());
    }

    // equals.
    @Test
    void hashCode_shouldReturnTrueWithSameData() {
        RoleEntity entity1 = new RoleEntity(ROLE_ID, ROLE_NAME);
        RoleEntity entity2 = new RoleEntity(ROLE_ID, ROLE_NAME);

        assertEquals(entity1, entity2);
    }

    @Test
    void hashCode_shouldReturnFalseWithSameIdAndDifferentName() {
        RoleEntity entity1 = new RoleEntity(ROLE_ID, "NAME1");
        RoleEntity entity2 = new RoleEntity(ROLE_ID, "NAME2");

        assertNotEquals(entity1, entity2);
    }

    @Test
    void hashCode_shouldReturnFalseWithDifferentData() {
        RoleEntity entity1 = new RoleEntity(UuidGeneratorUtil.generateNewUuidV7(), "NAME1");
        RoleEntity entity2 = new RoleEntity(UuidGeneratorUtil.generateNewUuidV7(), "NAME2");

        assertNotEquals(entity1, entity2);
    }
}