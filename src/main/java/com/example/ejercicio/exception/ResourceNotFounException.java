package com.example.ejercicio.exception;

public class ResourceNotFounException extends RuntimeException{
    public ResourceNotFounException(String message){
        super (message);
    }

}
