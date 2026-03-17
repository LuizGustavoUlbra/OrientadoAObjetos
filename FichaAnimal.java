public class FichaAnimal {

    private String especie = "Cachorro";
    private String raca = "Labrador";
    private int idade = 0;
    private String porte = "Médio";

    public FichaAnimal(String especie, String raca, int idade, String porte) {
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;
        this.porte = porte;
    }

    public String getEspecie() {
        return especie;
    }

    public int getIdade() {
        return idade;
    }

    public String getPorte() {
        return porte;
    }

    public String resumo() {
        return especie + " - " + raca + " - idade: " + idade + " - porte: " + porte;
    }
}