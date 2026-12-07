package String;

public class LoginExample {
    public static void main(String[] args) {

        String userName = "  Mauli  ";
        String password = "@Mauli0204";

        // Remove unnecessary leading and trailing spaces.
        userName = userName.trim();


        // Validate username

        if (userName.isEmpty()){
            System.out.println("Username cannnot be empty");
        }

        else if (userName.equalsIgnoreCase("Mauli") && password.equals("@Mauli0204")){

            System.out.println("Login Sucesssfully");
        }

        else{
            System.out.println("Invalid Credential ");
        }
    }
}
