public final class Sortudo extends Jogador {

    public Sortudo(String nome) {
        super(nome, "Félix, o Sortudo");
    }

    @Override
    public String getDescricaoHabilidade() {
        return "Sorte Grande: Ganha +3 pontos ao vencer uma Aposta no Escuro e não perde pontos se errar.";
    }

    @Override
    public int calcularSaldoApostaEscuro(boolean venceuRodada) {
        if (!isApostouNoEscuro()) {
            return venceuRodada ? 1 : 0;
        }
        return venceuRodada ? 3 : 0;
    }
}
