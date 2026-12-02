public final class Ilusionista extends Jogador {

    private int descartesNaRodada;

    public Ilusionista(String nome) {
        super(nome, "Zane, o Ilusionista");
        this.descartesNaRodada = 0;
    }

    @Override
    public String getDescricaoHabilidade() {
        return "Ilusionismo: Pode usar o Descarte de Emergência até 2 vezes na mesma rodada.";
    }

    @Override
    public boolean usarDescarteEmergencia(int indiceCarta) {
        if (descartesNaRodada >= 2) {
            System.out.println(getNome() + " (Ilusionista) já usou os 2 descartes permitidos nesta rodada!");
            return false;
        }
        if (indiceCarta < 0 || indiceCarta >= getMao().size()) {
            System.out.println("Índice de carta inválido para descarte.");
            return false;
        }

        Carta removida = getMao().remove(indiceCarta);
        descartesNaRodada++;
        setUsouDescarte(true);
        System.out.println(getNome() + " usou Ilusionismo (Descarte " + descartesNaRodada + "/2) e removeu: " + removida);
        return true;
    }

    @Override
    public void prepararNovaRodada() {
        super.prepararNovaRodada();
        this.descartesNaRodada = 0;
    }
}