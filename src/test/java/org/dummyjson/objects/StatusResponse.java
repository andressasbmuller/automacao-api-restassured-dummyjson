package org.dummyjson.objects;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StatusResponse {

    private String status;
    private String message;
    private String method;
}
