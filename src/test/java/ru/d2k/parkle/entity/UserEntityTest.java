package ru.d2k.parkle.entity;

import org.junit.jupiter.api.Test;
import ru.d2k.parkle.utils.generator.UuidGeneratorUtil;
import java.util.Set;
import static ru.d2k.parkle.test.consts.TestConstants.*;
import static org.junit.jupiter.api.Assertions.*;

public class UserEntityTest {

    // create.
    @Test
    void create_checkCorrectAssignDataByFactoryMethod() {
        UserEntity entity = new UserEntity(USER_ID, USER_LOGIN, USER_PASSWORD, USER_ROLES);

        assertEquals(USER_ID, entity.getId());
        assertEquals(USER_LOGIN, entity.getLogin());
        assertEquals(USER_PASSWORD, entity.getPassword());
        assertIterableEquals(USER_ROLES, entity.getRoles());
    }

    // hashCode.
    @Test
    void hashCode_shouldBeSameHashCodeWithSameDataInDifferentObjects() {
        UserEntity entity1 = new UserEntity(USER_ID, USER_LOGIN, USER_PASSWORD, USER_ROLES);
        UserEntity entity2 = new UserEntity(USER_ID, USER_LOGIN, USER_PASSWORD, USER_ROLES);

        assertEquals(entity1.hashCode(), entity2.hashCode());
    }

    @Test
    void hashCode_shouldBeDifferentOfDifferentObjectWithDifferentData() {
        UserEntity entity1 = UserEntity.create("LOGIN1", "PASSWORD1", USER_ROLES);
        UserEntity entity2 = UserEntity.create("LOGIN2", "PASSWORD2", Set.of());

        assertNotEquals(entity1.hashCode(), entity2.hashCode());
    }

    // equals.
    @Test
    void hashCode_shouldReturnTrueWithSameData() {
        UserEntity entity1 = new UserEntity(USER_ID, USER_LOGIN, USER_PASSWORD, USER_ROLES);
        UserEntity entity2 = new UserEntity(USER_ID, USER_LOGIN, USER_PASSWORD, USER_ROLES);

        assertEquals(entity1, entity2);
    }

    @Test
    void hashCode_shouldReturnFalseWithSameIdAndDifferentName() {
        UserEntity entity1 = new UserEntity(USER_ID, "LOGIN1", "PASSWORD1", USER_ROLES);
        UserEntity entity2 = new UserEntity(USER_ID, "LOGIN2", "PASSWORD2", Set.of());

        assertNotEquals(entity1, entity2);
    }

    @Test
    void hashCode_shouldReturnFalseWithDifferentData() {
        UserEntity entity1 = new UserEntity(UuidGeneratorUtil.generateNewUuidV7(), "LOGIN1",
                "PASSWORD1", USER_ROLES);
        UserEntity entity2 = new UserEntity(UuidGeneratorUtil.generateNewUuidV7(), "LOGIN2",
                "PASSWORD2", Set.of());

        assertNotEquals(entity1, entity2);
    }
}