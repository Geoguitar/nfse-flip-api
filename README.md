# NFS-e Flip API

Base inicial de uma API REST modular em Java 21 + Spring Boot, PostgreSQL, Flyway, RabbitMQ e MinIO.

## Requisitos
- JDK 21
- Maven 3.9+
- Docker / Docker Compose

## Subir dependências
```bash
docker compose up -d
cp .env.example .env
```
Configure as variáveis no ambiente do processo Java e execute:
```bash
mvn spring-boot:run
```
Swagger: http://localhost:8080/swagger-ui/index.html

## Estado desta entrega
Inclui fundação Maven, configuração, migração inicial, JWT, entidades iniciais, armazenamento MinIO, fila RabbitMQ, endpoints-base de login/empresa/sincronização e cliente ADN inicial.

## Próximas entregas obrigatórias
1. Outbox transacional para publicar jobs sem perda entre banco e RabbitMQ.
2. CRUD completo de organizações, usuários, empresas, memberships e RBAC.
3. Implementação de upload seguro A1 e integração PKCS#11 A3 específica por fabricante/ambiente.
4. Cliente ADN com mTLS por certificado, endpoints e headers confirmados na versão do Swagger contratada, tratamento de 429/503, gzip, paginação e schemas.
5. Parser XML versionado por XSD oficial, persistência idempotente e controle de NSU por contexto.
6. Workers, DLQ, retentativas e monitoramento.
7. DANFSe conforme manual vigente, retenções, livros fiscais e exportações.
8. Testes de integração com ambiente de produção restrita.

## Segurança antes de produção
Os valores padrão do Compose são apenas para desenvolvimento. Troque todas as senhas e JWT_SECRET. Não exponha MinIO/RabbitMQ publicamente. Não registre senha de certificado nem conteúdo sensível do XML em logs.
