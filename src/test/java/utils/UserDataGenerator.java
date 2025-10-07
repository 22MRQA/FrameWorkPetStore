package utils;

import requestDTO.RequestUserDTO;

public class UserDataGenerator {
    public static RequestUserDTO generateRandomUser() {
        int id = (int) (System.currentTimeMillis() / 1000);
        String username = "user_" + id;
        return new RequestUserDTO(
                id,
                username,
                "Test",
                "User",
                username + "@example.com",
                "password123",
                "+380991112233",
                1
        );
    }
}
