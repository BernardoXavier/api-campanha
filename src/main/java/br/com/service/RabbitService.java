package br.com.service;


//import br.com.eicon.core.cadastro.CadastroPadrao;
import br.com.dto.CadastroDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.concurrent.atomic.AtomicBoolean;

@ApplicationScoped
public class RabbitService {

    private static final String QUEUE_NAME = "fila.notificacao";
    private final ObjectMapper mapper = new ObjectMapper();
    private Connection connection;
    private Channel channel;
    private final AtomicBoolean ready = new AtomicBoolean(false);

    /** Enfileira e retorna imediatamente (sem confirms, sem round trip extra). */
    public void enviar(CadastroDTO dto) {
        if (!ready.get()) {
            // degrade gracioso: apenas loga e retorna
            System.err.println("[Rabbit] Producer ainda não está pronto. Mensagem descartada ou bufferize aqui se quiser.");
            return;
        }
        try {
            byte[] body = mapper.writeValueAsBytes(dto);

            // Publica no default exchange "" (routingKey = nome da fila)
            AMQP.BasicProperties props = new AMQP.BasicProperties.Builder()
                    .contentType("application/json")
                    .deliveryMode(2) // persistente
                    .build();

            channel.basicPublish("", QUEUE_NAME, props, body);
            // não chama waitForConfirms: fire-and-forget
        } catch (Exception e) {
            // não rethrow para não travar o fluxo do endpoint
            e.printStackTrace();
        }
    }
}
