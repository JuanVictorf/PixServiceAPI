# Pix Service REST API

API RESTful para gerenciamento de chaves PIX, desenvolvida em Spring Boot.

## 📋 Pré-requisitos

- Java 21
- Maven
- Docker e Docker Compose
- PostgreSQL 16
- Flyway

## 🚀 Configuração do Ambiente

### 1. Banco de Dados com Docker

O projeto já possui um arquivo `docker-compose.yml` configurado com todas as opções necessárias. Para iniciar o contêiner do PostgreSQL, execute:

```bash
docker-compose up -d
```

### 2. Configuração da Aplicação

As configurações da aplicação estão em `src/main/resources/application.properties`:

```properties
# Configuração do banco de dados
spring.datasource.url=jdbc:postgresql://localhost:5432/pix_db
spring.datasource.username=pix_user
spring.datasource.password=pix_pass

# Configuração do JPA/Hibernate
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false

# Flyway
spring.flyway.enabled=true
```

## 🛠️ Executando a Aplicação

1. Inicie o contêiner do PostgreSQL (se ainda não estiver rodando):
   ```bash
   docker-compose up -d
   ```

2. Inicie a aplicação através da sua IDE ou linha de comando.

A aplicação estará disponível em `http://localhost:8080`

## 🔄 Migrações com Flyway

O projeto utiliza Flyway para gerenciar migrações de banco de dados. As configurações atuais são:

- Migrações habilitadas: `spring.flyway.enabled=true`
- Validação do schema: `spring.jpa.hibernate.ddl-auto=validate` (não altera o schema, apenas valida)
- Localização dos scripts: `src/main/resources/db/migration/`

Padrão de nomenclatura dos arquivos de migração:
- `V1__Descricao_da_migracao.sql`
- `V2__Outra_migracao.sql`

A validação do schema está configurada para apenas validar as entidades JPA contra o banco de dados, sem fazer alterações automáticas.

## 🧪 Testes

### Testes Unitários

Os testes unitários estão localizados em `src/test/java` e podem ser executados através da sua IDE ou com o comando:


### Testes de Integração

Os testes de integração estão localizados em `src/test/java` e podem ser executados através da sua IDE ou com o comando:


## 🚀 Requisitos Funcionais

### 1. Gerenciamento de Carteiras

#### 1.1 Criar Carteira
- **Endpoint**: `POST /wallets`
- **Descrição**: Cria uma nova carteira digital
- **Resposta de Sucesso**: 201 Created com os dados da carteira criada
- **Exemplo de Uso**:
  ```bash
  curl --location --request POST 'http://localhost:8080/wallets'
  ```

### 2. Gerenciamento de Chaves PIX

#### 2.1 Cadastrar Chave PIX
- **Endpoint**: `POST /wallets/{walletId}/pix-keys`
- **Descrição**: Registra uma nova chave PIX para uma carteira
- **Tipos de Chave Suportados**: EMAIL, PHONE, EVP
- **Validações**:
  - Email deve conter @
  - Telefone deve estar no formato +5511999999999 (11-15 dígitos)
  - EVP deve ser um UUID válido
  - **Exemplo de Uso**:
    ```bash
    curl --location 'http://localhost:8080/wallets/8d76a561-5a01-412a-90b7-16eaca04d60b/pix-keys' \
    --header 'Content-Type: application/json' \
    --data '{
    "type": "teste",
    "key": "8e1f25b4-8903-11ee-b9d1-0242ac120003"
    }
    '
  ```

### 3. Operações Financeiras

#### 3.1 Consultar Saldo
- **Endpoint**: `GET /wallets/{walletId}/balance`
- **Parâmetros Opcionais**:
  - `at`: Data/hora para consulta de saldo histórico
- **Exemplos**:
  ```bash
  # Saldo atual
  curl --location 'http://localhost:8080/wallets/8d76a561-5a01-412a-90b7-16eaca04d60b/balance'
  
  # Saldo histórico
  curl --location 'http://localhost:8080/wallets/8d76a561-5a01-412a-90b7-16eaca04d60b/balance?at=2025-11-25T22%3A10%3A00Z'
  ```

