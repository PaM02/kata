package com.test.kata_backend.service;

import com.test.kata_backend.constants.Messages;
import com.test.kata_backend.dto.request.UserRequest;
import com.test.kata_backend.dto.response.UserResponse;
import com.test.kata_backend.entity.UsersEntity;
import com.test.kata_backend.exception.ConflictException;
import com.test.kata_backend.mapper.UserMapper;
import com.test.kata_backend.repository.UserSearchRepository;
import com.test.kata_backend.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UsersRepository usersRepository;
    private final UserSearchRepository userSearchRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Transactional
    public void create(UserRequest request) {
        if (usersRepository.findByUsername(request.username()).isPresent()) {
            throw new ConflictException(Messages.USERNAME_EXISTS);
        }
        if (usersRepository.findByEmail(request.email()).isPresent()) {
            throw new ConflictException(Messages.EMAIL_EXISTS);
        }

        UsersEntity user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.password()));
        usersRepository.save(user);

        // Indexation pour la recherche (sans le mot de passe)
        userSearchRepository.save(userMapper.toDocument(user));
    }

    /** Recherche dans Elasticsearch par nom d'utilisateur. */
    public List<UserResponse> searchByUsername(String username) {
        return userMapper.toResponseList(userSearchRepository.findByUsername(username));
    }
}
