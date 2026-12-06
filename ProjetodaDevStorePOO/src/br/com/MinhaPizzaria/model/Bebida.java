package br.com.MinhaPizzaria.model;

public class Bebida extends Produto {
     private int VolumeM1;
    
     public Bebida(int codigo, String nome, double precoComun, int valoresdeEstoque, int VolumeM1){
        super(codigo, nome, precoComun, valoresdeEstoque);
        this.VolumeM1 = Math.max(0, VolumeM1);
     }

public int getVolumeM1(){
    return VolumeM1;
     } 
     public void setVolumeM1(int VolumeM1) {
        if (VolumeM1 >= 0) {
       this.VolumeM1 = VolumeM1;
        }
      }
      @Override 
      public double calcularPrecoFinal() {
          return getPrecoComun();
      }
       @Override
        public String formatarParaArquivo() {
             return String.format("%d;BEBIDA;%s;%.2f;%d;%d", 
               getCodigo(), getNome(), getPrecoComun(), getvaloresdeEstoque(), VolumeM1);
        }
    @Override
    public String obterFicha() {
         return String.format(" Codigo: %d | Nome: %-20s | Preço: R$ %.2f | Estoque: %d | Volume: %d ml",
            getCodigo(), getNome(), calcularPrecoFinal(), getvaloresdeEstoque(), VolumeM1);
    }
}