package ru.d2k.parkle.dao.database;

import ru.d2k.parkle.entity.RoleEntity;
import java.util.Optional;
import java.util.UUID;

public interface RoleDatabase extends BasicCrudDatabase<RoleEntity, UUID> {

    Optional<RoleEntity> getByName(String name);
    boolean existsByName(String name);
}