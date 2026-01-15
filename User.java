public class User {
    String username;
    String password;
    String name;

    User(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
    }

    boolean login(String u, String p) {
        return username.equals(u) && password.equals(p);
    }

    void updateProfile(String newName) {
        name = newName;
        System.out.println("Profile Updated Successfully!");
    }

    void updatePassword(String newPass) {
        password = newPass;
        System.out.println("Password Updated Successfully!");
    }
}
