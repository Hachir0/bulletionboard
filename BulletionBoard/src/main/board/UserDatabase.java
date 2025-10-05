package main.board;

import java.io.*;
import java.util.*;

public class UserDatabase {
    private static Map<String, String> users = new HashMap<>();

    public static void loadUsers(String path) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(":", 2);
                if (parts.length == 2) {
                    users.put(parts[0].trim(), parts[1].trim());
                }
            }
        }
    }

    public static boolean authenticate(String login, String password) {
        return password.equals(users.get(login));
    }
}
