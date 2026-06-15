package me.dmddo.springdeveloper.service;

import lombok.RequiredArgsConstructor;
import me.dmddo.springdeveloper.dao.User;
import me.dmddo.springdeveloper.dto.AddUserRequest;
import me.dmddo.springdeveloper.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private  final BCryptPasswordEncoder bCryptPasswordEncoder;

    public Long save(AddUserRequest dto) {
        return userRepository.save(User.builder()
                        .email(dto.getEmail())
                        .nickname(dto.getNickname())
                        .password(bCryptPasswordEncoder.encode(dto.getPassword()))
                        .build()).getId();
    }
}
