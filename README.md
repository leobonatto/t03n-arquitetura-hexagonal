# Arquitetura Hexagonal - T03N

Aplicação Spring Boot implementando arquitetura hexagonal com suporte a processamento síncrono (REST) e assíncrono (Event-Driven via AWS SQS/SNS).

## 🚀 Como Executar

### Modo Desenvolvimento (Recomendado para testes locais)

Para executar sem dependências AWS (SQS desabilitado):

```bash
# Via script
./run-dev.bat

# Ou via Maven
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### Modo Produção (Com SQS)

Para executar com processamento de mensagens SQS:

1. **Configure as credenciais AWS:**
   ```bash
   # Windows PowerShell
   $env:AWS_ACCESS_KEY_ID="sua_access_key"
   $env:AWS_SECRET_ACCESS_KEY="sua_secret_key"

   # Ou permanentemente via variáveis de ambiente do sistema
   ```

2. **Execute a aplicação:**
   ```bash
   # Via script (verifica credenciais automaticamente)
   ./run-prod.bat

   # Ou via Maven
   mvn spring-boot:run -Dspring-boot.run.profiles=prod
   ```

## 📋 Pré-requisitos

- Java 17+
- Maven 3.6+
- (Para modo produção) Credenciais AWS válidas com permissões para SQS

## 🔧 Configurações

### Perfis de Configuração

- **`dev`**: Desenvolvimento local (SQS desabilitado)
- **`prod`**: Produção (SQS habilitado)
- **`default`**: Configuração padrão (atualmente SQS desabilitado)

### Endpoints Disponíveis

- **REST API**: `http://localhost:8080`
- **H2 Console**: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:arq_software`
  - Username: `sa`
  - Password: (vazio)

## 🏗️ Arquitetura

### Clean Architecture / Hexagonal

- **Core/Domain**: Regras de negócio e entidades
- **Application**: Casos de uso e DTOs
- **Infrastructure**: Adaptadores externos (REST, SQS, Database)

### Funcionalidades

- ✅ Processamento síncrono via REST API
- ✅ Processamento assíncrono via AWS SQS
- ✅ Persistência em H2 Database
- ✅ Mapeamento de eventos externos para objetos internos
- ✅ Tratamento de erros e logs estruturados

## 📝 Próximos Passos

1. **Configurar AWS:**
   - Criar fila SQS FIFO: `T03N_LEONARDO_BONATTO_FERNANDES.fifo`
   - Assinar tópico SNS do professor
   - Ativar Raw Message Delivery

2. **Testar Event-Driven:**
   - Enviar mensagens via AWS Console
   - Validar processamento e persistência

3. **Monitoramento:**
   - Verificar logs de processamento
   - Consultar dados no H2 Console

## 🐛 Troubleshooting

### Erro: "The security token included in the request is invalid"

- Verifique se as variáveis de ambiente `AWS_ACCESS_KEY_ID` e `AWS_SECRET_ACCESS_KEY` estão configuradas
- Use o perfil `dev` para desenvolvimento local sem AWS

### Erro: "Queue does not exist"

- Certifique-se de que a fila SQS foi criada no AWS Console
- Verifique se o nome da fila está correto no `application.properties`

### Aplicação não inicia

- Use `run-dev.bat` para modo desenvolvimento
- Verifique logs detalhados com `--debug`