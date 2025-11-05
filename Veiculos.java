// Veiculo.java
public abstract class Veiculos {
    private String marca;
    private String modelo;
    private int ano;

    public Veiculos(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    // METODOS CONCRETOS QUE EXIGEM VEICULOS
    public void exibirDetalhes() {
      System.out.println("Marca do carro:" + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }

    // METODO ABSTRADO QUE OBRIGA AS SUBCLASSES A IMPLEMENTAR 
    public abstract void acelerar();
}
