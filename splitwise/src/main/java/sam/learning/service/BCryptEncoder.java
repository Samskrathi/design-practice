package sam.learning.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class BCryptEncoder implements  PasswordEncoder {

    private final BCryptPasswordEncoder bCryptEncoder = new BCryptPasswordEncoder();

    @Override
    public String encode(String password) {
        return bCryptEncoder.encode(password);
    }

    @Override
    public boolean matches(String plainText, String encodedPassword) {
        return  bCryptEncoder.matches(plainText, encodedPassword);
    }
}
