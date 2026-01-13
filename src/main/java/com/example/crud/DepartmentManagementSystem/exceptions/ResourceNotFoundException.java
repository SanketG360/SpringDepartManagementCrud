package com.example.crud.DepartmentManagementSystem.exceptions;


public class ResourceNotFoundException  extends RuntimeException{
    public ResourceNotFoundException(String message){
        super(message);
    }

}
