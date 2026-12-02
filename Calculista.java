public final class Calculista extends Jogador {

    public Calculista(String nome) {
        super(nome, "Ada, a Calculista");
    }

    @Override
    public String getDescricaoHabilidade() {
        return "Cálculo Preciso: Vence por volume com apenas 4 cartas na mão sem estourar 21.";
    }

    @Override
    public boolean atingiuVitoriaPorVolume() {
        return !estourou() && getMao().size() >= 4;
    }
}