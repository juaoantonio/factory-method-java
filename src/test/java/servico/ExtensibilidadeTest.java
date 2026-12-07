package servico;

import static org.junit.jupiter.api.Assertions.assertEquals;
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

/**
 * Demonstra o Princípio Aberto/Fechado: um canal novo (Telegram) entra com
 * duas classes novas, sem alterar nenhuma linha do código existente.
 */
@DisplayName("Extensibilidade: novo canal sem alterar o código existente")
class ExtensibilidadeTest {

    /** Novo ConcreteProduct, criado só aqui no teste. */
    static class NotificacaoTelegram implements Notificacao {
        @Override
        public void enviar(String destinatario, String mensagem) {
            System.out.println("[TELEGRAM] Para: " + destinatario + " -> " + mensagem);
        }

        @Override
        public String getCanal() {
            return "Telegram";
        }
    }

    /** Novo ConcreteCreator, criado só aqui no teste. */
    static class LembretePorTelegram extends ServicoDeLembrete {
        @Override
        protected Notificacao criarNotificacao() {
            return new NotificacaoTelegram();
        }
    }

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
    @DisplayName("Telegram funciona reaproveitando a regra de negócio do Creator")
    void telegramReaproveitaRegraDeNegocio() {
        ServicoDeLembrete servico = new LembretePorTelegram();

        servico.enviarLembrete("Davi Rocha", "@davirocha", LocalDateTime.of(2026, 12, 11, 9, 0));

        String texto = saida.toString(StandardCharsets.UTF_8);
        assertTrue(texto.contains(
                "[TELEGRAM] Para: @davirocha -> Olá, Davi Rocha! Sua consulta está marcada para 11/12/2026 às 09:00."));
        assertTrue(texto.contains("(log: lembrete enviado via Telegram)"));
    }

    @Test
    @DisplayName("O novo criador devolve o novo produto")
    void novoCriadorDevolveNovoProduto() {
        assertEquals("Telegram", new LembretePorTelegram().criarNotificacao().getCanal());
    }
}
