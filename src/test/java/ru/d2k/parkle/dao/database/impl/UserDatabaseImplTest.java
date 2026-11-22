package ru.d2k.parkle.dao.database.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.d2k.parkle.entity.RoleEntity;
import ru.d2k.parkle.entity.UserEntity;
import ru.d2k.parkle.repository.UserEntityRepository;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static ru.d2k.parkle.test.consts.TestConstants.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserDatabaseImplTest {

    private static final List<RoleEntity> ROLES = List.of(ROLE_ENTITY);
    private static final List<UserEntity> USERS = List.of(USER_ENTITY);

    @Mock
    private UserEntityRepository repository;

    @InjectMocks
    private UserDatabaseImpl database;

    // save.
    @Test
    void save() {
        when(repository.save(USER_ENTITY)).thenReturn(USER_ENTITY);

        var savedUser = database.save(USER_ENTITY);

        verify(repository).save(USER_ENTITY);
        assertEquals(USER_ENTITY, savedUser);
    }

    // getAll.
    @Test
    void getAll_shouldReturnListOfUsersWhenListNotEmpty() {
        when(repository.findAll()).thenReturn(USERS);

        var users = database.getAll();

        verify(repository).findAll();
        assertIterableEquals(USERS, users);
    }

    @Test
    void getAll_shouldReturnEmptyList() {
        when(repository.findAll()).thenReturn(List.of());

        var users = database.getAll();

        verify(repository).findAll();
        assertIterableEquals(List.of(), users);
    }

    // getById.
    @Test
    void getById_shouldReturnUserEntityByIdWhenUserExists() {
        when(repository.findById(USER_ID)).thenReturn(Optional.of(USER_ENTITY));

        var foundedUser = database.getById(USER_ID);

        verify(repository).findById(USER_ID);
        assertTrue(foundedUser.isPresent());
        assertEquals(USER_ENTITY, foundedUser.get());
    }

    @Test
    void getById_shouldReturnOptionalEmptyWhenUserNotExist() {
        when(repository.findById(USER_ID)).thenReturn(Optional.empty());

        var foundedUser = database.getById(USER_ID);

        verify(repository).findById(USER_ID);
        assertFalse(foundedUser.isPresent());
    }

    // getByLogin.
    @Test
    void getByLogin_shouldReturnUserEntityByLoginWhenUserExists() {
        when(repository.findByLogin(USER_LOGIN)).thenReturn(Optional.of(USER_ENTITY));

        var foundedUser = database.getByLogin(USER_LOGIN);

        verify(repository).findByLogin(USER_LOGIN);
        assertTrue(foundedUser.isPresent());
        assertEquals(USER_ENTITY, foundedUser.get());
    }

    @Test
    void getByLogin_shouldReturnOptionalEmptyWhenUserNotExist() {
        when(repository.findByLogin(USER_LOGIN)).thenReturn(Optional.empty());

        var foundedUser = database.getByLogin(USER_LOGIN);

        verify(repository).findByLogin(USER_LOGIN);
        assertFalse(foundedUser.isPresent());
    }

    // getReferenceById.
    @Test
    void getReferenceById() {
        when(repository.getReferenceById(USER_ID)).thenReturn(USER_ENTITY);

        var reference = database.getReferenceById(USER_ID);

        verify(repository).getReferenceById(USER_ID);
        assertNotNull(reference);
        assertNotNull(reference.getId());
    }

    // deleteById.
    @Test
    void deleteById() {
        doNothing().when(repository).deleteById(USER_ID);

        database.deleteById(USER_ID);

        verify(repository).deleteById(USER_ID);
    }

    // deleteByLogin.
    @Test
    void deleteByLogin() {
        doNothing().when(repository).deleteByLogin(USER_LOGIN);

        database.deleteByLogin(USER_LOGIN);

        verify(repository).deleteByLogin(USER_LOGIN);
    }

    // existsById.
    @Test
    void existsById_shouldReturnTrueWhenUserExists() {
        when(repository.existsById(USER_ID)).thenReturn(true);

        var isExist = database.existsById(USER_ID);

        verify(repository).existsById(USER_ID);
        assertTrue(isExist);
    }

    @Test
    void existsById_shouldReturnFalseWhenUserNotExist() {
        when(repository.existsById(USER_ID)).thenReturn(false);

        var isExist = database.existsById(USER_ID);

        verify(repository).existsById(USER_ID);
        assertFalse(isExist);
    }

    // existsByLogin.
    @Test
    void existsByLogin_shouldReturnTrueWhenUserExists() {
        when(repository.existsByLogin(USER_LOGIN)).thenReturn(true);

        var isExist = database.existsByLogin(USER_LOGIN);

        verify(repository).existsByLogin(USER_LOGIN);
        assertTrue(isExist);
    }

    @Test
    void existsByLogin_shouldReturnFalseWhenUserNotExist() {
        when(repository.existsByLogin(USER_LOGIN)).thenReturn(false);

        var isExist = database.existsByLogin(USER_LOGIN);

        verify(repository).existsByLogin(USER_LOGIN);
        assertFalse(isExist);
    }
}