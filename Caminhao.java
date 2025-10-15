public class Caminhao extends Veiculo {
    private double capacidadeCarga;

    public Caminhao(String marca, String modelo, int ano, double capacidadeCarga) {
        super(marca, modelo, ano);
        this.capacidadeCarga = capacidadeCarga;
    }

    public void mover() {
        System.out.println("O caminhão está transportando carga pesada.");
    }

    public void descarregar() {
        System.out.println("O caminhão está descarregando.");
    }
}

