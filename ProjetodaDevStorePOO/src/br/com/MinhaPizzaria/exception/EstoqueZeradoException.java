package br.com.MinhaPizzaria.exception;

public class EstoqueZeradoException extends Exception{
    public EstoqueZeradoException(String mensagem){
        super(mensagem);
    }
public EstoqueZeradoException(String mensagem,Throwable causa){
    super(mensagem, causa);
}
}