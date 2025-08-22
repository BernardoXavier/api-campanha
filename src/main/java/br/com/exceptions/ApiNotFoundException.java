package br.com.exceptions;

public class ApiNotFoundException extends RuntimeException{

    public ApiNotFoundException(String mensagem){
        super(mensagem);
    }
}
