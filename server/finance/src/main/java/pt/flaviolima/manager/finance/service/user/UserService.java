package pt.flaviolima.manager.finance.service.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.repository.UserRepository;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<UserModel> getUserById(long id) {

        UserModel userModel = userRepository.findById(id);
        if (userModel == null){
            return Optional.empty();
        }
        return Optional.of(userModel);
    }

    public UserModel registerUser(String username, String email, String password) {
        UserModel userModel = userRepository.findByEmail(email);

        if (userModel != null) {
            throw new EmailAlreadyInUseException("Email already in use");

        }
        userModel = new UserModel();
        userModel.setUsername(username);
        userModel.setEmail(email);
        userModel.setPasswordHash(passwordEncoder.encode(password));
        userModel = userRepository.save(userModel);

        return userModel;
    }

    public UserModel getUserByEmailAndPassword(String email, String password) {
        UserModel userModel = userRepository.findByEmail(email);

        if (userModel == null) {
            throw new EmailNotFoundException("Email not found");
        }

        String passwordHash = userModel.getPasswordHash();

        if (!passwordEncoder.matches(password, passwordHash)) {
            throw new InvalidPasswordException("Password is not correct");
        }
        return userModel;
    }



}
