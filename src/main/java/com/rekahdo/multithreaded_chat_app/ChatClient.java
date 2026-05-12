package com.rekahdo.multithreaded_chat_app;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    private static final String message = "message: ";

    public static void start(){
        try{
            Socket socket = new Socket(ChatServer.HOSTNAME, ChatServer.PORT);
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            Scanner scanner = new Scanner(System.in);

            System.out.println("Connected to server");
            System.out.print("Enter Username: ");
            String name = scanner.nextLine();

            // Send Username to Server
            writer.println(name);

            listenForServerMessages(reader);

            // listens for users input
            while (true){
                printEnterMessage();
                String chat = scanner.nextLine();
                writer.println(chat);
            }

        } catch (IOException e) {
            System.out.println("Server not Connected");
        }
    }

    private static void listenForServerMessages(BufferedReader reader){
        // listen for any message sent from the server
        Thread.ofVirtual().start(() -> {
            try {
                String message;
                while ((message = reader.readLine()) != null){
                    // Replace the last line with the server message
                    System.out.println("\r" + message);

                    // reprint the enter message
                    printEnterMessage();
                }
            } catch (IOException e) {
                System.out.println("\rServer Disconnected");
            }finally{
                try {
                    reader.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    private static void printEnterMessage(){
        System.out.printf("%s", message);
    }

    static void main() {
        start();
    }

}
