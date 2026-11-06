package org.dummyjson.objects.response;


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
    private String token;
    private String refreshToken;

    public LoginResponse(int id, String username, String email, String firstName, String lastName, String gender, String image, String token, String refreshToken) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.image = image;
        this.token = token;
        this.refreshToken = refreshToken;
    }
}
