public class LoginSecurity {

    // Static variable
    static int maxAttempts;

    // Instance variables
    String username;
    int loginAttempts = 0;
    boolean locked = false;

    // Static block
    static {
        maxAttempts = 3;
        System.out.println("Login Security Policy Loaded!");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
        System.out.println("----------------------------");
    }

    // Constructor
    LoginSecurity(String username) {
        this.username = username;
    }

    // Static method to check login eligibility
    static boolean isEligible(LoginSecurity user) {
        return !user.locked && user.loginAttempts < maxAttempts;
    }

    // Login method
    void login(String enteredPassword, String correctPassword) {

        if (!isEligible(this)) {
            System.out.println(username + " account is locked!");
            return;
        }

        if (enteredPassword.equals(correctPassword)) {
            System.out.println(username + " Login Successful!");
        } else {
            loginAttempts++;

            System.out.println(username + " Wrong Password!");
            System.out.println("Attempts: " + loginAttempts);

            if (loginAttempts == maxAttempts) {
                locked = true;
                System.out.println(username + " Account Locked!");
            }
        }
    }

    public static void main(String[] args) {

        LoginSecurity user1 = new LoginSecurity("Rithun");
        LoginSecurity user2 = new LoginSecurity("Arun");

        System.out.println("\nUser 1:");

        user1.login("1234", "1234");

        System.out.println("\nUser 2:");

        user2.login("1111", "9999");
        user2.login("2222", "9999");
        user2.login("3333", "9999");

        System.out.println("\nFinal Login Status:");

        System.out.println("Rithun Eligible: " + isEligible(user1));
        System.out.println("Arun Eligible: " + isEligible(user2));
    }
}