package com.rekahdo.library_management_system.enums;

import lombok.Getter;

@Getter
public enum Command {

    UNKNOWN("", "", State.UNKNOWN),
    COMMAND("/c", "View Program Commands", State.COMMAND),
    DASHBOARD("/m", "Head To Main Screen", State.END),
    LOGOUT("/l", "Logout Of Account", State.LOGOUT),
    RESTART("/r", "Restart Operation", State.RESTART),
    EXIT("/x", "Exit The Program", State.EXIT);

    final String command;
    final Integer code;
    final String action;
    final State state;

    Command(String command, String action, State state) {
        this.command = command;
        this.code = state.getCode();
        this.action = action;
        this.state = state;
    }
}
