package notificacao;

/** CONCRETE PRODUCT: envio por e-mail (simulado com println). */
public class NotificacaoEmail implements Notificacao {

    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.println("[E-MAIL] Para: " + destinatario);
        System.out.println("         Assunto: Lembrete de consulta");
        System.out.println("         " + mensagem);
    }

    @Override
    public String getCanal() {
        return "E-mail";
    }
}
