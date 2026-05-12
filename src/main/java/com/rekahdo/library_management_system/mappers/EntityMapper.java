package com.rekahdo.library_management_system.mappers;//package com.rekahdo.library_management_system.mappers;
//
//import com.rekahdo.multithreaded_chat_app.dtos.Dto;
//import com.rekahdo.multithreaded_chat_app.entities.Entity;
//import org.mapstruct.*;
//
//import java.sql.ResultSet;
//import java.util.List;
//
//public interface EntityMapper<ENTITY extends Entity, DTO extends Dto> {
//
//	DTO toDto(ENTITY entity);
//	ENTITY toEntity(DTO dto);
//	ENTITY toEntity(ResultSet rs);
//	List<DTO> toDtoList(List<ENTITY> entities);
//	List<ENTITY> toEntityList(List<DTO> dtoList);
//	List<ENTITY> toEntityList(ResultSet rs);
//
//	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
//	void updateEntity(DTO source, @MappingTarget ENTITY target);
//
//	@BeforeMapping
//	default void beforeMappingToDto(@MappingTarget DTO target, ENTITY source){};
//
//	@AfterMapping
//	default void afterMappingToDto(@MappingTarget DTO target, ENTITY source){};
//
//	@BeforeMapping
//	default void beforeMappingToEntity(@MappingTarget ENTITY target, DTO source){};
//
//	@AfterMapping
//	default void afterMappingToEntity(@MappingTarget ENTITY target, DTO source){};
//
//	@BeforeMapping
//	default void beforeMappingToEntity(@MappingTarget ENTITY target, ResultSet source){};
//
//	@AfterMapping
//	default void afterMappingToEntity(@MappingTarget ENTITY target, ResultSet source){};
//
//}
