package com.rekahdo.library_management_system.enums;

import com.rekahdo.library_management_system.utilities.GenUtil;
import lombok.Getter;

@Getter
public enum State {

    YES(GenUtil.state()),
    NO(GenUtil.state()),
    CANCEL(GenUtil.state()),
    CONFIRM(GenUtil.state()),
    RE_ENTER(GenUtil.state()),
    INVALID(GenUtil.state()),
    UNKNOWN(GenUtil.state()),
    END(GenUtil.state()),
    LOGOUT(GenUtil.state()),
    EXIT(GenUtil.state()),
    RESTART(GenUtil.state()),
    COMMAND(GenUtil.state());

    final Integer code;

    State(Integer code) {
        this.code = code;
    }

}
