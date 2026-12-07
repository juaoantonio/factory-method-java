package app;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Teste de ponta a ponta do programa de demonstração. */
@DisplayName("Main: demonstração completa")
class MainTest {

    private final PrintStream saidaOriginal = System.out;
    private ByteArrayOutputStream saida;

    @BeforeEach
    void capturarSaida() {
        saida = new ByteArrayOutputStream();
        System.setOut(new PrintStream(saida, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void restaurarSaida() {
        System.setOut(saidaOriginal);
    }

    @Test
    @DisplayName("Envia um lembrete por cada um dos três canais")
    void enviaPelosTresCanais() {
        Main.main(new String[0]);

        String texto = saida.toString(StandardCharsets.UTF_8);
        assertTrue(texto.contains("[E-MAIL] Para: ana@email.com"));
        assertTrue(texto.contains("[SMS] Para: (91) 98888-1111"));
        assertTrue(texto.contains("[WHATSAPP] Para: (91) 97777-2222"));
        assertTrue(texto.contains("lembrete enviado via E-mail"));
        assertTrue(texto.contains("lembrete enviado via SMS"));
        assertTrue(texto.contains("lembrete enviado via WhatsApp"));
    }
}
