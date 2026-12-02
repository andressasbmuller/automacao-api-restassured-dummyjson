package com.dummyjson.objects.response;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class StatusResponse {

    private String status;
    private String message;
    private String method;

    public StatusResponse(String status, String message, String method) {
        this.status = status;
        this.message = message;
        this.method = method;
    }
}
