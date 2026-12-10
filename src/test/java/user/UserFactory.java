package user;

import utils.PropertyReader;

public class UserFactory {
    public static User withAdminPermission() {
        return new User(
                PropertyReader.getProperty("saucedemo.user"),
                PropertyReader.getProperty("saucedemo.password")
        );
    }

    public static User LockedUser() {
        return new User(
                PropertyReader.getProperty("saucedemo.locked"),
                PropertyReader.getProperty("saucedemo.password")
        );
    }
}
