package com.rekahdo.library_management_system.enums;

import lombok.Getter;

@Getter
public enum Page {

    NEXT(1),
    NEXT_PREV(2),
    PREV(3);

    final Integer code;

    Page(Integer code) {
        this.code = code;
    }

}
