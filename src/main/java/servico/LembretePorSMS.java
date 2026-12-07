package servico;

import notificacao.Notificacao;
import notificacao.NotificacaoSMS;

/** CONCRETE CREATOR: escolhe o canal SMS. */
public class LembretePorSMS extends ServicoDeLembrete {

    @Override
    protected Notificacao criarNotificacao() {
        return new NotificacaoSMS();
    }
}
