package br.com.forca.model;

import br.com.forca.exception.JogoEncerradoException;
import br.com.forca.exception.LetraJaTentadaException;

import java.util.List;

public class Forca {
    private final Palavra palavra;
    private int tentativasRestantes;
    private StatusJogo status;

    private static final String[] ESTAGIOS_FORCA = {
            """
          +---+
          |   |
              |
              |
              |
              |
        =========
        """,
            """
          +---+
          |   |
          O   |
              |
              |
              |
        =========
        """,
            """
          +---+
          |   |
          O   |
          |   |
              |
              |
        =========
        """,
            """
          +---+
          |   |
          O   |
         /|   |
              |
              |
        =========
        """,
            """
          +---+
          |   |
          O   |
         /|\\  |
              |
              |
        =========
        """,
            """
          +---+
          |   |
          O   |
         /|\\  |
         /    |
              |
        =========
        """,
            """
          +---+
          |   |
          O   |
         /|\\  |
         / \\  |
              |
        =========
        """
    };

    public Forca(String palavraSecreta, int maxTentativas) {
        if (palavraSecreta == null || palavraSecreta.trim().isEmpty()) {
            throw new IllegalArgumentException("A palavra secreta não pode ser nula ou vazia.");
        }
        this.palavra = new Palavra(palavraSecreta);
        this.tentativasRestantes = maxTentativas;
        this.status = StatusJogo.EM_ANDAMENTO;
    }

    public boolean jogar(char letra) throws JogoEncerradoException, LetraJaTentadaException {
        char letraMinuscula = Character.toLowerCase(letra);

        if (status != StatusJogo.EM_ANDAMENTO) {
            throw new JogoEncerradoException("O jogo já foi encerrado. Status atual: " + status);
        }

        if (palavra.jaTentou(letraMinuscula)) {
            throw new LetraJaTentadaException("A letra '" + letraMinuscula + "' já foi tentada.");
        }

        boolean acertou = palavra.tentarLetra(letraMinuscula);

        if (!acertou) {
            tentativasRestantes--;
        }

        atualizarStatusJogo();

        return acertou;
    }

    private void atualizarStatusJogo() {
        if (palavra.isCompleta()) {
            this.status = StatusJogo.GANHOU;
        } else if (tentativasRestantes <= 0) {
            this.status = StatusJogo.PERDEU;
        } else {
            this.status = StatusJogo.EM_ANDAMENTO;
        }
    }

    public String getEstadoForca() {
        int indiceForca = ESTAGIOS_FORCA.length - 1 - tentativasRestantes;
        if (indiceForca < 0) indiceForca = 0;
        if (indiceForca >= ESTAGIOS_FORCA.length) indiceForca = ESTAGIOS_FORCA.length - 1;
        return ESTAGIOS_FORCA[indiceForca];
    }

    public String getPalavraOculta() {
        return palavra.getPalavraOculta();
    }

    public List<Character> getLetrasErradas() {
        return palavra.getLetrasErradas();
    }

    public int getTentativasRestantes() {
        return tentativasRestantes;
    }

    public StatusJogo getStatus() {
        return status;
    }

    public String getPalavraOriginal() {
        return palavra.getPalavraOriginal();
    }

    public int getMaxTentativas() {
        return ESTAGIOS_FORCA.length -1 ;
    }
}