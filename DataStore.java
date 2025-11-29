package services;

import java.util.ArrayList;
import models.*;

public class DataStore {
    public static ArrayList<User> users = new ArrayList<>();
    public static ArrayList<Recipe> recipes = new ArrayList<>();

    static {
        // Default users
        users.add(new Admin("admin", "123"));
        users.add(new Student("raj", "000"));

        // Default recipes
        recipes.add(new Recipe("Butter Chicken",
                "Chicken, Butter, Cream, Spices",
                "1. Marinate chicken\n2. Cook in butter\n3. Add cream and simmer"));
        recipes.add(new Recipe("Pasta Alfredo",
                "Pasta, Cream, Cheese, Garlic",
                "1. Boil pasta\n2. Make white sauce\n3. Mix and serve"));
    }

    public static User login(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }
}
