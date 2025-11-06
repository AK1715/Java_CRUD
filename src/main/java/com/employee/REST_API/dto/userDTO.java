package com.employee.REST_API.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class userDTO {
    private Long id;

    private String name;

    private String email;

    private String password;

}
