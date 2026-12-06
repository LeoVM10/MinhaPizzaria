package br.com.MinhaPizzaria.model;

import br.com.MinhaPizzaria.interfaces.Promocional;

public class Pizza extends Produto implements Promocional{
    private String tamanho;
    private String borda;
    private double descontoPercentual;

public Pizza (int codigo, String nome, double PrecoComun, int valoresdeEstoque, String tamanho, String borda){
    super(codigo, nome, PrecoComun, valoresdeEstoque);
    this.tamanho = (tamanho != null && tamanho.trim().isEmpty()) ? tamanho.trim(): "M";
    this.borda = (borda != null && borda.trim().isEmpty()) ? borda.trim(): "Tradicional";
    this.descontoPercentual = 0.0;
  }
public String getTamanho(){
    return tamanho;
}
public void setTamanho(String tamanho){
     if (tamanho != null && !tamanho.trim().isEmpty()) {
        this.tamanho = tamanho.trim();
     }
    }
public String getBorda(){
    return borda;
}
public void setBorda(String borda){
    if (borda != null && !borda.trim().isEmpty()) {
        this.borda = borda.trim();
    }
     }
public double getdescontopercentual() {
    return descontoPercentual;
     }
     @Override
     public void aplicarDesconto(double percentual){
        if (percentual >= 0 && percentual <= 50) {
            this.descontoPercentual = percentual;
     }
    }
    @Override 
    public double calcularPrecoFinal() {
        double percentual = descontoPercentual;
        if (percentual == 0 && getvaloresdeEstoque() > 20) {
         percentual = 10.0;
        
         }
          return getPrecoComun() * (1.0 - (percentual / 100.0));

        }
        public String formatoParaArquivo() {
            return String.format("%d;PIZZA;%s;%.2f;%d;%s;%s",
            getCodigo(), getNome(), getPrecoComun(),getvaloresdeEstoque(), tamanho, borda);

        }
        @Override
        public String obterFicha(){
           return String.format(" | Tam: %-3s Borda: %-11s (Desc: %.0f%%)",
           tamanho,borda, descontoPercentual); 
         }
         }