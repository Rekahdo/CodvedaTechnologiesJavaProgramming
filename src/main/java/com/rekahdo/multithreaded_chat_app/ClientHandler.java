package com.rekahdo.multithreaded_chat_app;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.time.LocalDateTime;

// This class is a thread and will always stay alive unless client exit
public class ClientHandler implements Runnable{

    private final Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;
    private final String ip;
    private final int port;
    private String username;

    public ClientHandler(Socket socket) {
        this.socket = socket;

        // Get the connected connection details
        ip = socket.getInetAddress().getHostAddress();
        port = socket.getPort();
        LocalDateTime time = LocalDateTime.now();

        // Print on the Server
        System.out.printf("Connected Client\n\tADDRESS: %s:%d\n\tTIME: %s\n\n", ip, port, time);
    }

    private void userSendsChat(){
        String chat;
        try {
            while (true){
                if((chat = reader.readLine()) != null){
                    ChatServer.broadcast("[%s]: %s".formatted(username.toUpperCase(), chat), this);
                }
            }
        } catch (IOException e) {
            disconnected();
            ChatServer.broadcast("[SERVER]: %s left the chat".formatted(username), this);
        }
    }

    public void sendNotificationToClient(String notification){
        // write to the server so the client who is connected to this socket can read the line
        writer.println(notification);
    }

    private void disconnected(){
        System.out.printf("Disconnected Client: %s%d\n\n", ip, port);
        ChatServer.remove(this);
    }

    @Override
    public void run() {
        try {
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new PrintWriter(socket.getOutputStream(), true);

            // client username be received here
            username = reader.readLine();

            // Notification message to be sent to all clients except the client connected to THIS socket
            String message = "[SERVER]: %s joined the chat".formatted(username);

            // This socket is the sender, don't sender to the client who is connected to this socket
            ChatServer.broadcast(message, this);

            // Continue looping to read and broadcast user's chat
            userSendsChat();

        } catch (IOException e) {
            disconnected();
        }finally {
            try {
                writer.close(); reader.close(); socket.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
