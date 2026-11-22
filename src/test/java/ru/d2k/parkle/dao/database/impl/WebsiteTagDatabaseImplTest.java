package ru.d2k.parkle.dao.database.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.d2k.parkle.entity.WebsiteTagEntity;
import ru.d2k.parkle.repository.WebsiteTagEntityRepository;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static ru.d2k.parkle.test.consts.TestConstants.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WebsiteTagDatabaseImplTest {

    private static final List<WebsiteTagEntity> TAGS = List.of(WEBSITE_TAG_ENTITY);

    @Mock
    private WebsiteTagEntityRepository repository;

    @InjectMocks
    private WebsiteTagDatabaseImpl database;

    // save.
    @Test
    void save() {
        when(repository.save(WEBSITE_TAG_ENTITY)).thenReturn(WEBSITE_TAG_ENTITY);

        var savedTag = database.save(WEBSITE_TAG_ENTITY);

        verify(repository).save(WEBSITE_TAG_ENTITY);
        assertEquals(WEBSITE_TAG_ENTITY, savedTag);
    }

    // getAll.
    @Test
    void getAll_shouldReturnListOfTagsWhenListNotEmpty() {
        when(repository.findAll()).thenReturn(TAGS);

        var tags = database.getAll();

        verify(repository).findAll();
        assertIterableEquals(TAGS, tags);
    }

    @Test
    void getAll_shouldReturnEmptyList() {
        when(repository.findAll()).thenReturn(List.of());

        var tags = database.getAll();

        verify(repository).findAll();
        assertIterableEquals(List.of(), tags);
    }

    // getByUserIdSortedByTitleAsc.
    @Test
    void getByUserIdSortedByTitleAsc_shouldReturnListOfTagsWhenListNotEmpty() {
        when(repository.findByUserIdOrderByTitleAsc(USER_ID)).thenReturn(TAGS);

        var tags = database.getByUserIdSortedByTitleAsc(USER_ID);

        verify(repository).findByUserIdOrderByTitleAsc(USER_ID);
        assertIterableEquals(TAGS, tags);
    }

    @Test
    void getByUserIdSortedByTitleAsc_shouldReturnEmptyList() {
        when(repository.findByUserIdOrderByTitleAsc(USER_ID)).thenReturn(List.of());

        var tags = database.getByUserIdSortedByTitleAsc(USER_ID);

        verify(repository).findByUserIdOrderByTitleAsc(USER_ID);
        assertIterableEquals(List.of(), tags);
    }

    // getById.
    @Test
    void getById_shouldReturnWebsiteTagEntityWhenTagExists() {
        when(repository.findById(WEBSITE_TAG_ID)).thenReturn(Optional.of(WEBSITE_TAG_ENTITY));

        var foundedWebsiteTag = database.getById(WEBSITE_TAG_ID);

        verify(repository).findById(WEBSITE_TAG_ID);
        assertTrue(foundedWebsiteTag.isPresent());
        assertEquals(WEBSITE_TAG_ENTITY, foundedWebsiteTag.get());
    }

    @Test
    void getById_shouldReturnOptionalEmptyWhenTagNotExist() {
        when(repository.findById(WEBSITE_TAG_ID)).thenReturn(Optional.empty());

        var foundedWebsiteTag = database.getById(WEBSITE_TAG_ID);

        verify(repository).findById(WEBSITE_TAG_ID);
        assertFalse(foundedWebsiteTag.isPresent());
    }

    // getReferenceById.
    @Test
    void getReferenceById() {
        when(repository.getReferenceById(WEBSITE_TAG_ID)).thenReturn(WEBSITE_TAG_ENTITY);

        var reference = database.getReferenceById(WEBSITE_TAG_ID);

        verify(repository).getReferenceById(WEBSITE_TAG_ID);
        assertNotNull(reference);
        assertEquals(WEBSITE_TAG_ID, reference.getId());
    }

    // deleteById.
    @Test
    void deleteById() {
        doNothing().when(repository).deleteById(WEBSITE_TAG_ID);

        database.deleteById(WEBSITE_TAG_ID);

        verify(repository).deleteById(WEBSITE_TAG_ID);
    }

    // existsById.
    @Test
    void existsById_shouldReturnTrueWhenTagExists() {
        when(repository.existsById(WEBSITE_TAG_ID)).thenReturn(true);

        var isExist = database.existsById(WEBSITE_TAG_ID);

        verify(repository).existsById(WEBSITE_TAG_ID);
        assertTrue(isExist);
    }

    @Test
    void existsById_shouldReturnFalseWhenTagNotExist() {
        when(repository.existsById(WEBSITE_TAG_ID)).thenReturn(false);

        var isExist = database.existsById(WEBSITE_TAG_ID);

        verify(repository).existsById(WEBSITE_TAG_ID);
        assertFalse(isExist);
    }
}