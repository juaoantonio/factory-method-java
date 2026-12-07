package notificacao;

/**
 * PRODUCT: contrato comum a todos os canais de notificação.
 * O resto do sistema só conhece esta interface.
 */
public interface Notificacao {
    void enviar(String destinatario, String mensagem);
    String getCanal();
}
