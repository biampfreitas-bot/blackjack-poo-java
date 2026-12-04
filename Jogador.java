import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public abstract class Jogador {

    // impede personagens repetidos na partida
    private static Set<String> personagensEscolhidos = new HashSet<>();

    private String nome;
    private String nomePersonagem;
    private ArrayList<Carta> mao;
    private int pontosPartida;

    // controla estado da rodada e das 3 regras extras
    private boolean parou;
    private boolean usouDescarte;
    private boolean apostouNoEscuro;

    public Jogador(String nome, String nomePersonagem) {
        this.nome = nome;
        setPersonagem(nomePersonagem);
        this.mao = new ArrayList<>();
        this.pontosPartida = 0;
        this.parou = false;
        this.usouDescarte = false;
        this.apostouNoEscuro = false;
    }

    //cada jogador escolha so um persoangem 
    public void setPersonagem(String nomePersonagem) {
        if (personagensEscolhidos.contains(nomePersonagem)) {
            throw new IllegalArgumentException("O personagem '" + nomePersonagem + "' já foi escolhido pelo outro jogador!");
        }
        personagensEscolhidos.add(nomePersonagem);
        this.nomePersonagem = nomePersonagem;
    }

    public static void resetarPersonagensEscolhidos() {
        personagensEscolhidos.clear();
    }

    //cada classe filha personagem define a habilidade
    public abstract String getDescricaoHabilidade();

    // controle da mão e pontuação

    public void receberCarta(Carta carta) {
        if (carta != null) {
            mao.add(carta);
        }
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

    // Enquanto estourar e houver Ás valendo 11, converte um deles para 1
    while (soma > 21 && ases > 0) {
        soma -= 10;
        ases--;
    }
    return soma;
}
    
    public int calcularPontosMao() {
        int total = 0;
        int quantidadeAses = 0;

        for (Carta c : mao) {
            int valor = c.getValor();
            if (valor == 1) {
                total += 11;
                quantidadeAses++;
            } else {
                total += valor;
                if (valor == 11) {
                    quantidadeAses++;
                }
            }
        }

        //Ás de 11 para 1 se passar 21 pontos
        while (total > 21 && quantidadeAses > 0) {
            total -= 10;
            quantidadeAses--;
        }

        return total;
    }

    public boolean estourou() {
        return calcularPontosMao() > 21;
    }

    public void mostrarMao() {
        System.out.println("Mão de " + nome + " (" + nomePersonagem + "): " + mao + " -> Total: " + calcularPontosMao() + " pts");
    }

    // 3 Regras Extras 

    // regra 1: descarte de emergência
    public boolean usarDescarteEmergencia(int indiceCarta) {
        if (usouDescarte) {
            System.out.println("Você já usou o Descarte de Emergência nesta rodada!");
            return false;
        }
        if (indiceCarta < 0 || indiceCarta >= mao.size()) {
            System.out.println("Índice de carta inválido para descarte.");
            return false;
        }

        Carta removida = mao.remove(indiceCarta);
        usouDescarte = true;
        System.out.println(nome + " usou Descarte de Emergência e removeu: " + removida);
        return true;
    }

    // regra 2: vit vol (5 cartas sem pssr 21)
    public boolean atingiuVitoriaPorVolume() {
        return !estourou() && mao.size() >= 5;
    }

    // regra 3: aposta no escuro (+2 pontos se vencer, -1 se perder)
    public int calcularSaldoApostaEscuro(boolean venceuRodada) {
        if (!apostouNoEscuro) {
            return venceuRodada ? 1 : 0;
        }
        return venceuRodada ? 2 : -1;
    }

    //  Placar e nova rodada 

    public int pontuacao() {
        return pontosPartida;
    }

    public void adicionarPontos(int pontos) {
        this.pontosPartida += pontos;
        if (this.pontosPartida < 0) {
            this.pontosPartida = 0;
        }
    }

    public void prepararNovaRodada() {
        mao.clear();
        parou = false;
        usouDescarte = false;
        apostouNoEscuro = false;
    }

    // Getters e Setters 

    public String getNome() {
        return nome;
    }

    public String getNomePersonagem() {
        return nomePersonagem;
    }

    public ArrayList<Carta> getMao() {
        return mao;
    }

    public boolean isParou() {
        return parou;
    }

    public void setParou(boolean parou) {
        this.parou = parou;
    }

    public boolean isApostouNoEscuro() {
        return apostouNoEscuro;
    }

    public void setApostouNoEscuro(boolean apostouNoEscuro) {
        this.apostouNoEscuro = apostouNoEscuro;
    }

    protected boolean isUsouDescarte() {
        return usouDescarte;
    }

    protected void setUsouDescarte(boolean usouDescarte) {
        this.usouDescarte = usouDescarte;
    }


}
