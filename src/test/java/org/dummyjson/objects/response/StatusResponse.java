package org.dummyjson.objects.response;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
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
