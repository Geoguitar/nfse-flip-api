package br.com.nfsecloud.modules.certificate.service;
import org.springframework.stereotype.Component;
import javax.net.ssl.*;
import java.io.InputStream;
import java.nio.file.*;
import java.security.*;
import java.util.UUID;
/** Base A1: em produção, buscar bytes/senha em secret manager e storage cifrado, não em diretório público. */
@Component
public class A1Pkcs12CertificateProvider {
 public SSLContext build(Path pfxPath, char[] password) {
  try(InputStream in=Files.newInputStream(pfxPath)){
   KeyStore ks=KeyStore.getInstance("PKCS12"); ks.load(in,password);
   KeyManagerFactory kmf=KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm()); kmf.init(ks,password);
   TrustManagerFactory tmf=TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm()); tmf.init((KeyStore)null);
   SSLContext ctx=SSLContext.getInstance("TLS"); ctx.init(kmf.getKeyManagers(),tmf.getTrustManagers(),new SecureRandom()); return ctx;
  }catch(Exception e){throw new IllegalStateException("Falha ao carregar certificado A1",e);}
 }
}
