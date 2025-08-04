package com.example.testproject.service;

import com.example.testproject.dto.LoginForm;
import com.example.testproject.dto.RegisterForm;
import com.example.testproject.entity.UserEntity;
import com.example.testproject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Transactional
    public void handleRegister(RegisterForm registerForm) {
        //usernameすでに存在してるか確認
        UserEntity findUser = userRepository.findByUsername(registerForm.getUsername());
        if (findUser != null) {
            throw new IllegalArgumentException("usernameがすでに使われています");
        }

        UserEntity user = new UserEntity();
        user.setUsername(registerForm.getUsername());
        user.setPassword(registerForm.getPassword());

        userRepository.save(user);
    }

    public boolean handleLogin(LoginForm loginForm) {
        UserEntity findUser = findUserByUsernameAndPassword(loginForm.getUsername(), loginForm.getPassword());
        return findUser != null;
    }

    public UserEntity findUserByUsernameAndPassword(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password);
    }
}
