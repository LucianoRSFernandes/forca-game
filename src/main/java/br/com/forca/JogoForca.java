package br.com.forca; // ATENÇÃO: este pacote é diferente!

import br.com.forca.exception.EntradaInvalidaException;
import br.com.forca.exception.JogoEncerradoException;
import br.com.forca.exception.LetraJaTentadaException;
import br.com.forca.model.Forca;
import br.com.forca.model.StatusJogo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class JogoForca {
    private Forca forca;
    private Scanner scanner;
    private List<String> palavrasSecretas;
    private static final int MAX_TENTATIVAS = 6; // Número de erros permitidos antes de perder

    public JogoForca() {
        this.scanner = new Scanner(System.in);
        this.palavrasSecretas = new ArrayList<>(Arrays.asList(
                "programacao", "java", "computador", "algoritmo", "desenvolvimento",
                "intelliJ", "maven", "orientacao", "objeto", "encapsulamento",
                "heranca", "polimorfismo", "abstracao", "interface", "classe"
        ));
    }

    public static void main(String[] args) {
        JogoForca jogo = new JogoForca();
        jogo.iniciarJogo();
    }

    public void iniciarJogo() {
        boolean jogarNovamente = true;

        while (jogarNovamente) {
            String palavraSorteada = escolherPalavraAleatoria();
            this.forca = new Forca(palavraSorteada, MAX_TENTATIVAS);
            limparConsole();

            System.out.println("Bem-vindo ao Jogo da Forca!");
            System.out.println("Adivinhe a palavra secreta.");

            while (forca.getStatus() == StatusJogo.EM_ANDAMENTO) {
                exibirStatusJogo();
                try {
                    char letra = lerEntrada();
                    boolean acertou = forca.jogar(letra);
                    if (acertou) {
                        System.out.println(">> Acertou! A letra '" + letra + "' está na palavra.");
                    } else {
                        System.out.println(">> Errou! A letra '" + letra + "' não está na palavra.");
                    }
                } catch (EntradaInvalidaException e) {
                    System.err.println("Erro: " + e.getMessage());
                } catch (LetraJaTentadaException e) {
                    System.err.println("Atenção: " + e.getMessage());
                } catch (JogoEncerradoException e) {
                    System.err.println("Erro interno: " + e.getMessage());
                    break;
                }
                pausar(1500);
                limparConsole();
            }

            exibirResultadoFinal();
            jogarNovamente = perguntarJogarNovamente();
        }
        System.out.println("Obrigado por jogar! Até a próxima!");
        scanner.close();
    }

    private String escolherPalavraAleatoria() {
        Random random = new Random();
        return palavrasSecretas.get(random.nextInt(palavrasSecretas.size()));
    }

    private void exibirStatusJogo() {
        System.out.println(forca.getEstadoForca());
        System.out.println("\nPalavra: " + forca.getPalavraOculta());
        System.out.println("Letras erradas: " + forca.getLetrasErradas());
        System.out.println("Tentativas restantes: " + forca.getTentativasRestantes() + "/" + MAX_TENTATIVAS);
        System.out.println("------------------------------------");
    }

    private char lerEntrada() throws EntradaInvalidaException {
        System.out.print("Digite uma letra: ");
        String entrada = scanner.nextLine().trim();

        if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
            throw new EntradaInvalidaException("Por favor, digite apenas uma letra válida.");
        }
        return Character.toLowerCase(entrada.charAt(0));
    }

    private void exibirResultadoFinal() {
        limparConsole();
        System.out.println(forca.getEstadoForca());
        if (forca.getStatus() == StatusJogo.GANHOU) {
            System.out.println("\nPARABÉNS! Você adivinhou a palavra!");
        } else {
            System.out.println("\nQUE PENA! Você perdeu.");
        }
        System.out.println("A palavra era: " + forca.getPalavraOriginal().toUpperCase());
        System.out.println("------------------------------------");
    }

    private boolean perguntarJogarNovamente() {
        System.out.print("Deseja jogar novamente? (s/n): ");
        String resposta = scanner.nextLine().trim().toLowerCase();
        return resposta.equals("s");
    }

    private void pausar(long milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("A pausa foi interrompida.");
        }
    }

    private void limparConsole() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            for (int i = 0; i < 50; ++i) System.out.println();
        }
    }
}