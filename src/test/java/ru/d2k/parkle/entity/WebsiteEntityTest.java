package ru.d2k.parkle.entity;

import org.junit.jupiter.api.Test;
import ru.d2k.parkle.model.domain.User;
import ru.d2k.parkle.utils.generator.UuidGeneratorUtil;

import java.util.List;

import static ru.d2k.parkle.test.consts.TestConstants.*;
import static org.junit.jupiter.api.Assertions.*;

public class WebsiteEntityTest {

    // create.
    @Test
    void create_checkCorrectAssignDataByFactoryMethod() {
        WebsiteEntity entity = new WebsiteEntity(WEBSITE_ID, USER_ENTITY, HEX_COLOR, WEBSITE_TITLE,
                WEBSITE_DESCRIPTION, WEBSITE_URL, WEBSITE_TAGS);

        assertEquals(WEBSITE_ID, entity.getId());
        assertEquals(USER_ENTITY.getId(), entity.getUser().getId());
        assertEquals(HEX_COLOR, entity.getHexColor());
        assertEquals(WEBSITE_TITLE, entity.getTitle());
        assertEquals(WEBSITE_DESCRIPTION, entity.getDescription());
        assertEquals(WEBSITE_URL, entity.getUrl());
        assertIterableEquals(WEBSITE_TAGS, entity.getTags());
    }

    // hashCode.
    @Test
    void hashCode_shouldBeSameHashCodeWithSameDataInDifferentObjects() {
        WebsiteEntity entity1 = new WebsiteEntity(WEBSITE_ID, USER_ENTITY, HEX_COLOR, WEBSITE_TITLE,
                WEBSITE_DESCRIPTION, WEBSITE_URL, WEBSITE_TAGS);
        WebsiteEntity entity2 = new WebsiteEntity(WEBSITE_ID, USER_ENTITY, HEX_COLOR, WEBSITE_TITLE,
                WEBSITE_DESCRIPTION, WEBSITE_URL, WEBSITE_TAGS);

        assertEquals(entity1.hashCode(), entity2.hashCode());
    }

    @Test
    void hashCode_shouldBeDifferentOfDifferentObjectWithDifferentData() {
        UserEntity userEntity = createUser();

        WebsiteEntity entity1 = WebsiteEntity.create(USER_ENTITY, HEX_COLOR, WEBSITE_TITLE,
                WEBSITE_DESCRIPTION, WEBSITE_URL, WEBSITE_TAGS);
        WebsiteEntity entity2 = WebsiteEntity.create(userEntity, "#444", "TITLE2",
                "DESCRIPTION2", "https://aboba.net", List.of());

        assertNotEquals(entity1.hashCode(), entity2.hashCode());
    }

    // equals.
    @Test
    void hashCode_shouldReturnTrueWithSameData() {
        WebsiteEntity entity1 = new WebsiteEntity(WEBSITE_ID, USER_ENTITY, HEX_COLOR, WEBSITE_TITLE,
                WEBSITE_DESCRIPTION, WEBSITE_URL, WEBSITE_TAGS);
        WebsiteEntity entity2 = new WebsiteEntity(WEBSITE_ID, USER_ENTITY, HEX_COLOR, WEBSITE_TITLE,
                WEBSITE_DESCRIPTION, WEBSITE_URL, WEBSITE_TAGS);

        assertEquals(entity1, entity2);
    }

    @Test
    void hashCode_shouldReturnFalseWithSameIdAndDifferentName() {
        UserEntity userEntity = createUser();

        WebsiteEntity entity1 = new WebsiteEntity(WEBSITE_ID, USER_ENTITY, HEX_COLOR, WEBSITE_TITLE,
                WEBSITE_DESCRIPTION, WEBSITE_URL, WEBSITE_TAGS);
        WebsiteEntity entity2 = new WebsiteEntity(WEBSITE_ID, userEntity, "#444", "TITLE2",
                "DESCRIPTION2", "https://aboba.net", List.of());

        assertNotEquals(entity1, entity2);
    }

    @Test
    void hashCode_shouldReturnFalseWithDifferentData() {
        UserEntity userEntity = createUser();

        WebsiteEntity entity1 = new WebsiteEntity(WEBSITE_ID, USER_ENTITY, HEX_COLOR, WEBSITE_TITLE,
                WEBSITE_DESCRIPTION, WEBSITE_URL, WEBSITE_TAGS);
        WebsiteEntity entity2 = new WebsiteEntity(UuidGeneratorUtil.generateNewUuidV7(), userEntity,
                "#444", "TITLE2", "DESCRIPTION2", "https://aboba.net",
                List.of());

        assertNotEquals(entity1, entity2);
    }

    private UserEntity createUser() {
        return UserEntity.create("LOGIN2", "PASSWORD1", USER_ROLES);
    }
}