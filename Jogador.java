import java.util.ArrayList;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Set;

public abstract class Jogador {
    protected String nomeJogador;
    protected String nomePersonagem;
    protected int idade;
    protected String descricao;
    protected int idPersonagem;

    protected ArrayList<Carta> mao;
    protected int vitorias;
    protected int estrategiaEscolhida;
    protected boolean parou;

    // Controle das 3 regras extras
    protected int penalidadePontos;
    protected int limiteCartasVolume;
    protected boolean apostaNoEscuro;
    protected boolean usouDescarte;
    protected boolean usouHabilidade;

    
    // Conjunto estático compartilhado para impedir personagens repetidos
    private static Set<Integer> personagensEscolhidos = new HashSet<>();

    public static void limparPersonagensEscolhidos() {
        personagensEscolhidos.clear();
    }

    public Jogador(String nomePersonagem, int idade, String descricao) {
        this.nomePersonagem = nomePersonagem;
        this.idade = idade;
        this.descricao = descricao;
        this.mao = new ArrayList<>();
        this.vitorias = 0;
        this.limiteCartasVolume = 5;
    }

    // Lê um inteiro sem quebrar o programa se o usuário digitar letras
    public static int lerInt(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                scanner.next();
                System.out.print("Entrada inválida! Digite um número: ");
            }
        }
    }

    // Impede escolher um personagem já selecionado por outro jogador
    public boolean setPersonagem(int idPersonagem) {
        if (personagensEscolhidos.contains(idPersonagem)) {
            System.out.println("Esse personagem já foi escolhido por outro jogador! Escolha outro.");
            return false;
        }
        this.idPersonagem = idPersonagem;
        personagensEscolhidos.add(idPersonagem);
        return true;
    }

    public void pensarEstrategia(Scanner scanner) {
        System.out.println("\n------------------------------------------");
        System.out.println("Vez de " + nomeJogador + " (" + nomePersonagem + ")");
        mostrarMao(false);
        System.out.println("Escolha sua ação:");
        System.out.println("1 - Comprar carta");
        System.out.println("2 - Parar");
        System.out.println("3 - Regra Extra: Descarte de Emergência (-2 pts no fim da rodada)");
        System.out.println("4 - Usar Habilidade Especial do Personagem");
        System.out.print("Opção: ");
        this.estrategiaEscolhida = lerInt(scanner);
    }

    public void aplicarEstrategia(Baralho baralho, Scanner scanner) {
        switch (estrategiaEscolhida) {
            case 1:
                Carta nova = baralho.comprarCarta();
                mao.add(nova);
                System.out.println(nomeJogador + " comprou: " + nova);
                break;

            case 2:
                this.parou = true;
                System.out.println(nomeJogador + " decidiu parar.");
                break;

            case 3:
                if (usouDescarte || mao.isEmpty()) {
                    System.out.println("Você já usou o Descarte de Emergência ou não tem cartas!");
                } else {
                    Carta removida = mao.remove(mao.size() - 1);
                    this.penalidadePontos += 2;
                    this.usouDescarte = true;
                    System.out.println("Descarte de Emergência! Carta removida: " + removida + " (-2 pts aplicados).");
                }
                break;

            case 4:
                modificaRegra(baralho, scanner);
                break;

            default:
                System.out.println("Opção inválida! Turno perdido.");
        }
    }

    public void resetarParaNovaRodada() {
        mao.clear();
        parou = false;
        penalidadePontos = 0;
        apostaNoEscuro = false;
        usouDescarte = false;
        usouHabilidade = false;
    }

    public void receberCarta(Carta carta) {
        mao.add(carta);
    }

    // Soma as cartas aplicando a regra do Ás (11 ou 1)
    private int somarComAs(ArrayList<Carta> cartas) {
        int soma = 0;
        int ases = 0;

        for (Carta c : cartas) {
            soma += c.getValor();
            if (c.getNome().equals("Ás")) {
                ases++;
            }
        }

        while (soma > 21 && ases > 0) {
            soma -= 10;
            ases--;
        }
        return soma;
    }

    public int calcularPontos() {
        return Math.max(0, somarComAs(mao) - penalidadePontos);
    }

    public boolean verificarVitoriaPorVolume() {
        return mao.size() >= limiteCartasVolume && calcularPontos() <= 21;
    }

    public void mostrarMao(boolean revelarTudo) {
        System.out.print("Cartas na mão: ");
        ArrayList<Carta> visiveis = new ArrayList<>();

        for (int i = 0; i < mao.size(); i++) {
            if (apostaNoEscuro && !revelarTudo && i == 1) {
                System.out.print("[CARTA OCULTA] ");
            } else {
                System.out.print("[" + mao.get(i) + "] ");
                visiveis.add(mao.get(i));
            }
        }

        if (apostaNoEscuro && !revelarTudo) {
            System.out.println("| Pontos visíveis: " + Math.max(0, somarComAs(visiveis) - penalidadePontos) + " + ?");
        } else {
            System.out.println("| Total: " + calcularPontos() + " pts");
        }
    }

    // Getters e Setters
    public String getNomeJogador() { return nomeJogador; }
    public void setNomeJogador(String nomeJogador) { this.nomeJogador = nomeJogador; }
    public String getNomePersonagem() { return nomePersonagem; }
    public int getVitorias() { return vitorias; }
    public void adicionarVitoria(int pontos) { this.vitorias += pontos; }
    public boolean isParou() { return parou; }
    public void setParou(boolean parou) { this.parou = parou; }
    public boolean isApostaNoEscuro() { return apostaNoEscuro; }
    public void setApostaNoEscuro(boolean apostaNoEscuro) { this.apostaNoEscuro = apostaNoEscuro; }

    // Métodos abstratos obrigatórios para cada personagem
    public abstract void modificaRegra(Baralho baralho, Scanner scanner);
    public abstract void contarHistoria();
}
