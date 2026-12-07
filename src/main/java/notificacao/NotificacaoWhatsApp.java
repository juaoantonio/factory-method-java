package notificacao;

/** CONCRETE PRODUCT: WhatsApp pede confirmação ao paciente. */
public class NotificacaoWhatsApp implements Notificacao {

    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.println("[WHATSAPP] Para: " + destinatario + " -> "
                + mensagem + " Responda 1 para confirmar.");
    }

    @Override
    public String getCanal() {
        return "WhatsApp";
    }
}
