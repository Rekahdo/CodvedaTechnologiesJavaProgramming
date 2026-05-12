package com.rekahdo.library_management_system.exceptions;

import com.rekahdo.library_management_system.enums.Status;

public class ResourceNotFoundException extends RuntimeException {

    protected static Status status = Status.NOT_FOUND;
    protected static Integer code = status.getCode();
    protected static String name = status.name();

    public ResourceNotFoundException(int id) {
        super("%d - Resource ID '%d' - %s".formatted(code, id, name));
    }

    public ResourceNotFoundException() {
        super("%d - Resource - %s".formatted(code, name));
    }

}
