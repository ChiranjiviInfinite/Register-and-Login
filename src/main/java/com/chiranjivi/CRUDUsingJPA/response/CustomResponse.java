package com.chiranjivi.CRUDUsingJPA.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class CustomResponse {
    private int status;
    private String error;
    private String message;
    private String path;
}

