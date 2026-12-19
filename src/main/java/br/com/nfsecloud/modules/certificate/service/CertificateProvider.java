package br.com.nfsecloud.modules.certificate.service;
import javax.net.ssl.SSLContext;
import java.util.UUID;
/** Abstração para A1 (PKCS#12) e A3 (PKCS#11/token). Nunca expõe chave privada à API. */
public interface CertificateProvider {
 SSLContext buildClientSslContext(UUID certificateId);
}
