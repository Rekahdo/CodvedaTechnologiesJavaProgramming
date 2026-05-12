package com.rekahdo.number_guessing;

import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.Scanner;

public class NumberGuessing {

    private static final Scanner scanner = new Scanner(System.in);
    private static User user;
    private static final Random random = new Random();
    private static int randomNum = 0;
    private static Level level = Level.EASY;
    private static final int start = 1;
    private static int chance = level.chances;
    private static final int END_GAME = -1;
    private static final int EXIT_GAME = -2;
    private static final int INVALID_INPUT = -3;

    private static void lunchGame() {
        System.out.println("\ngame lunched 🚀🚀🚀".toUpperCase());
        login();
    }

    private static void login() {
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();
        user = new User(username);

        System.out.printf("\nHello %s, 🎯 Welcome to the Simple Number Guessing Game!\n", user.getName());
        instructions();
        menu();
    }

    private static void instructions(){
        delimeter();
        System.out.println("\nGame Instructions".toUpperCase());
        System.out.printf("💚 Starting Game: %sLevel: %s. You have '%d' chance left \n", "\t".repeat(1), level.name(), level.chances);
        System.out.printf("🎲 Make a Guess: %sYou have to guess the correct numbers been generated.\n", "\t".repeat(1));
        System.out.printf("""
                        ✅ Correct Guess:%sWhen you guess correctly, your chances to keep guessing increases \
                        \n%sand a new number to guess is generated. Note, the increase is dependant \
                        \n%son the difficulty level you set.
                        """,
                "\t".repeat(1), "\t".repeat(5), "\t".repeat(5));

        System.out.printf("🔄 Keep Playing: %sAs long as you still have chances left, the game continues.\n",
                "\t".repeat(1));

        System.out.printf("🥳 Win: %sYou win the game when you make %s\n",
                "\t".repeat(3), String.format((level.winLimit <= 1 ? "'%d' correct guess." : "'%d' correct guesses."), level.winLimit));

        System.out.printf("❌ Lose: %sYou lose the game when you run out of chances.\n",
                "\t".repeat(3));
        delimeter();
    }

    private static void menu() {
        int choice = 0;
        
        while (true){
            System.out.println("\nGame Menu".toUpperCase());
            System.out.println("1. Start Game ▶️");
            System.out.println("2. Settings 🛠️");
            System.out.println("3. View Record 🏆");
            System.out.println("4. Exit Game ❌");
            System.out.print("Answer: ");
            choice = scanAnswer(4);

            if(choice == 0) continue;
            switch (choice){
                case 1: startGame(); break;
                case 2: settings(); break;
                case 3: record(); break;
                case 4: exitGame(); break;
                default: break;
            }
            
            break;
        }
    }

    private static void settings(){
        delimeter();
        int choice = 0;
        
        while (true){
            System.out.println("\nSet Difficulty Level".toUpperCase());
            System.out.println("1. Easy");
            System.out.println("2. Normal");
            System.out.println("3. Hard");
            System.out.print("Answer: ");
            choice = scanAnswer(3);

            if(choice == 0) continue;
            switch (choice){
                case 1: setEasy(); break;
                case 2: setNormal(); break;
                case 3: setHard(); break;
                default: break;
            }

            break;
        }

        System.out.println("Level Set: " + level.name());
        delimeter();
        menu();
    }

    private static void setEasy(){
        level = Level.EASY;
    }

    private static void setNormal(){
        level = Level.NORMAL;
    }

    private static void setHard(){
        level = Level.HARD;
    }

    private static void record(){
        delimeter();
        System.out.printf("\n%s [Wins: %d, Loses: %d]\n",
                "record status".toUpperCase(), user.getWins(), user.getLoses());
        delimeter();

        menu();
    }

    // Checks if the entered value is among the choice
    private static int scanAnswer(int max){

        // Confirm that int is the value entered
        if(!scanner.hasNextInt()){
            System.out.println("Error: Invalid input type! Numbers only");
            scanner.nextLine();
            return 0;
        }

        //  Confirm user input is among the options
        int choice = scanner.nextInt();
        if(choice < 1 || choice > max) {
            System.out.println("Error: Invalid choice");
            return 0;
        }

        return choice;
    }

