package com.ahmbilgili.library.dto;
import com.ahmbilgili.library.entity.Author;


// now you can call
// AuthorResponse.from(author)
// instead of new AuthorResponse(author.getId(), author.getName())

public record AuthorResponse(Long id, String name) {
    public static AuthorResponse from (Author author) {
        return new AuthorResponse(author.getId(), author.getName());
    }
}
