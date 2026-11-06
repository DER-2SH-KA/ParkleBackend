package ru.d2k.parkle.entity;

import org.junit.jupiter.api.Test;
import ru.d2k.parkle.utils.generator.UuidGeneratorUtil;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static ru.d2k.parkle.test.consts.TestConstants.*;

public class WebsiteTagEntityTest {

    // create.
    @Test
    void create_checkCorrectAssignDataByFactoryMethod() {
        WebsiteTagEntity entity = WebsiteTagEntity.create(USER_ENTITY, WEBSITE_TAG_TITLE, HEX_COLOR);

        assertNotNull(entity.getId());
        assertEquals(USER_ENTITY, entity.getUser());
        assertEquals(WEBSITE_TAG_TITLE, entity.getTitle());
        assertEquals(HEX_COLOR, entity.getHex());
        assertNotNull(entity.getWebsites());
        assertTrue(entity.getWebsites().isEmpty());
    }

    // hashCode.
    @Test
    void hashCode_shouldBeSameHashCodeWithSameDataInDifferentObjects() {
        WebsiteTagEntity entity1 = new WebsiteTagEntity(WEBSITE_TAG_ID, USER_ENTITY,
                WEBSITE_TAG_TITLE, HEX_COLOR, List.of());
        WebsiteTagEntity entity2 = new WebsiteTagEntity(WEBSITE_TAG_ID, USER_ENTITY,
                WEBSITE_TAG_TITLE, HEX_COLOR, List.of());

        assertEquals(entity1.hashCode(), entity2.hashCode());
    }

    @Test
    void hashCode_shouldBeDifferentOfDifferentObjectWithDifferentData() {
        WebsiteTagEntity entity1 = new WebsiteTagEntity(UuidGeneratorUtil.generateNewUuidV7(),
                createUser(), "TITLE1", "#111111", List.of());
        WebsiteTagEntity entity2 = new WebsiteTagEntity(UuidGeneratorUtil.generateNewUuidV7(),
                createUser(), "TITLE2", "#222222", List.of());

        assertNotEquals(entity1.hashCode(), entity2.hashCode());
    }

    // equals.
    @Test
    void equals_shouldReturnTrueWithSameData() {
        WebsiteTagEntity entity1 = new WebsiteTagEntity(WEBSITE_TAG_ID, USER_ENTITY,
                WEBSITE_TAG_TITLE, HEX_COLOR, List.of());
        WebsiteTagEntity entity2 = new WebsiteTagEntity(WEBSITE_TAG_ID, USER_ENTITY,
                WEBSITE_TAG_TITLE, HEX_COLOR, List.of());

        assertEquals(entity1, entity2);
    }

    @Test
    void equals_shouldReturnFalseWithSameIdAndDifferentTitle() {
        WebsiteTagEntity entity1 = new WebsiteTagEntity(WEBSITE_TAG_ID, createUser(), "TITLE1",
                "#111111", List.of());
        WebsiteTagEntity entity2 = new WebsiteTagEntity(WEBSITE_TAG_ID, createUser(), "TITLE2",
                "#222222", List.of());

        assertNotEquals(entity1, entity2);
    }

    @Test
    void equals_shouldReturnFalseWithDifferentData() {
        WebsiteTagEntity entity1 = new WebsiteTagEntity(UuidGeneratorUtil.generateNewUuidV7(),
                createUser(), "TITLE1", "#111111", List.of());
        WebsiteTagEntity entity2 = new WebsiteTagEntity(UuidGeneratorUtil.generateNewUuidV7(),
                createUser(), "TITLE2", "#222222", List.of());

        assertNotEquals(entity1, entity2);
    }

    private UserEntity createUser() {
        return UserEntity.create("LOGIN2", "PASSWORD1", USER_ROLES);
    }
}