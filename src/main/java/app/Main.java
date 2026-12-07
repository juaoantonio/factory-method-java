package app;

import java.time.LocalDateTime;

import servico.LembretePorEmail;
import servico.LembretePorSMS;
import servico.LembretePorWhatsApp;
import servico.ServicoDeLembrete;

/** CLIENTE: só usa o tipo abstrato ServicoDeLembrete. */
public class Main {

    public static void main(String[] args) {
        LocalDateTime consulta = LocalDateTime.of(2026, 12, 10, 14, 30);

        // O canal é escolhido uma única vez, conforme a preferência de cada paciente.
        ServicoDeLembrete servico;

        servico = new LembretePorEmail();
        servico.enviarLembrete("Ana Souza", "ana@email.com", consulta);

        servico = new LembretePorSMS();
        servico.enviarLembrete("Bruno Lima", "(91) 98888-1111", consulta);

        servico = new LembretePorWhatsApp();
        servico.enviarLembrete("Carla Dias", "(91) 97777-2222", consulta);
    }
}
