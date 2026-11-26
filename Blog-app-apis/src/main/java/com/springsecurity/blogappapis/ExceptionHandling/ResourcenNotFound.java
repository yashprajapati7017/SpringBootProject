package com.springsecurity.blogappapis.ExceptionHandling;

public class ResourcenNotFound extends RuntimeException {

    private String Resource;
    private int id;

    public ResourcenNotFound(String username, int UserId) {

        super(username + " with id " + UserId + " not found");

        this.Resource=username;
        this.id=UserId;
    }

}
