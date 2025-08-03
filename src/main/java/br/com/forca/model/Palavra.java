package br.com.forca.model;

import java.util.ArrayList;
import java.util.List;

public class Palavra {
    private final String palavraOriginal;
    private final List<Character> letrasAdivinhadas;
    private final List<Character> letrasErradas;

    public Palavra(String palavraOriginal) {
        this.palavraOriginal = palavraOriginal.trim().toLowerCase();
        this.letrasAdivinhadas = new ArrayList<>();
        this.letrasErradas = new ArrayList<>();
    }

    // Método que verifica se a letra tentada está na palavra e atualiza o estado do jogo
    public boolean tentarLetra(char letra) {
        char letraMinuscula = Character.toLowerCase(letra);

        // Verifica se a letra já foi tentada anteriormente (seja certa ou errada)
        if (letrasAdivinhadas.contains(letraMinuscula) || letrasErradas.contains(letraMinuscula)) {
            return false; // A letra já foi tentada, não faz nada
        }

        // Verifica se a letra está na palavra original
        if (palavraOriginal.indexOf(letraMinuscula) != -1) {
            letrasAdivinhadas.add(letraMinuscula); // Adiciona a letra às adivinhadas
            return true; // Acertou a letra
        } else {
            letrasErradas.add(letraMinuscula); // Adiciona a letra às erradas
            return false; // Errou a letra
        }
    }

    // Retorna a palavra com as letras adivinhadas reveladas e as não adivinhadas como '_'
    public String getPalavraOculta() {
        StringBuilder palavraOculta = new StringBuilder();
        for (char c : palavraOriginal.toCharArray()) {
            if (letrasAdivinhadas.contains(c)) {
                palavraOculta.append(c);
            } else {
                palavraOculta.append('_');
            }
        }
        return palavraOculta.toString();
    }

    // Verifica se todas as letras da palavra original foram adivinhadas
    public boolean isCompleta() {
        for (char c : palavraOriginal.toCharArray()) {
            if (!letrasAdivinhadas.contains(c)) {
                return false; // Se encontrar qualquer letra não adivinhada, a palavra não está completa
            }
        }
        return true; // Todas as letras foram adivinhadas
    }

    // Verifica se uma letra específica já foi tentada (seja certa ou errada)
    public boolean jaTentou(char letra) {
        char letraMinuscula = Character.toLowerCase(letra);
        return letrasAdivinhadas.contains(letraMinuscula) || letrasErradas.contains(letraMinuscula);
    }

    // Retorna a palavra original completa (para exibição final, por exemplo)
    public String getPalavraOriginal() {
        return palavraOriginal;
    }

    // Retorna uma cópia da lista de letras adivinhadas
    public List<Character> getLetrasAdivinhadas() {
        return new ArrayList<>(letrasAdivinhadas);
    }

    // Retorna uma cópia da lista de letras erradas
    public List<Character> getLetrasErradas() {
        return new ArrayList<>(letrasErradas);
    }
}