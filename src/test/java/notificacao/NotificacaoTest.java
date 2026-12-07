package notificacao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Testes dos produtos concretos (ConcreteProduct).
 * Cada canal implementa a interface Notificacao com um comportamento próprio.
 */
@DisplayName("Produtos concretos: canais de notificação")
class NotificacaoTest {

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

    private String textoImpresso() {
        return saida.toString(StandardCharsets.UTF_8);
    }

    @Test
    @DisplayName("E-mail informa o canal e imprime destinatário, assunto e mensagem")
    void emailEnviaComAssunto() {
        Notificacao email = new NotificacaoEmail();

        email.enviar("ana@email.com", "Olá, Ana!");

        assertEquals("E-mail", email.getCanal());
        String texto = textoImpresso();
        assertTrue(texto.contains("[E-MAIL] Para: ana@email.com"));
        assertTrue(texto.contains("Assunto: Lembrete de consulta"));
        assertTrue(texto.contains("Olá, Ana!"));
    }

    @Test
    @DisplayName("SMS envia mensagens curtas sem alteração")
    void smsMantemMensagemCurta() {
        Notificacao sms = new NotificacaoSMS();

        sms.enviar("(91) 98888-1111", "Consulta amanhã às 14:30.");

        assertEquals("SMS", sms.getCanal());
        assertTrue(textoImpresso().contains("[SMS] Para: (91) 98888-1111 -> Consulta amanhã às 14:30."));
    }

    @Test
    @DisplayName("SMS corta mensagens acima de 160 caracteres e termina com reticências")
    void smsCortaMensagemLonga() {
        Notificacao sms = new NotificacaoSMS();
        String mensagemLonga = "x".repeat(200);

        sms.enviar("(91) 98888-1111", mensagemLonga);

        String linha = textoImpresso().strip();
        String enviado = linha.substring(linha.indexOf("-> ") + 3);
        assertEquals(160, enviado.length());
        assertTrue(enviado.endsWith("..."));
    }

    @Test
    @DisplayName("SMS não corta mensagens com exatamente 160 caracteres")
    void smsMantemMensagemNoLimite() {
        Notificacao sms = new NotificacaoSMS();
        String mensagemNoLimite = "y".repeat(160);

        sms.enviar("(91) 98888-1111", mensagemNoLimite);

        assertTrue(textoImpresso().contains(mensagemNoLimite));
        assertFalse(textoImpresso().contains("..."));
    }

    @Test
    @DisplayName("WhatsApp acrescenta o pedido de confirmação à mensagem")
    void whatsAppPedeConfirmacao() {
        Notificacao whatsApp = new NotificacaoWhatsApp();

        whatsApp.enviar("(91) 97777-2222", "Olá, Carla!");

        assertEquals("WhatsApp", whatsApp.getCanal());
        assertTrue(textoImpresso().contains(
                "[WHATSAPP] Para: (91) 97777-2222 -> Olá, Carla! Responda 1 para confirmar."));
    }
}
