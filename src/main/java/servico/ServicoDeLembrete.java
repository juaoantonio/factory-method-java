package servico;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import notificacao.Notificacao;

/**
 * CREATOR: contém a regra de negócio (montar e enviar o lembrete)
 * e declara o factory method criarNotificacao().
 */
public abstract class ServicoDeLembrete {

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm");

    /** FACTORY METHOD: cada subclasse decide qual Notificacao criar. */
    protected abstract Notificacao criarNotificacao();

    /** Regra de negócio: funciona sem saber qual canal concreto está usando. */
    public void enviarLembrete(String paciente, String contato, LocalDateTime consulta) {
        String mensagem = "Olá, " + paciente + "! Sua consulta está marcada para "
                + consulta.format(FORMATO) + ".";

        Notificacao notificacao = criarNotificacao(); // chamada ao factory method
        notificacao.enviar(contato, mensagem);

        System.out.println("   (log: lembrete enviado via " + notificacao.getCanal() + ")");
        System.out.println();
    }
}
