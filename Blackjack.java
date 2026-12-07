import java.util.ArrayList;
import java.util.Scanner;

public class Blackjack implements Jogo {
    private ArrayList<Jogador> jogadores;
    private Baralho baralho;
    private Scanner scanner;
    private boolean rodadaEncerrada;
    private final int VITORIAS_PARA_GANHAR = 3;

    public Blackjack() {
        this.jogadores = new ArrayList<>();
        this.baralho = new Baralho();
        this.scanner = new Scanner(System.in);
        this.rodadaEncerrada = false;
    }

    @Override
    public ArrayList<Jogador> iniciarJogo() {
        System.out.println("==========================================");
        System.out.println("       BEM-VINDO AO BLACKJACK     ");
        System.out.println("==========================================");
        System.out.println("REGRAS DO JOGO:");
        System.out.println("- Some 21 pontos ou chegue o mais perto sem estourar.");
        System.out.println("- Regra Extra 1 (Descarte de Emergência): descarte sua última carta 1x por rodada (-2 pts).");
        System.out.println("- Regra Extra 2 (Vitória por Volume): junte 5 cartas sem estourar 21 e vença na hora.");
        System.out.println("- Regra Extra 3 (Aposta no Escuro): oculte sua 2ª carta; se vencer, ganha 2 vitórias!");
        System.out.println("- Quem alcançar " + VITORIAS_PARA_GANHAR + " vitórias vence a partida!\n");

        // mostra os 3 personagens usando contarHistoria()
        System.out.println("--- PERSONAGENS DISPONÍVEIS ---");
        new Ilusionista().contarHistoria();
        new Calculista().contarHistoria();
        new Sortudo().contarHistoria();
        System.out.println("-------------------------------\n");

        Jogador.limparPersonagensEscolhidos();

        // cadartro e escolha de personagens
        for (int i = 1; i <= 2; i++) {
            System.out.print("Digite o nome do Jogador " + i + " (sem espaços): ");
            String nome = scanner.next();

            Jogador jogadorEscolhido = null;
            boolean valido = false;

            while (!valido) {
                System.out.print(nome + ", escolha o ID do seu personagem (1, 2 ou 3): ");
                int id = scanner.nextInt();

                switch (id) {
                    case 1:
                        jogadorEscolhido = new Ilusionista();
                        break;
                    case 2:
                        jogadorEscolhido = new Calculista();
                        break;
                    case 3:
                        jogadorEscolhido = new Sortudo();
                        break;
                    default:
                        System.out.println("ID inválido! Digite 1, 2 ou 3.");
                        continue;
                }

                // valida q nn se repitam
                valido = jogadorEscolhido.setPersonagem(id);
            }

            jogadorEscolhido.setNomeJogador(nome);
            jogadores.add(jogadorEscolhido);
            System.out.println(nome + " selecionou " + jogadorEscolhido.getNomePersonagem() + "!\n");
        }

        return jogadores;
    }

    public void prepararNovaRodada() {
        this.rodadaEncerrada = false;
        baralho.reiniciar();

        for (Jogador j : jogadores) {
            j.resetarParaNovaRodada();
            j.receberCarta(baralho.comprarCarta());
            j.receberCarta(baralho.comprarCarta());

            System.out.print(j.getNomeJogador() + ", deseja ativar a 'Aposta no Escuro' nesta rodada? (1-Sim / 2-Não): ");
            int resp = scanner.nextInt();
            if (resp == 1) {
                j.setApostaNoEscuro(true);
            }
        }
    }

    @Override
    public void jogarTurno(Jogador jogador) {
        if (jogador.isParou() || rodadaEncerrada) {
            return;
        }

        jogador.pensarEstrategia(scanner);
        jogador.aplicarEstrategia(baralho, scanner);

        if (jogador.calcularPontos() > 21) {
            System.out.println("ESTOUROU! " + jogador.getNomeJogador()
                    + " ultrapassou 21 pontos!");

            // j1 perde a rodada, mas o j2 ainda joga.
            jogador.parou = true;

        } else if (jogador.verificarVitoriaPorVolume()) {
            System.out.println("VITÓRIA POR VOLUME! "
                    + jogador.getNomeJogador()
                    + " atingiu o limite de cartas!");

            // vit por vol acaba a rodada.
            rodadaEncerrada = true;
        }
    }

    // cont pontos, define vencedor da rodada e mostra placar
    public void pontuacao() {
        System.out.println("\n=== RESULTADO DA RODADA ===");
        Jogador j1 = jogadores.get(0);
        Jogador j2 = jogadores.get(1);

        System.out.print(j1.getNomeJogador() + " -> ");
        j1.mostrarMao(true);
        System.out.print(j2.getNomeJogador() + " -> ");
        j2.mostrarMao(true);

        int pts1 = j1.calcularPontos();
        int pts2 = j2.calcularPontos();
        Jogador vencedorRodada = null;

        if (pts1 > 21 && pts2 > 21) {
            vencedorRodada = null;
        } else if (pts1 > 21) {
            vencedorRodada = j2;
        } else if (pts2 > 21) {
            vencedorRodada = j1;
        } else if (j1.verificarVitoriaPorVolume() && !j2.verificarVitoriaPorVolume()) {
            vencedorRodada = j1;
        } else if (j2.verificarVitoriaPorVolume() && !j1.verificarVitoriaPorVolume()) {
            vencedorRodada = j2;
        } else if (pts1 > pts2) {
            vencedorRodada = j1;
        } else if (pts2 > pts1) {
            vencedorRodada = j2;
        }

        if (vencedorRodada != null) {
            int pontosGanhos = vencedorRodada.isApostaNoEscuro() ? 2 : 1;
            vencedorRodada.adicionarVitoria(pontosGanhos);
            System.out.println("Vencedor da rodada: " + vencedorRodada.getNomeJogador() + " (+" + pontosGanhos + " ponto(s))!");
        } else {
            System.out.println("Empate na rodada! Ninguém pontuou.");
        }

        System.out.println("\n--- PLACAR GERAL ---");
        System.out.println(j1.getNomeJogador() + ": " + j1.getVitorias() + " vitória(s)");
        System.out.println(j2.getNomeJogador() + ": " + j2.getVitorias() + " vitória(s)");
    }

    @Override
    public boolean jogoAcabou() {
        for (Jogador j : jogadores) {
            if (j.getVitorias() >= VITORIAS_PARA_GANHAR) {
                return true;
            }
        }
        return false;
    }

    public boolean isRodadaEncerrada() {
        return rodadaEncerrada;
    }

    public void verificarSeTodosPararam() {
        for (Jogador j : jogadores) {
            if (!j.isParou()) {
                return;
            }
        }
        this.rodadaEncerrada = true;
    }

    public void anunciarCampeaoFinal() {
        System.out.println("\n==========================================");
        System.out.println("               FIM DE JOGO!");
        for (Jogador j : jogadores) {
            if (j.getVitorias() >= VITORIAS_PARA_GANHAR) {
                System.out.println("GRANDE CAMPEÃO: " + j.getNomeJogador() + " (" + j.getNomePersonagem() + ")!");
            }
        }
        System.out.println("==========================================");
    }
}
