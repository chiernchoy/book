package com.example.demo.mapper;

import com.example.demo.domain.BookEntity;
import com.example.demo.dto.BookRequest;
import com.example.demo.dto.BookResponse;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-30T10:42:33+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class BookMapperImpl implements BookMapper {

    @Override
    public BookEntity toEntity(BookRequest request) {
        if ( request == null ) {
            return null;
        }

        BookEntity bookEntity = new BookEntity();

        bookEntity.setTitle( request.getTitle() );
        bookEntity.setAuthor( request.getAuthor() );
        bookEntity.setYearPublished( request.getYearPublished() );

        return bookEntity;
    }

    @Override
    public BookResponse toResponse(BookEntity book) {
        if ( book == null ) {
            return null;
        }

        BookResponse bookResponse = new BookResponse();

        return bookResponse;
    }

    @Override
    public List<BookResponse> toResponses(List<BookEntity> books) {
        if ( books == null ) {
            return null;
        }

        List<BookResponse> list = new ArrayList<BookResponse>( books.size() );
        for ( BookEntity bookEntity : books ) {
            list.add( toResponse( bookEntity ) );
        }

        return list;
    }

    @Override
    public List<BookEntity> toEntities(List<BookRequest> requests) {
        if ( requests == null ) {
            return null;
        }

        List<BookEntity> list = new ArrayList<BookEntity>( requests.size() );
        for ( BookRequest bookRequest : requests ) {
            list.add( toEntity( bookRequest ) );
        }

        return list;
    }

    @Override
    public void updateEntity(BookRequest request, BookEntity book) {
        if ( request == null ) {
            return;
        }

        book.setTitle( request.getTitle() );
        book.setAuthor( request.getAuthor() );
        book.setYearPublished( request.getYearPublished() );
    }
}
