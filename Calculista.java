import java.util.Scanner;

public final class Calculista extends Jogador {

    public Calculista() {
        super("Ada, a Calculista", 24, "Uma prodígio da matemática que conta cartas mentalmente.");
    }

    @Override
    public void contarHistoria() {
        System.out.println("2. " + nomePersonagem + " (" + idade + " anos)");
        System.out.println("   Descrição: " + descricao);
        System.out.println("   Regra modificada: Pode espiar a próxima carta antes de decidir se compra ou para.");
    }

    @Override
    public void modificaRegra(Baralho baralho, Scanner scanner) {
        if (usouHabilidade) {
            System.out.println("Ada já usou sua leitura de cartas nesta rodada!");
            return;
        }
        this.usouHabilidade = true;
        Carta proxima = baralho.espiarProxima();
        System.out.println("Cálculo perfeito! A próxima carta é: " + proxima);
        System.out.print("Deseja comprá-la agora? (1 - Sim / 2 - Não, quero parar): ");
        int escolha = scanner.nextInt();

        if (escolha == 1) {
            mao.add(baralho.comprarDoTopo());
            System.out.println(nomeJogador + " comprou a carta espiada!");
        } else {
            this.parou = true;
            System.out.println(nomeJogador + " decidiu parar.");
        }
    }
}