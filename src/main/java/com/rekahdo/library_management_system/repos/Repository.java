package com.rekahdo.library_management_system.repos;

import java.util.List;
import java.util.Optional;

public interface Repository<ENTITY, ID> {

    void insert(ENTITY entity);
    List<ENTITY> findAll();
    Optional<ENTITY> findById(ID id);
    void update(ENTITY entity);
    void delete(ID id);

}
