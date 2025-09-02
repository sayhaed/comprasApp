package com.sayhaed.comprasapp.exception;

public class ProductoYaExisteException extends RuntimeException{
    public ProductoYaExisteException(String mensaje){
        super(mensaje);
    }
}
