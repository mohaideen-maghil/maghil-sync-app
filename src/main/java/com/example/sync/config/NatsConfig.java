package com.example.sync.config;

import io.nats.client.Connection;
import io.nats.client.JetStream;
import io.nats.client.Nats;
import io.nats.client.Options;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NatsConfig implements DisposableBean {

    @Value("${nats.url}")
    private String natsUrl;

    @Value("${nats.token:}")
    private String natsToken;

    private Connection connection;

    @Bean
    public Connection natsConnection() throws Exception {
        Options.Builder ob = new Options.Builder().server(natsUrl);
        if (natsToken != null && !natsToken.isBlank()) {
            ob = ob.token(natsToken);
        }
        connection = Nats.connect(ob.build());
        return connection;
    }

    @Bean
    public JetStream jetStream(Connection connection) throws Exception {
        return connection.jetStream();
    }

    @Override
    public void destroy() throws Exception {
        if (connection != null) {
            connection.close();
        }
    }
}
