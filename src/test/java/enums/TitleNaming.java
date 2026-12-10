package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum TitleNaming {

    PRODUCTS("Products", "Prod", null),
    CARTS("Your Cart", "", null),
    CHECKOUT("Checkout: Your Information", "", null),
    WRONG_CREDENTIALS(null, null,
            "Epic sadface: Username and password do not match any user in this service"),
    EMPTY_PASSWORD(null, null,
            "Epic sadface: Password is required"),
    EMPTY_USERNAME(null, null,
            "Epic sadface: Username is required");

    private final String displayName;
    private final String shortVersion;
    private final String message;
}

