import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        Blackjack jogo = new Blackjack();
        ArrayList<Jogador> jogadores = jogo.iniciarJogo();

        int rodada = 1;
        while (!jogo.jogoAcabou()) {
            System.out.println("\n==========================================");
            System.out.println("                 RODADA " + rodada);
            System.out.println("==========================================");

            jogo.prepararNovaRodada();

            while (!jogo.isRodadaEncerrada()) {
                for (Jogador jogador : jogadores) {
                    if (!jogador.isParou() && !jogo.isRodadaEncerrada()) {
                        jogo.jogarTurno(jogador);
                    }
                }
                jogo.verificarSeTodosPararam();
            }

            jogo.pontuacao();
            rodada++;
        }

        jogo.anunciarCampeaoFinal();
    }
}