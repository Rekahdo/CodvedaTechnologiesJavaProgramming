package com.rekahdo.library_management_system.enums;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

public enum BookStatus {

    REQUESTED("s1"),
    BORROWED("s2"),
    RETURNED("s3");

    public final String code;

    BookStatus(String code) {
        this.code = code;
    }

    public static BookStatus findById(String id){
        Optional<BookStatus> optional = Arrays.stream(BookStatus.values())
                .filter(status -> Objects.equals(status.code, id))
                .findFirst();
        return optional.orElse(null);
    }

    public static BookStatus findByName(String name){
        Optional<BookStatus> optional = Arrays.stream(BookStatus.values())
                .filter(status -> status.name().equalsIgnoreCase(name))
                .findFirst();
        return optional.orElse(null);
    }

}
