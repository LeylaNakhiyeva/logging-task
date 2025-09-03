package org.example.dto;

public class UserCreateResponse {
    int id;
    String status;

    public UserCreateResponse(int id, String status) {
        this.id = id;
        this.status = status;
    }

    @Override
    public String toString() {
        return "UserCreateResponse{id=" + id + ", status='" + status + "'}";
    }
}
