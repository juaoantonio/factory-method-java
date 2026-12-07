package servico;

import notificacao.Notificacao;
import notificacao.NotificacaoWhatsApp;

/** CONCRETE CREATOR: escolhe o canal WhatsApp. */
public class LembretePorWhatsApp extends ServicoDeLembrete {

    @Override
    protected Notificacao criarNotificacao() {
        return new NotificacaoWhatsApp();
    }
}
