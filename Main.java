public class Main {
    public static void main(String[] args) {
        Veiculo v1 = new Carro("Toyota", "Corolla", 2022, 4);
        Veiculo v2 = new Moto("Honda", "CG 160", 2023, true);
        Veiculo v3 = new Caminhao("Volvo", "FH", 2020, 18000);

        v1.ligar();
        v2.ligar();
        v3.ligar();

        Oficina oficina = new Oficina();
        oficina.testarVeiculo(v1);
        oficina.testarVeiculo(v2);
        oficina.testarVeiculo(v3);

        if (v1 instanceof Carro) {
            ((Carro) v1).abrirPortaMalas();
        }
        if (v2 instanceof Moto) {
            ((Moto) v2).empinar();
        }
        if (v3 instanceof Caminhao) {
            ((Caminhao) v3).descarregar();
        }
    }
}
