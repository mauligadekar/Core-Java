package Java8Features.OptionalClass7;

import java.util.Optional;

public class OptionalExample {

    public static String getEmail() {
        return "mauli@gmail.com";
    }

    public static void main(String[] args) {

        Optional<String> email = Optional.ofNullable(getEmail());
        String result = email
                .filter(e -> e.contains("@"))
                .orElse("Invalid Email");

        System.out.println(result);
    }
}
