import java.util.ArrayList;

public class Locadora {
    public static void main(String[] args) {
        ArrayList<Veiculo> veiculos = new ArrayList<>();

        veiculos.add(new Carro("Toyota", "Corolla", 2020, 150.0, "ABC-1234", 4));
        veiculos.add(new Moto("Honda", "CB500", 2019, 80.0, "XYZ-9876", 500));
        veiculos.add(new Caminhao("Volvo", "FH16", 2018, 300.0, "TRK-4567", 10.0));

        int diasAluguel = 5;

        for (Veiculo v : veiculos) {
            System.out.println("Modelo: " + v.getModelo());
            System.out.println("Placa: " + v.getMarca());
            System.out.printf("Valor do aluguel para %d dias: R$ %.2f\n\n", diasAluguel, v.calcularAluguel(diasAluguel));
        }
    }
}
