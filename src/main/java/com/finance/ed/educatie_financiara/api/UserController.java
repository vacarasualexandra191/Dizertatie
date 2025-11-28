package com.finance.ed.educatie_financiara.api;


import com.finance.ed.educatie_financiara.api.dto.CreateUserDTO;
import com.finance.ed.educatie_financiara.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/user")
    public void createUser(@RequestBody CreateUserDTO requestDTO){

    userService.createUser(requestDTO);


    }
}
