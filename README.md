# Factory Method em Java: lembretes de consulta

Trabalho prático de **Programação II** — Curso de Ciência da Computação, Faculdade de Computação, Instituto de Ciências Exatas e Naturais (ICEN), Universidade Federal do Pará (UFPA).

- **Autor:** João Antônio Alves Barbosa
- **Professora:** Paula Christina Figueira Cardoso
- **Tema:** padrão de projeto **Factory Method** (criacional)

## O padrão

O Factory Method define um método para criar objetos e deixa as **subclasses decidirem qual classe concreta instanciar** (Gamma et al., 1994). Em vez de espalhar `new ClasseConcreta()` pelo código, a classe base chama um método de criação, e cada subclasse escolhe o que esse método devolve.

## Cenário

Uma clínica envia lembretes de consulta, e cada paciente escolhe o canal: **e-mail, SMS ou WhatsApp**. A regra de negócio (montar a mensagem, enviar e registrar o log) é a mesma para todos; só o canal muda.

| Papel do padrão   | Classe no projeto                                            |
| ----------------- | ------------------------------------------------------------ |
| Product           | `notificacao.Notificacao` (interface)                        |
| ConcreteProduct   | `NotificacaoEmail`, `NotificacaoSMS`, `NotificacaoWhatsApp`  |
| Creator           | `servico.ServicoDeLembrete` (classe abstrata)                |
| ConcreteCreator   | `LembretePorEmail`, `LembretePorSMS`, `LembretePorWhatsApp`  |
| Cliente           | `app.Main`                                                   |

## Diagrama de classes

```mermaid
classDiagram
    direction LR
    class Notificacao {
        <<interface>>
        +enviar(destinatario: String, mensagem: String) void
        +getCanal() String
    }
    class NotificacaoEmail
    class NotificacaoSMS
    class NotificacaoWhatsApp
    class ServicoDeLembrete {
        <<abstract>>
        #criarNotificacao()* Notificacao
        +enviarLembrete(paciente: String, contato: String, consulta: LocalDateTime) void
    }
    class LembretePorEmail {
        #criarNotificacao() Notificacao
    }
    class LembretePorSMS {
        #criarNotificacao() Notificacao
    }
    class LembretePorWhatsApp {
        #criarNotificacao() Notificacao
    }

    Notificacao <|.. NotificacaoEmail
    Notificacao <|.. NotificacaoSMS
    Notificacao <|.. NotificacaoWhatsApp
    ServicoDeLembrete <|-- LembretePorEmail
    ServicoDeLembrete <|-- LembretePorSMS
    ServicoDeLembrete <|-- LembretePorWhatsApp
    ServicoDeLembrete ..> Notificacao : usa
    LembretePorEmail ..> NotificacaoEmail : cria
    LembretePorSMS ..> NotificacaoSMS : cria
    LembretePorWhatsApp ..> NotificacaoWhatsApp : cria
```

Uma versão em imagem está em [`docs/diagrama-uml.png`](docs/diagrama-uml.png).

## Estrutura

```text
src/
├── main/java/
│   ├── notificacao/   Product e ConcreteProducts
│   ├── servico/       Creator e ConcreteCreators
│   └── app/           Main (cliente)
└── test/java/
    ├── notificacao/   testes dos canais
    ├── servico/       testes do Creator, dos criadores e da extensibilidade
    └── app/           teste de ponta a ponta do Main
```

## Como executar

Requisitos: **Java 17+** e **Maven 3.6.3+**.

```bash
# rodar os testes unitários
mvn test

# compilar e executar a demonstração
mvn -q compile
java -cp target/classes app.Main
```

Saída esperada:

```text
[E-MAIL] Para: ana@email.com
         Assunto: Lembrete de consulta
         Olá, Ana Souza! Sua consulta está marcada para 10/12/2026 às 14:30.
   (log: lembrete enviado via E-mail)

[SMS] Para: (91) 98888-1111 -> Olá, Bruno Lima! Sua consulta está marcada para 10/12/2026 às 14:30.
   (log: lembrete enviado via SMS)

[WHATSAPP] Para: (91) 97777-2222 -> Olá, Carla Dias! Sua consulta está marcada para 10/12/2026 às 14:30. Responda 1 para confirmar.
   (log: lembrete enviado via WhatsApp)
```

## Testes unitários

São 17 testes em JUnit 5, divididos em cinco classes:

| Classe de teste           | O que verifica                                                                 |
| ------------------------- | ------------------------------------------------------------------------------ |
| `NotificacaoTest`         | Comportamento de cada canal, incluindo o limite de 160 caracteres do SMS       |
| `ServicoDeLembreteTest`   | Regra de negócio do Creator, isolada com um produto falso                      |
| `CriadoresConcretosTest`  | Cada ConcreteCreator devolve o produto certo, e um objeto novo a cada chamada  |
| `ExtensibilidadeTest`     | Um canal novo (Telegram) funciona sem alterar o código existente               |
| `MainTest`                | A demonstração envia um lembrete por cada canal                                |

O `ServicoDeLembreteTest` mostra uma vantagem prática do padrão: para testar a regra de negócio, basta uma subclasse que devolve um produto falso, sem tocar nos canais reais.

## Adicionando um canal (Princípio Aberto/Fechado)

Para incluir o Telegram, basta criar duas classes. Nenhuma linha do código existente muda:

```java
public class NotificacaoTelegram implements Notificacao {
    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.println("[TELEGRAM] Para: " + destinatario + " -> " + mensagem);
    }

    @Override
    public String getCanal() { return "Telegram"; }
}

public class LembretePorTelegram extends ServicoDeLembrete {
    @Override
    protected Notificacao criarNotificacao() { return new NotificacaoTelegram(); }
}
```

## Referências

- GAMMA, E.; HELM, R.; JOHNSON, R.; VLISSIDES, J. *Padrões de projeto: soluções reutilizáveis de software orientado a objetos*. Porto Alegre: Bookman, 2000.
- SHVETS, A. [Factory Method](https://refactoring.guru/design-patterns/factory-method). Refactoring.Guru.
- [Factory Method Design Pattern](https://sourcemaking.com/design_patterns/factory_method). SourceMaking.

## Uso de inteligência artificial

O assistente Claude (Anthropic) foi usado como apoio na pesquisa de fontes, na sugestão do exemplo inicial de código e dos testes. O código foi revisado, adaptado e testado pelo autor.
