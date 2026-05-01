package App.service;

import App.model.User;
import App.repository.UserRepository;
import org.mindrot.jbcrypt.BCrypt;



public class PasswordChange {

    private final UserRepository userRepository = new UserRepository();

    public boolean updatePassword(User user, String newPassword) {

        if (newPassword == null || newPassword.isBlank()) {
            System.out.println("Password is empty");
            return false;
        }
        if (!PasswordRules.ValidPassword(newPassword)) {
            System.out.println("Password must be at least 8 characters, include 1 uppercase letter and 1 number");
            return false;
        }
        String hashed = BCrypt.hashpw(newPassword, BCrypt.gensalt());

        return userRepository.updatePassword(user.getId(), hashed);
    }
}