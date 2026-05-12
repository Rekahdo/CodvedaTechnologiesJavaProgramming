package com.rekahdo.library_management_system.mappers;

import com.rekahdo.library_management_system.dtos.Dto;
import com.rekahdo.library_management_system.entities.Entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface Mapper<ENTITY extends Entity, DTO extends Dto> {

    DTO toDto(ENTITY entity);
    Optional<ENTITY> toEntity(DTO dto);
    Optional<ENTITY> toEntity(ResultSet rs) throws SQLException;
    ENTITY updateEntity(ENTITY source, ENTITY target);
    ENTITY updateEntity(ENTITY source, Optional<ENTITY> target);
    List<DTO> toDtos(List<ENTITY> books);
    List<ENTITY> toEntities(ResultSet rs) throws SQLException;

}
