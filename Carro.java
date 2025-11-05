// Carro.java
public class Carro extends Veiculos {
    // atributo adicional para tempo de 0 a 100 km/h (em segundos)
    private int tempoZeroACem;

    public Carro(String marca, String modelo, int ano, int tempoZeroACem) {
        super(marca, modelo, ano);
        this.tempoZeroACem = tempoZeroACem;
    }

    @Override
    public void acelerar() {
        // Exemplo: "[Modelo] [Marca] está acelerando de 0 a 100 km/h em X segundos."
        System.out.println(getModelo() + " " + getMarca() +
                           " está acelerando de 0 a 100 km/h em " +
                           tempoZeroACem + " segundos.");
    }
}