    private static void startGame(){
        delimeter(false);
        System.out.println("\ngame started 🎮🎮🎮".toUpperCase());
        System.out.printf("Difficulty Level: %s".toUpperCase(), level.name());
        System.out.println("\nEnter letter 'O' to end the game, letter 'X' to exit the game".toUpperCase());
        scanner.nextLine();

        chance = level.chances;
        generate();

        while (true){
            if(user.guessCount() == level.winLimit) {
                wonGame(); break;
            }

            if(chance == 0) {
                lostGame(); break;
            }

            delimeter(true, true);
            System.out.printf("GUESS NUMBER BETWEEN: [%d - %d]", start, level.stop);
            System.out.printf("\nSTATUE: [Chances Left: %d, Guessed: %d / %d]", chance, user.guessCount(), level.winLimit);
            System.out.print("\nAnswer: ");

            int answer = analyzeInput();
            switch (answer){
                case END_GAME: endGame(); break;
                case EXIT_GAME: exitGame(); break;
            }

            if(List.of(END_GAME, EXIT_GAME).contains(answer))
                break;
        }

        delimeter();
    }

    // Checks if the entered value is a number
    private static int analyzeInput(){
        String value = "";
        if(scanner.hasNextLine()){
            value = scanner.nextLine();
            if(Objects.equals(value.toLowerCase(), "o"))
                return END_GAME;
            else if(Objects.equals(value.toLowerCase(), "x"))
                return EXIT_GAME;
        }

        int userGuess;
        try{
            userGuess = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            wrongAnswer();
            System.out.println("Invalid Input Type ❌.");
            return INVALID_INPUT;
        }

        if(!Objects.equals(userGuess, randomNum)){
            wrongAnswer();

            if(userGuess < randomNum)
                System.out.printf("Too Low ❌.%s\n", chance >= 1 ? percentage(userGuess) : "");
            else
                System.out.printf("Too High ❌.%s\n  ", chance >= 1 ? percentage(userGuess) : "");
        }else{
            correctAnswer();
            System.out.println("Guessed Correctly ✅");

            if (chance > 1 && user.guessCount() != level.winLimit ) {
                generate();
                System.out.printf("Chances increased by '%d' and new number generated\n", level.increase);
            }
        }

        return userGuess;
    }

    private static String percentage(int guess){
        int per = (int) (((double) guess / randomNum) * 100);
        return String.format(" You are %d%% there", per);
    }

    private static void wonGame(){
        System.out.println("\nYou correctly guessed all ✅. YOU HAVE WON THE GAME 🥳🎉.".toUpperCase());
        System.out.println("YOU DESERVE THIS CAKE. ENJOY Buddy 🎂🙂".toUpperCase());
        System.out.printf("[Chances Left: %d, Guess Count: %d]\n", chance, user.guessCount());
        user.gameWon();
        replay();
    }

    private static void lostGame(){
        System.out.printf("\nYou have lost the game because you FAILED to make %s. 😜",
                String.format((level.winLimit <= 1 ? "'%d' correct guess" : "'%d' correct guesses"), level.winLimit));
        System.out.printf("\n[Number: %d, Chances Left: %d, Guess Count: %d]\n", randomNum, chance, user.guessCount());
        user.gameLost();
        replay();
    }

    private static void endGame(){
        delimeter();
        System.out.println("\ngame ended".toUpperCase());
        delimeter();

        menu();
    }

    private static void exitGame(){
        delimeter(false);
        System.out.println("\ngame exited".toUpperCase());
        scanner.close();
    }

    private static void wrongAnswer(){
        chance -= 1;
    }

    private static void correctAnswer(){
        chance += level.increase;
        user.correctGuess();
    }

    private static void generate(){
        randomNum = random.nextInt(start, level.stop);
    }

    private static void replay(){
        int choice = 0;

        while (true){
            System.out.println("1. Replay Game");
            System.out.println("2. Go to Menu");
            System.out.println("3. Exit Game");
            System.out.print("Answer: ");
            choice = scanAnswer(3);

            if(choice == 0) continue;
            switch (choice){
                case 1: startGame(); break;
                case 2: menu(); break;
                case 3: exitGame(); break;
                default: break;
            }

            break;
        }
    }

    private static void delimeter(boolean single, boolean small){
        String delimeter = small ? "=".repeat(50) : "=".repeat(100);
        if(single)
            System.out.printf("\n%s\n", delimeter);
        else {
            System.out.printf("\n%s", delimeter);
            System.out.printf("\n%s\n", delimeter);
        }
    }

    private static void delimeter(boolean single){
        delimeter(single, false);
    }

    private static void delimeter(){
        delimeter(true, false);
    }

    public static void main(String[] args) {
        lunchGame();
    }
}
