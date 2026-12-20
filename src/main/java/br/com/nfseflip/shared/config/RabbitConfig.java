package br.com.nfseflip.shared.config;
import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
 public static final String SYNC_QUEUE = "nfse.sync";
 @Bean
 Queue syncQueue() {
  return QueueBuilder.durable(SYNC_QUEUE).withArgument("x-dead-letter-exchange", "nfse.dlx").build();
 }
 @Bean
 DirectExchange deadLetterExchange() {
  return new DirectExchange("nfse.dlx");
 }
}
