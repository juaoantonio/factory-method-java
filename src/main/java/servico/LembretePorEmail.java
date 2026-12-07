package servico;

import notificacao.Notificacao;
import notificacao.NotificacaoEmail;

/** CONCRETE CREATOR: escolhe o canal Email. */
public class LembretePorEmail extends ServicoDeLembrete {

    @Override
    protected Notificacao criarNotificacao() {
        return new NotificacaoEmail();
    }
}
