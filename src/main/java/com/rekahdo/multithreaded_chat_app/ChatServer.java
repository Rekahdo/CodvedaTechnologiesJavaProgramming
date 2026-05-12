package com.rekahdo.multithreaded_chat_app;

import java.io.IOException;
import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.Objects;

public class ChatServer {

    public static String HOSTNAME = "localhost";
    public static int PORT = 5000;
    public static ArrayList<ClientHandler> clients;

    public static void start(){
        try(ServerSocket serverSocket = new ServerSocket(PORT)){
            clients = new ArrayList<>();
            System.out.println("Waiting for connections...");

            // Continuously listen for connections
            while (true){

                // Create Runnable ClientHandler for each connection
                ClientHandler clientHandler = new ClientHandler(serverSocket.accept());

                // Save all clients in a list
                clients.add(clientHandler);

                // Thread begin
                Thread.ofVirtual().start(clientHandler);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void remove(ClientHandler client){
        clients.remove(client);
    }

    static void main() {
        start();
    }

    public static void broadcast(String message, ClientHandler sender) {
        // Gets the list of all clients, filter out the sender and send to others
        clients.stream()
                .filter(client -> !Objects.equals(client, sender))
                .forEach(client -> client.sendNotificationToClient(message));
    }

}
