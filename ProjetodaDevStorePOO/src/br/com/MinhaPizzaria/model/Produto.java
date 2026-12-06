package br.com.MinhaPizzaria.model;

import br.com.MinhaPizzaria.exception.EstoqueZeradoException;
import br.com.MinhaPizzaria.interfaces.Vendavel;
import java.util.Objects;

public abstract class Produto implements Vendavel{
    private int codigo;
    private String nome;
    private double precoComun;
    private int valoresdeEstoque;
 
    public Produto(int codigo, String nome, double precoComun, int valoresdeEstoque){
        this.codigo = codigo;
        this.nome = nome;
        this.precoComun = Math.max(0.0,precoComun);
        this.valoresdeEstoque = Math.max(0, valoresdeEstoque);
    }
    public int getCodigo(){
        return codigo;
    }
   
    public void setCodigo(int codigo){
        this.codigo= codigo;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome){
        if(nome != null && !nome.trim().isEmpty()){
        this.nome= nome.trim();

    }
}
    public double getPrecoComun(){
        return precoComun;
    }
    public void setPrecoComun(double PrecoComun){
        if(PrecoComun>= 0){
            this.precoComun = PrecoComun;
        }
    }
    public int getvaloresdeEstoque(){
        return valoresdeEstoque;
    }  
    public void setvaloresdeEstoque(int valoresdeEstoque){
        if(valoresdeEstoque>= 0){
            this.valoresdeEstoque = valoresdeEstoque;
         }
        }
    public void debitarEstoque(int quantidade) throws EstoqueZeradoException{
        if(quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade para débito deve ser maior que zero.");
         }

        if (quantidade > this.valoresdeEstoque) {
            throw new EstoqueZeradoException(String.format(
                "Estoque insuficiente para '%s'. Solicitado: %d Disponivel: %d",
                nome, quantidade, this.valoresdeEstoque));
        }
    
    this.valoresdeEstoque -= quantidade;
}

public String formatarParaArquivo(){
    return String.format("%d;PRODUTO;%s;%.2f;%d", 
        getCodigo(),getNome(),calcularPrecoFinal(), getvaloresdeEstoque());
}
@Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Produto)) return false;
    Produto produto = (Produto) o;
    return codigo == produto.codigo;
     }
@Override 
public int hashCode() {
        return Objects.hash(codigo);
        
    }
     @Override
     public String toString() {
            return obterFicha();
             }
 }

