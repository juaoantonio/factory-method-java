package servico;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import notificacao.Notificacao;

/**
 * Testes do Creator (ServicoDeLembrete).
 *
 * <p>Aqui aparece uma vantagem prática do Factory Method: para testar a regra
 * de negócio, basta criar uma subclasse que devolve um produto falso. Nenhum
 * canal real é usado.</p>
 */
@DisplayName("Creator: regra de negócio do ServicoDeLembrete")
class ServicoDeLembreteTest {

    /** Produto falso que só registra o que recebeu. */
    static class NotificacaoFalsa implements Notificacao {
        final List<String> destinatarios = new ArrayList<>();
        final List<String> mensagens = new ArrayList<>();

        @Override
        public void enviar(String destinatario, String mensagem) {
            destinatarios.add(destinatario);
            mensagens.add(mensagem);
        }

        @Override
        public String getCanal() {
            return "Falso";
        }
    }

    /** ConcreteCreator de teste: devolve o produto falso e conta as chamadas. */
    static class ServicoDeTeste extends ServicoDeLembrete {
        final NotificacaoFalsa notificacao = new NotificacaoFalsa();
        int vezesQueCriou = 0;

        @Override
        protected Notificacao criarNotificacao() {
            vezesQueCriou++;
            return notificacao;
        }
    }

    private static final LocalDateTime CONSULTA = LocalDateTime.of(2026, 12, 10, 14, 30);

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
    @DisplayName("Monta a mensagem com o nome do paciente e a data formatada")
    void montaMensagemFormatada() {
        ServicoDeTeste servico = new ServicoDeTeste();

        servico.enviarLembrete("Ana Souza", "ana@email.com", CONSULTA);

        assertEquals(
                List.of("Olá, Ana Souza! Sua consulta está marcada para 10/12/2026 às 14:30."),
                servico.notificacao.mensagens);
    }

    @Test
    @DisplayName("Repassa o contato do paciente ao produto criado")
    void repassaContato() {
        ServicoDeTeste servico = new ServicoDeTeste();

        servico.enviarLembrete("Bruno Lima", "(91) 98888-1111", CONSULTA);

        assertEquals(List.of("(91) 98888-1111"), servico.notificacao.destinatarios);
    }

    @Test
    @DisplayName("Chama o factory method uma vez a cada lembrete enviado")
    void chamaFactoryMethodUmaVezPorEnvio() {
        ServicoDeTeste servico = new ServicoDeTeste();

        servico.enviarLembrete("Ana Souza", "ana@email.com", CONSULTA);
        servico.enviarLembrete("Bruno Lima", "bruno@email.com", CONSULTA);

        assertEquals(2, servico.vezesQueCriou);
        assertEquals(2, servico.notificacao.mensagens.size());
    }

    @Test
    @DisplayName("Registra no log o canal usado, informado pelo próprio produto")
    void registraCanalNoLog() {
        ServicoDeTeste servico = new ServicoDeTeste();

        servico.enviarLembrete("Ana Souza", "ana@email.com", CONSULTA);

        assertTrue(saida.toString(StandardCharsets.UTF_8)
                .contains("(log: lembrete enviado via Falso)"));
    }
}
