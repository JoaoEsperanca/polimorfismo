public class Carro extends Veiculo {
    private int quantidadeDePortas;

    public Carro(String marca, String modelo, int ano, int quantidadeDePortas) {
        super(marca, modelo, ano);
        this.quantidadeDePortas = quantidadeDePortas;
    }

    public void mover() {
        System.out.println("O carro está andando na estrada.");
    }

    public void abrirPortaMalas() {
        System.out.println("Abrindo o porta-malas do carro.");
    }
}
