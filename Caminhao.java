// Caminhao.java
public class Caminhao extends Veiculos {

    public Caminhao(String marca, String modelo, int ano) {
        super(marca, modelo, ano);
    }

    @Override
    public void acelerar() {
        // Exemplo: "[Modelo] [Marca] está engrenando a próxima marcha e acelerando lentamente."
        System.out.println(getModelo() + " " + getMarca() +
                           " está engrenando a próxima marcha e acelerando lentamente.");
    }
}