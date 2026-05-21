package bd.edu.seu.finalproject.models;

public class UserSession {

    private static String firstName;
    private static String lastName;
    private static String email;

    public UserSession( String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public UserSession(String email) {
        this.email = email;
    }

    public static String getFullName() {
        return firstName ;
    }

    public static void setFirstName(String firstName) {
        UserSession.firstName = firstName;
    }

    public static String getEmail() {
        return email;
    }

    public static void setEmail(String email) {
        UserSession.email = email;
    }
}
