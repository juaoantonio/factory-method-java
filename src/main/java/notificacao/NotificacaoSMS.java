package notificacao;

/** CONCRETE PRODUCT: SMS tem limite de 160 caracteres. */
public class NotificacaoSMS implements Notificacao {

    private static final int LIMITE = 160;

    @Override
    public void enviar(String destinatario, String mensagem) {
        String texto = mensagem.length() > LIMITE
                ? mensagem.substring(0, LIMITE - 3) + "..."
                : mensagem;
        System.out.println("[SMS] Para: " + destinatario + " -> " + texto);
    }

    @Override
    public String getCanal() {
        return "SMS";
    }
}
