package com.example.demo.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.example.demo.domain.BookEntity;
import com.example.demo.dto.BookRequest;
import com.example.demo.dto.BookResponse;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookMapper {

    // DTO → Entity
    BookEntity toEntity(BookRequest request);

    // Entity → DTO
    BookResponse toResponse(BookEntity book);

    // List mapping (optional but good practice)
    List<BookResponse> toResponses(List<BookEntity> books);
    List<BookEntity> toEntities(List<BookRequest> requests);

    // Update existing entity (same as your manual update)
    @Mapping(target = "id", ignore = true)
    void updateEntity(BookRequest request, @MappingTarget BookEntity book);
}