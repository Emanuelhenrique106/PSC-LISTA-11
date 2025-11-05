// SistemaVeiculos.java
public class SistemaVeiculos {
    public static void main(String[] args) {
        // Usando polimorfismo: referências do tipo Veiculo
        Veiculos carro = new Carro("Fiat", "Uno", 2010, 12);
        Veiculos moto = new Moto("Honda", "CBR500R", 2021);
        Veiculos caminhao = new Caminhao("Scania", "R-Series", 2018);

        // Para cada objeto, chamar exibirDetalhes() e acelerar()
        System.out.println("=== CARRO ===");
        carro.exibirDetalhes();
        carro.acelerar();

        System.out.println("\n=== MOTO ===");
        moto.exibirDetalhes();
        moto.acelerar();

        System.out.println("\n=== CAMINHÃO ===");
        caminhao.exibirDetalhes();
        caminhao.acelerar();
    }
}