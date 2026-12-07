package servico;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import notificacao.Notificacao;
import notificacao.NotificacaoEmail;
import notificacao.NotificacaoSMS;
import notificacao.NotificacaoWhatsApp;

/**
 * Testes dos ConcreteCreators: cada subclasse decide qual produto criar.
 * Os testes ficam no mesmo pacote (servico) para acessar o método protected.
 */
@DisplayName("ConcreteCreators: cada subclasse cria o seu produto")
class CriadoresConcretosTest {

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
    @DisplayName("LembretePorEmail cria uma NotificacaoEmail")
    void emailCriaNotificacaoEmail() {
        assertInstanceOf(NotificacaoEmail.class, new LembretePorEmail().criarNotificacao());
    }

    @Test
    @DisplayName("LembretePorSMS cria uma NotificacaoSMS")
    void smsCriaNotificacaoSMS() {
        assertInstanceOf(NotificacaoSMS.class, new LembretePorSMS().criarNotificacao());
    }

    @Test
    @DisplayName("LembretePorWhatsApp cria uma NotificacaoWhatsApp")
    void whatsAppCriaNotificacaoWhatsApp() {
        assertInstanceOf(NotificacaoWhatsApp.class, new LembretePorWhatsApp().criarNotificacao());
    }

    @Test
    @DisplayName("O factory method devolve um objeto novo a cada chamada")
    void criaObjetoNovoACadaChamada() {
        LembretePorSMS criador = new LembretePorSMS();

        Notificacao primeira = criador.criarNotificacao();
        Notificacao segunda = criador.criarNotificacao();

        assertNotSame(primeira, segunda);
    }

    @Test
    @DisplayName("O cliente usa o tipo abstrato e o canal certo é acionado")
    void clienteUsaTipoAbstrato() {
        ServicoDeLembrete servico = new LembretePorWhatsApp();

        servico.enviarLembrete("Carla Dias", "(91) 97777-2222", LocalDateTime.of(2026, 12, 10, 14, 30));

        String texto = saida.toString(StandardCharsets.UTF_8);
        assertTrue(texto.contains("[WHATSAPP] Para: (91) 97777-2222"));
        assertTrue(texto.contains("(log: lembrete enviado via WhatsApp)"));
    }
}
