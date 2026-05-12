package com.rekahdo.number_guessing;

public enum Level {
    EASY(3, 5, 1, 3),
    NORMAL(2, 10, 3, 4),
    HARD(1, 20, 5, 5);

    final int increase;
    final int stop;
    final int winLimit;
    final int chances;

    Level(int increase, int stop, int winLimit, int chances) {
        this.increase = increase;
        this.stop = stop;
        this.winLimit = winLimit;
        this.chances = chances;
    }
}
