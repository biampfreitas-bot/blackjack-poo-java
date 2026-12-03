import java.util.Scanner;

public final class Ilusionista extends Jogador {

    public Ilusionista() {
        super("Zane, o Ilusionista", 30, "Um mágico de cassino que sabe esconder cartas na manga.");
    }

    @Override
    public void contarHistoria() {
        System.out.println("1. " + nomePersonagem + " (" + idade + " anos)");
        System.out.println("   Descrição: " + descricao);
        System.out.println("   Regra modificada: Faz o 'Descarte de Emergência' sem perder 2 pontos.");
    }

    @Override
    public void modificaRegra(Baralho baralho, Scanner scanner) {
        if (usouDescarte || mao.isEmpty()) {
            System.out.println("Zane já usou o truque de descarte nesta rodada ou não tem cartas!");
            return;
        }
        Carta removida = mao.remove(mao.size() - 1);
        this.usouDescarte = true;
        this.usouHabilidade = true;
        System.out.println("Truque de Ilusionista! Zane descartou " + removida + " SEM sofrer penalidade!");
    }
}