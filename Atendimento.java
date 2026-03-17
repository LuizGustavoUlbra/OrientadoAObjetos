import java.util.ArrayList;
import java.util.List;

public class Atendimento {

    private int numero;
    private Tutor tutor;
    private List<ItemAtendimento> itens = new ArrayList<>();
    private String status = "ABERTO";
    private double descontoAtendimentoPercent;

    public Atendimento(int numero, Tutor tutor) {
        this.numero = numero;
        this.tutor = tutor;
    }

    public void adicionarItem(ItemAtendimento item) {

        if (!status.equals("ABERTO")) {
            System.out.println("Atendimento não está aberto.");
            return;
        }

        if (!item.getItem().aplicavel(tutor.getAnimal())) {
            System.out.println("Item não aplicável ao animal.");
            return;
        }

        itens.add(item);

        if (item.getItem() instanceof Medicamento) {
            Medicamento m = (Medicamento) item.getItem();
            if (m.getEstoque() >= item.getQuantidade()) {
                m.reduzirEstoque(item.getQuantidade());
            }
        }
    }

    public double totalBruto() {
        double total = 0;

        for (ItemAtendimento i : itens) {
            total += i.subtotalBruto();
        }

        return total;
    }

    public double totalComDescontoItens() {
        double total = 0;

        for (ItemAtendimento i : itens) {
            total += i.subtotalComDesconto();
        }

        return total;
    }

    public double totalFinal() {
        return totalComDescontoItens() * (1 - descontoAtendimentoPercent / 100);
    }

    public void aplicarDesconto(double percent) {
        if (percent <= 10) {
            descontoAtendimentoPercent = percent;
        }
    }

    public void finalizar() {

        if (itens.size() == 0) {
            System.out.println("Não é possível finalizar sem itens.");
            return;
        }

        status = "FINALIZADO";
    }

    public void resumo() {

        System.out.println("Tutor: " + tutor.getNome());
        System.out.println("Animal: " + tutor.getAnimal().resumo());

        System.out.println("Total bruto: " + totalBruto());
        System.out.println("Total itens com desconto: " + totalComDescontoItens());
        System.out.println("Total final: " + totalFinal());
    }
}