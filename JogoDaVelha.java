import java.util.Scanner;
import java.util.Random;

public class JogoDaVelha {

    char[] tabuleiro = new char[9];
    Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        JogoDaVelha jogo = new JogoDaVelha();

        while(true) {
            jogo.inicializarTabuleiro();
            jogo.exibirTabuleiro();

            int escolha = jogo.exibirMenu();

            if (escolha == 1) { jogo.modoJogadorxJogador(); }
            else if (escolha == 2) { jogo.modoJogadorxComputador(); }
            else { System.out.println("Opção inválida!"); }

            System.out.print("Deseja jogar novamente? (1-Sim / 2-Não): ");
            int resposta = jogo.scanner.nextInt();
            if (resposta == 2) {
                System.out.println("Até logo!");
                break;
            }
        }
    }

    void inicializarTabuleiro() {
        for (int i = 0; i < 9; i++) {
            tabuleiro[i] = (char) ('1' + i);
        }
    }

    void exibirTabuleiro() {
        System.out.println(" " + tabuleiro[0] + " | " + tabuleiro[1] + " | " + tabuleiro[2]);
        System.out.println("---+---+---");
        System.out.println(" " + tabuleiro[3] + " | " + tabuleiro[4] + " | " + tabuleiro[5]);
        System.out.println("---+---+---");
        System.out.println(" " + tabuleiro[6] + " | " + tabuleiro[7] + " | " + tabuleiro[8]);
    }

    int exibirMenu() {
        System.out.println("=== JOGO DA VELHA ===");
        System.out.println("1 - Jogador A x Jogador B");
        System.out.println("2 - Jogador x Computador");
        System.out.print("Escolha: ");
        int escolha = scanner.nextInt();
        return escolha;
    }

    void modoJogadorxJogador() {
        Random random = new Random();
        int sorteio = random.nextInt(2);
        char jogadorAtual;

        if (sorteio == 0) {
            jogadorAtual = 'X';
            System.out.println("Jogador A começa!");
        } else {
            jogadorAtual = 'O';
            System.out.println("Jogador B começa!");
        }

        while (true) {
            exibirTabuleiro();
            System.out.print("Jogador " + jogadorAtual + ", escolha uma posição (1-9): ");
            int posicao = scanner.nextInt();

            if (tabuleiro[posicao - 1] == 'X' || tabuleiro[posicao - 1] == 'O') {
                System.out.println("Posição ocupada! Escolha outra.");
                continue;
            }

            tabuleiro[posicao - 1] = jogadorAtual;

            if (verificarVitoria(jogadorAtual)) {
                exibirTabuleiro();
                System.out.println("Jogador " + jogadorAtual + " venceu!");
                break;
            }

            if (verificarEmpate()) {
                exibirTabuleiro();
                System.out.println("Empate!");
                break;
            }

            if (jogadorAtual == 'X') {
                jogadorAtual = 'O';
            } else {
                jogadorAtual = 'X';
            }
        }
    }

    void modoJogadorxComputador() {
        char jogador = 'X';
        char computador = 'O';

        System.out.println("Você é X, computador é O!");
        System.out.println("Você começa!");

        while (true) {
            exibirTabuleiro();
            System.out.print("Escolha uma posição (1-9): ");
            int posicao = scanner.nextInt();

            if (tabuleiro[posicao - 1] == 'X' || tabuleiro[posicao - 1] == 'O') {
                System.out.println("Posição ocupada! Escolha outra.");
                continue;
            }

            tabuleiro[posicao - 1] = jogador;

            if (verificarVitoria(jogador)) {
                exibirTabuleiro();
                System.out.println("Você venceu!");
                break;
            }

            if (verificarEmpate()) {
                exibirTabuleiro();
                System.out.println("Empate!");
                break;
            }

            System.out.println("Computador jogando...");
            jogadaComputador();

            if (verificarVitoria(computador)) {
                exibirTabuleiro();
                System.out.println("Computador venceu!");
                break;
            }

            if (verificarEmpate()) {
                exibirTabuleiro();
                System.out.println("Empate!");
                break;
            }
        }
    }

    boolean verificarVitoria(char simbolo) {
        if (tabuleiro[0] == simbolo && tabuleiro[1] == simbolo && tabuleiro[2] == simbolo) return true;
        if (tabuleiro[3] == simbolo && tabuleiro[4] == simbolo && tabuleiro[5] == simbolo) return true;
        if (tabuleiro[6] == simbolo && tabuleiro[7] == simbolo && tabuleiro[8] == simbolo) return true;
        if (tabuleiro[0] == simbolo && tabuleiro[3] == simbolo && tabuleiro[6] == simbolo) return true;
        if (tabuleiro[1] == simbolo && tabuleiro[4] == simbolo && tabuleiro[7] == simbolo) return true;
        if (tabuleiro[2] == simbolo && tabuleiro[5] == simbolo && tabuleiro[8] == simbolo) return true;
        if (tabuleiro[0] == simbolo && tabuleiro[4] == simbolo && tabuleiro[8] == simbolo) return true;
        if (tabuleiro[2] == simbolo && tabuleiro[4] == simbolo && tabuleiro[6] == simbolo) return true;
        return false;
    }

    boolean verificarEmpate() {
        for (int i = 0; i < 9; i++) {
            if (tabuleiro[i] != 'X' && tabuleiro[i] != 'O') return false;
        }
        return true;
    }

    int minimax(boolean eComputador) {
        if (verificarVitoria('O')) return 10;
        if (verificarVitoria('X')) return -10;
        if (verificarEmpate()) return 0;

        int melhorPontuacao = eComputador ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (int i = 0; i < 9; i++) {
            if (tabuleiro[i] != 'X' && tabuleiro[i] != 'O') {
                tabuleiro[i] = eComputador ? 'O' : 'X';
                int pontuacao = minimax(!eComputador);
                tabuleiro[i] = (char)('1' + i);
                if (eComputador) {
                    melhorPontuacao = Math.max(melhorPontuacao, pontuacao);
                } else {
                    melhorPontuacao = Math.min(melhorPontuacao, pontuacao);
                }
            }
        }
        return melhorPontuacao;
    }

    void jogadaComputador() {
        int melhorPontuacao = Integer.MIN_VALUE;
        int melhorPosicao = -1;

        for (int i = 0; i < 9; i++) {
            if (tabuleiro[i] != 'X' && tabuleiro[i] != 'O') {
                tabuleiro[i] = 'O';
                int pontuacao = minimax(false);
                tabuleiro[i] = (char)('1' + i);
                if (pontuacao > melhorPontuacao) {
                    melhorPontuacao = pontuacao;
                    melhorPosicao = i;
                }
            }
        }
        tabuleiro[melhorPosicao] = 'O';
        System.out.println("Computador jogou na posição " + (melhorPosicao + 1));
    }
}