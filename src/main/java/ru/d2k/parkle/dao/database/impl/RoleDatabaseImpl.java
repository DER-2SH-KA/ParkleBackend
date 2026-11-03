package ru.d2k.parkle.dao.database.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import ru.d2k.parkle.dao.database.RoleDatabase;
import ru.d2k.parkle.entity.RoleEntity;
import ru.d2k.parkle.repository.RoleEntityRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Primary
@Component
public class RoleDatabaseImpl implements RoleDatabase {

    @Autowired
    private final RoleEntityRepository repository;

    @Override
    public RoleEntity save(RoleEntity entity) {
        return repository.save(entity);
    }

    @Override
    public List<RoleEntity> getAll() {
        return repository.findAll();
    }

    @Override
    public Optional<RoleEntity> getById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public Optional<RoleEntity> getByName(String name) {
        return repository.findByName(name);
    }

    @Override
    public RoleEntity getReferenceById(UUID id) {
        return repository.getReferenceById(id);
    }

    @Override
    public void deleteById(UUID id) {
        repository.deleteById(id);
    }

    @Override
    public boolean existsById(UUID id) {
        return repository.existsById(id);
    }

    @Override
    public boolean existsByName(String name) {
        return repository.existsByName(name);
    }
}