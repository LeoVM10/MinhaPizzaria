package br.com.MinhaPizzaria.exception;

public class CodigoInvalidoException extends Exception {
    public CodigoInvalidoException(String mensagem){
        super(mensagem);
    }
}