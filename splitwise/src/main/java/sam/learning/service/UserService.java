package sam.learning.service;

import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import sam.learning.model.User;
import sam.learning.repository.UserRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    public User createUser(User user) {

        //hash the password
        String password = passwordEncoder.encode(user.getPassword());
        //create new user

        user.setPassword(password);
        //save
        return userRepository.save(user);
    }

    public List<User> getUsers(List<Long> memberIds) {
        return userRepository.findAllById(memberIds);
    }

    public User getUser(Long createByUserId) {
        return userRepository.findById(createByUserId).orElse(null);
    }
}