#### 3.2 Realizar Depósito
  ``` bash
  curl --location 'http://localhost:8080/wallets/8d76a561-5a01-412a-90b7-16eaca04d60b/deposit' \
    --header 'Content-Type: application/json' \
    --data '{
    "amount": "75"
    }'
  ```

#### 3.3 Realizar Saque
- **Endpoint**: `POST /wallets/{walletId}/withdraw`
- **Corpo da Requisição**:
  ```bash
  curl --location 'http://localhost:8080/wallets/8d76a561-5a01-412a-90b7-16eaca04d60b/withdraw' \
    --header 'Content-Type: application/json' \
    --data '{
    "amount": "25"
    }'
  ```

### 4. Transferências PIX

#### 4.1 Realizar Transferência PIX
- **Endpoint**: `POST /pix/transfers`
- **Headers Obrigatórios**:
  - `X-Idempotency-Key`: Chave para garantir idempotência da operação
- **Corpo da Requisição**:
  ```json
  {
    "fromWalletId": "wallet-origem-123",
    "toPixKey": "chave-pix-destino",
    "amount": 75.30
  }
  ```
- **Exemplo de Uso**:
  ``` bash
  curl --location 'http://localhost:8080/pix/transfers' \
    --header 'X-Idempotency-Key: 123e4567-e89b-12d3-a456-426614174014' \
    --header 'Content-Type: application/json' \
    --data '{
    "fromWalletId": "8d76a561-5a01-412a-90b7-16eaca04d60b",
    "toWalletId": "wallet-2222",
    "amount": "25"
    }'
  ```

## 📦 Collection do Postman

Uma collection do Postman está disponível para facilitar os testes dos endpoints da API.

## 🛡️ Variáveis de Ambiente Importantes

- `SPRING_DATASOURCE_URL`: URL de conexão com o banco de dados
- `SPRING_DATASOURCE_USERNAME`: Usuário do banco de dados
- `SPRING_DATASOURCE_PASSWORD`: Senha do banco de dados

## 🚦 Concorrência e Resiliência

### 🔒 Prevenção de Condições de Corrida

O sistema implementa estratégias robustas para lidar com concorrência:

1. **Bloqueio Pessimista**
   - Todas as operações financeiras utilizam bloqueio de linha no banco de dados
   - Garante que transações concorrentes não possam modificar os mesmos registros simultaneamente
   - Implementado via `@Lock(LockModeType.PESSIMISTIC_WRITE)`

2. **Idempotência**
   - Todas as operações críticas aceitam um `X-Idempotency-Key` no cabeçalho
   - Chaves de idempotência são armazenadas e validadas antes do processamento
   - Evita processamento duplicado em caso de retentativas

3. **Isolamento de Transações**
   - Transações com nível de isolamento adequado para operações financeiras
   - Garante consistência mesmo em cenários de concorrência

## 📊 Observabilidade

### Logs Estruturados

- **Log**: estruturado para fácil processamento
- **Campos Padrões utilizados**:
  - `level`: Nível do log (INFO, WARN, ERROR, etc.)
  - `message`: Mensagem descritiva
  - `endToEndId`: Identificador de ponta a ponta para rastreabilidade
  - `idempotencyKey`: Chave de idempotência da operação
  - `walletId`: Identificador da carteira envolvida
  - `amount`: Valor da operação (quando aplicável)

## 🔍 Rastreabilidade e Auditoria

### Ledger Imutável

Todas as operações financeiras geram entradas em um ledger imutável que inclui:
- Identificador único da transação
- Timestamp preciso
- Tipo de operação (DEPOSIT, WITHDRAW, PIX_SEND, PIX_RECEIVE)
- Valor da operação
- Identificação das carteiras envolvidas
- Status da operação
