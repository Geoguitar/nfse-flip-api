package br.com.nfsecloud.modules.adn.client;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.util.Map;
/**
 * Cliente ADN: os caminhos e parâmetros devem ser conferidos contra o Swagger/manual da versão
 * habilitada para o contribuinte. Não assumir que produção restrita e produção têm o mesmo host.
 */
@Component
public class AdnClient {
 private final RestClient client;
 public AdnClient(RestClient.Builder builder,@Value("${app.adn.base-url}") String baseUrl){
  this.client=builder.baseUrl(baseUrl).build();
 }
 public byte[] getDfeByNsu(String nsu){
  return client.get().uri("/DFe/{nsu}",nsu).retrieve().body(byte[].class);
 }
 public byte[] getNfseEvents(String accessKey){
  return client.get().uri("/NFSe/{key}/Eventos",accessKey).retrieve().body(byte[].class);
 }
}
