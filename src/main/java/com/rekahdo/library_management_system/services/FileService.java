package com.rekahdo.library_management_system.services;

import com.rekahdo.library_management_system.dtos.UserDto;
import com.rekahdo.library_management_system.entities.User;
import com.rekahdo.library_management_system.mappers.UserMapper;
import com.rekahdo.library_management_system.repos.UserRepo;

import java.io.*;
import java.util.List;
import java.util.Optional;

public class FileService {

    private static final File file = new File("src/main/java/com/rekahdo/library_management_system/files/access.txt");
    private static final String strUsername = "username:";

    public static void loginUser(String username) throws IOException {
        try(BufferedReader reader = new BufferedReader(new FileReader(file));
            BufferedWriter writer = new BufferedWriter(new FileWriter(file))){

            List<String> lines = reader.lines().toList();
            if(lines.isEmpty()) {
                writer.write("%s%s\n".formatted(strUsername, username));
                return;
            }

            lines.forEach(line -> {
                try {
                    line = line.contains(strUsername) ?
                            "%s%s\n".formatted(strUsername, username) : line;
                    writer.write(line);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }

    public static void logoutUser() throws IOException {
        try(BufferedReader reader = new BufferedReader(new FileReader(file));
            BufferedWriter writer = new BufferedWriter(new FileWriter(file))){

            List<String> lines = reader.lines().toList();
            if(lines.isEmpty()) return;

            lines.forEach(line -> {
                try {
                    if(line.contains(strUsername)) {
                        writer.write("%s".formatted(strUsername));
                    }else {
                        writer.write(line);
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }

    public static Optional<UserDto> loggedUser() throws IOException {
        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            List<String> lines = reader.lines().toList();

            String username = lines.stream()
                    .filter(line -> line.contains(strUsername))
                    .findFirst()
                    .map(line -> line.substring(strUsername.length()))
                    .orElse(null);

            Optional<User> optional = UserRepo.getInstance().findByUsername(username);
            return optional.map(UserMapper.getInstance()::toDto);
        }
    }

}
