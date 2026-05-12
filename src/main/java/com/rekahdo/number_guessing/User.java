package com.rekahdo.number_guessing;

public class User {

    private final String name;
    private Integer wins = 0;
    private Integer loses = 0;
    private Integer guessed = 0;

    public User(String name) {
        this.name = name.toUpperCase();
    }

    public void gameWon() {
        wins += 1;
        guessed = 0;
    }

    public void gameLost() {
        guessed = 0;
        loses += 1;
    }

    public void correctGuess() {
        guessed += 1;
    }

    public String getName() {
        return name;
    }

    public Integer getWins() {
        return wins;
    }

    public Integer getLoses() {
        return loses;
    }

    public Integer guessCount() {
        return guessed;
    }
}
