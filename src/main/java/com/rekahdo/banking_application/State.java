package com.rekahdo.banking_application;

public enum State {

    YES(Utility.stateGen()),
    NO(Utility.stateGen()),
    CANCEL(Utility.stateGen()),
    CONFIRM(Utility.stateGen()),
    RE_ENTER(Utility.stateGen()),
    INVALID(Utility.stateGen());

    final Integer code;

    State(Integer code) {
        this.code = code;
    }

}
