package com.chiranjivi.CRUDUsingJPA.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;

@Getter
@Setter
@Data
public class RegisterUser {
    private String email;
    private String password;
    private HashSet<String> roleName;
}

