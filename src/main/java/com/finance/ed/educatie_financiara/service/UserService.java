package com.finance.ed.educatie_financiara.service;

import com.finance.ed.educatie_financiara.api.dto.CreateUserDTO;
import com.finance.ed.educatie_financiara.domain.User;
import com.finance.ed.educatie_financiara.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {


    private final UserRepository userRepository;


    public void createUser(CreateUserDTO createUserDTO){

        User user = new User();
        user.setId(UUID.randomUUID());
        user.setFirstName(createUserDTO.getFistName());
        user.setLastName(createUserDTO.getLastName());
        user.setEmail(createUserDTO.getEmail());
        user.setPassword(createUserDTO.getPassword());
        user.setRoles("USER");

        userRepository.save(user);
    }
}
