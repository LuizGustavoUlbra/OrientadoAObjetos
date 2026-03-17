import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        FichaAnimal animal = new FichaAnimal("Cachorro", "Labrador", 5, "Médio");

        Tutor tutor = new Tutor(1, "Luiz", "123456789", animal);

        Servico banho = new Servico(
                1,
                "Banho",
                50,
                true,
                Arrays.asList("Cachorro", "Gato")
        );

        Medicamento remedio = new Medicamento(
                2,
                "Vermífugo",
                30,
                10,
                Arrays.asList("Cachorro")
        );

        Atendimento atendimento = new Atendimento(1, tutor);

        ItemAtendimento item1 = new ItemAtendimento(banho, 1, banho.getPreco(), 0);
        ItemAtendimento item2 = new ItemAtendimento(remedio, 2, remedio.getPreco(), 10);

        atendimento.adicionarItem(item1);
        atendimento.adicionarItem(item2);

        atendimento.aplicarDesconto(5);

        atendimento.finalizar();

        atendimento.resumo();
    }
}