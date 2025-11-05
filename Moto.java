// Moto.java
public class Moto extends Veiculos {

    public Moto(String marca, String modelo, int ano) {
        super(marca, modelo, ano);
    }

    @Override
    public void acelerar() {
        // Exemplo: "[Modelo] [Marca] está acelerando e empinando a roda dianteira!"
        System.out.println(getModelo() + " " + getMarca() +
                           " está acelerando e empinando a roda dianteira!");
    }
}