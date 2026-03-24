package NewPackage;

public class Login {

    public boolean authenticate(String username, String password) {
      
        if (username.equals("admin") && password.equals("admin123")) {
            return true;  // Valid login
        }
        return false; // Invalid login
    }
}

