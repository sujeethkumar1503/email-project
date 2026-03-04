package org.example.userservices.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDTO {

    private String firstname;
    private String lastname;
    private String mobilenumber;
    private String email;
    private String city;
    private String state;
    private String zip;

    // getters & setters
}