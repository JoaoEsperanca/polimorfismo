public class Moto extends Veiculo {
    private boolean temCarona;

    public Moto(String marca, String modelo, int ano, boolean temCarona) {
        super(marca, modelo, ano);
        this.temCarona = temCarona;
    }

    public void mover() {
        System.out.println("A moto está acelerando na pista.");
    }

    public void empinar() {
        System.out.println("A moto está empinando!");
    }
}

