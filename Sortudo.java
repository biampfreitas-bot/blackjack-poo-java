import java.util.Scanner;

public final class Sortudo extends Jogador {

    public Sortudo() {
        super("Félix, o Sortudo", 55, "Um apostador veterano que parece ter a sorte sempre a seu favor.");
        this.limiteCartasVolume = 4; // Vence com 4 cartas em vez de 5
    }

    @Override
    public void contarHistoria() {
        System.out.println("3. " + nomePersonagem + " (" + idade + " anos)");
        System.out.println("   Descrição: " + descricao);
        System.out.println("   Regra modificada: Vence na 'Vitória por Volume' com apenas 4 cartas (em vez de 5).");
    }

    @Override
    public void modificaRegra(Baralho baralho, Scanner scanner) {
        this.limiteCartasVolume = 4;
        System.out.println("Sorte de Félix ativa! Você precisa de apenas 4 cartas (<= 21 pts) para vencer automaticamente.");
        System.out.println("Cartas atuais na mão: " + mao.size());
    }
}