public class Veiculo {
    private String marca;
    private String modelo;
    private int ano;

    public Veiculo() {
        this.marca = "Desconhecida";
        this.modelo = "Desconhecido";
        this.ano = 0;
    }

    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public void ligar() {
        System.out.println("O veículo está ligando...");
    }

    public void mover() {
        System.out.println("O veículo está se movendo...");
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAno() { return ano; }
}

