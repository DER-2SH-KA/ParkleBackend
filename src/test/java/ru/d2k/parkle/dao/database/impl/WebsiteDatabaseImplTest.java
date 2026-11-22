package ru.d2k.parkle.dao.database.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.d2k.parkle.entity.WebsiteEntity;
import ru.d2k.parkle.repository.WebsiteEntityRepository;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static ru.d2k.parkle.test.consts.TestConstants.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WebsiteDatabaseImplTest {

    private static final List<WebsiteEntity> WEBSITES = List.of(WEBSITE_ENTITY);

    @Mock
    private WebsiteEntityRepository repository;

    @InjectMocks
    private WebsiteDatabaseImpl database;

    // save.
    @Test
    void save() {
        when(repository.save(WEBSITE_ENTITY)).thenReturn(WEBSITE_ENTITY);

        var savedWebsite = database.save(WEBSITE_ENTITY);

        verify(repository).save(WEBSITE_ENTITY);
        assertEquals(WEBSITE_ENTITY, savedWebsite);
    }

    // getAll.
    @Test
    void getAll_shouldReturnListOfWebsitesWhenListNotEmpty() {
        when(repository.findAll()).thenReturn(WEBSITES);

        var websites = database.getAll();

        verify(repository).findAll();
        assertIterableEquals(WEBSITES, websites);
    }

    @Test
    void getAll_shouldReturnEmptyList() {
        when(repository.findAll()).thenReturn(List.of());

        var websites = database.getAll();

        verify(repository).findAll();
        assertIterableEquals(List.of(), websites);
    }

    // getByUserIdSortedByTitleAsc.
    @Test
    void getByUserIdSortedByTitleAsc_shouldReturnListOfWebsitesWhenListNotEmpty() {
        when(repository.findByUserIdOrderByTitleAsc(USER_ID)).thenReturn(WEBSITES);

        var websites = database.getByUserIdSortedByTitleAsc(USER_ID);

        verify(repository).findByUserIdOrderByTitleAsc(USER_ID);
        assertIterableEquals(WEBSITES, websites);
    }

    @Test
    void getByUserIdSortedByTitleAsc_shouldReturnEmptyList() {
        when(repository.findByUserIdOrderByTitleAsc(USER_ID)).thenReturn(List.of());

        var websites = database.getByUserIdSortedByTitleAsc(USER_ID);

        verify(repository).findByUserIdOrderByTitleAsc(USER_ID);
        assertIterableEquals(List.of(), websites);
    }

    // getById.
    @Test
    void getById_shouldReturnWebsiteEntityWhenWebsiteExists() {
        when(repository.findById(WEBSITE_ID)).thenReturn(Optional.of(WEBSITE_ENTITY));

        var foundedWebsite = database.getById(WEBSITE_ID);

        verify(repository).findById(WEBSITE_ID);
        assertTrue(foundedWebsite.isPresent());
        assertEquals(WEBSITE_ENTITY, foundedWebsite.get());
    }

    @Test
    void getById_shouldReturnOptionalEmptyWhenWebsiteNotExist() {
        when(repository.findById(WEBSITE_ID)).thenReturn(Optional.empty());

        var foundedWebsite = database.getById(WEBSITE_ID);

        verify(repository).findById(WEBSITE_ID);
        assertFalse(foundedWebsite.isPresent());
    }

    // getReferenceById.
    @Test
    void getReferenceById() {
        when(repository.getReferenceById(WEBSITE_ID)).thenReturn(WEBSITE_ENTITY);

        var reference = database.getReferenceById(WEBSITE_ID);

        verify(repository).getReferenceById(WEBSITE_ID);
        assertNotNull(reference);
        assertEquals(WEBSITE_ID, reference.getId());
    }

    // deleteById.
    @Test
    void deleteById() {
        doNothing().when(repository).deleteById(WEBSITE_ID);

        database.deleteById(WEBSITE_ID);

        verify(repository).deleteById(WEBSITE_ID);
    }

    // existsById.
    @Test
    void existsById_shouldReturnTrueWhenWebsiteExists() {
        when(repository.existsById(WEBSITE_ID)).thenReturn(true);

        var isExist = database.existsById(WEBSITE_ID);

        verify(repository).existsById(WEBSITE_ID);
        assertTrue(isExist);
    }

    @Test
    void existsById_shouldReturnFalseWhenWebsiteNotExist() {
        when(repository.existsById(WEBSITE_ID)).thenReturn(false);

        var isExist = database.existsById(WEBSITE_ID);

        verify(repository).existsById(WEBSITE_ID);
        assertFalse(isExist);
    }
}