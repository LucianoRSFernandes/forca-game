package br.com.forca;

import br.com.forca.model.Palavra;
import org.junit.Test;
import static org.junit.Assert.*;

public class PalavraTest { // Poderia ser um novo arquivo PalavraTest.java

    @Test
    public void deveAcertarLetraNaPalavra() {
        Palavra palavra = new Palavra("teste");
        assertTrue(palavra.tentarLetra('t'));
        assertEquals("t__t_", palavra.getPalavraOculta());
    }

    @Test
    public void deveErrarLetraNaoNaPalavra() {
        Palavra palavra = new Palavra("teste");
        assertFalse(palavra.tentarLetra('x'));
        assertTrue(palavra.getLetrasErradas().contains('x'));
    }

    @Test
    public void naoDeveContarLetraJaTentada() {
        Palavra palavra = new Palavra("teste");
        palavra.tentarLetra('t'); // Tenta a primeira vez
        assertFalse(palavra.tentarLetra('t')); // Tenta de novo, deve retornar false
    }

    @Test
    public void deveEstarCompletaQuandoTodasLetrasAdivinhadas() {
        Palavra palavra = new Palavra("sol");
        palavra.tentarLetra('s');
        palavra.tentarLetra('o');
        palavra.tentarLetra('l');
        assertTrue(palavra.isCompleta());
    }

    @Test
    public void naoDeveEstarCompletaQuandoFaltamLetras() {
        Palavra palavra = new Palavra("sol");
        palavra.tentarLetra('s');
        assertFalse(palavra.isCompleta());
    }
}
