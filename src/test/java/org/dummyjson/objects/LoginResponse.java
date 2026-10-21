package org.dummyjson.objects;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponse {

    private int id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String gender;
    private String image;
    private String accessToken;
    private String refreshToken;
}
