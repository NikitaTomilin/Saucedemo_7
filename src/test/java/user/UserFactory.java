package user;

import utils.PropertyReader;

public class UserFactory {
    public static User withAdminPermission() {
        return new User(
                PropertyReader.getProperty("saucedemo.standardUser"),
                PropertyReader.getProperty("saucedemo.password")
        );
    }

    public static User withLockedOutPermission() {
        return new User(
                PropertyReader.getProperty("saucedemo.locked"),
                PropertyReader.getProperty("saucedemo.password")
        );
    }

    public static User withStandardUser() {
        return new User(
                PropertyReader.getProperty("saucedemo.standardUser"),
                PropertyReader.getProperty("saucedemo.password")
        );
    }
}
