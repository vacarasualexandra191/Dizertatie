package com.finance.ed.educatie_financiara.api.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class CreateUserDTO implements Serializable {

    private String fistName;
    private String lastName;
    private String email;
    private String password;
}
