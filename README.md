# RAG_ChatService
# ChatService (Spring Boot, Java 21)

Local dev:
- Profile: `local`
- H2 persistence: `./data` open h2 using http://localhost:8080/h2-console (file-mode jdbc url = jdbc:h2:file:./data/chatdb)
- API key header: `X-API-KEY: local-secret-key`
- Run: `mvn spring-boot:run -Dspring-boot.run.profiles=local`
- Docker: `docker compose up --build`