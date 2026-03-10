# Sistema de Apoio Emocional - Backend

## Tecnologias
- Java 17
- Spring Boot 3.2.0
- Spring Security + JWT
- Spring Data JPA
- SQL Server
- Bean Validation

## Arquitetura
- REST API
- DTO Pattern
- Service Layer
- Repository Pattern
- Separação em camadas

## Configuração

### 1. Banco de Dados
Configure o SQL Server no `application.properties`:
```properties
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=ApoioEmocionalDB
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

### 2. Executar o Projeto
```bash
./mvnw spring-boot:run
```

## Endpoints da API

### Autenticação

#### 1. Registrar Usuário
**POST** `/auth/register`

```json
{
  "nome": "João Silva",
  "email": "joao.silva@email.com",
  "senha": "senhaSegura123",
  "tipo": "USUARIO_RECUPERACAO"
}
```

Tipos disponíveis: `ADMIN`, `PROFISSIONAL_SAUDE`, `USUARIO_RECUPERACAO`

**Resposta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "tipo": "Bearer"
}
```

#### 2. Login
**POST** `/auth/login`

```json
{
  "email": "joao.silva@email.com",
  "senha": "senhaSegura123"
}
```

**Resposta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "tipo": "Bearer"
}
```

### Usuários (Requer Autenticação)

**Header obrigatório:**
```
Authorization: Bearer {seu_token_aqui}
```

#### 3. Listar Todos os Usuários
**GET** `/usuarios`

#### 4. Buscar Usuário por ID
**GET** `/usuarios/{id}`

#### 5. Atualizar Usuário
**PUT** `/usuarios/{id}`

```json
{
  "nome": "João Silva Atualizado",
  "senha": "novaSenha123"
}
```

#### 6. Deletar Usuário
**DELETE** `/usuarios/{id}`

#### 7. Listar Profissionais Aprovados (Público)
**GET** `/usuarios/profissionais`

#### 8. Aprovar Profissional (Apenas ADMIN)
**PATCH** `/usuarios/{id}/aprovar`

### Agendamentos (Requer Autenticação)

#### 9. Criar Agendamento
**POST** `/agendamentos`

```json
{
  "psicologoId": 2,
  "dataHora": "2026-03-15T14:30:00"
}
```

**Regra de Negócio:** O sistema valida conflito de horários automaticamente.

#### 10. Listar Agendamentos do Paciente
**GET** `/agendamentos/paciente/{pacienteId}`

#### 11. Listar Agendamentos do Psicólogo
**GET** `/agendamentos/psicologo/{psicologoId}`

#### 12. Atualizar Status do Agendamento
**PATCH** `/agendamentos/{id}/status?status=CONFIRMADO`

Status disponíveis: `AGENDADO`, `CONFIRMADO`, `CANCELADO`, `CONCLUIDO`

#### 13. Cancelar Agendamento
**DELETE** `/agendamentos/{id}`

## Testes no Postman

### Fluxo Completo de Teste

1. **Registrar um usuário comum:**
   - POST `/auth/register` com tipo `USUARIO_RECUPERACAO`
   - Copie o token retornado

2. **Registrar um profissional:**
   - POST `/auth/register` com tipo `PROFISSIONAL_SAUDE`
   - Profissional ficará com `aprovado=false`

3. **Registrar um admin:**
   - POST `/auth/register` com tipo `ADMIN`
   - Copie o token do admin

4. **Aprovar o profissional (como admin):**
   - PATCH `/usuarios/{id_profissional}/aprovar`
   - Use o token do admin no header

5. **Criar agendamento (como usuário comum):**
   - POST `/agendamentos`
   - Use o token do usuário comum
   - Informe o ID do profissional aprovado

6. **Tentar criar agendamento no mesmo horário:**
   - POST `/agendamentos` com mesmo horário
   - Deve retornar erro de conflito

## Estrutura do Projeto

```
src/main/java/tcc/Cedro/
├── controller/
│   ├── AuthController.java
│   ├── UsuarioController.java
│   └── AgendamentoController.java
├── dto/
│   ├── request/
│   │   ├── LoginRequest.java
│   │   ├── RegistroRequest.java
│   │   └── AgendamentoRequest.java
│   └── response/
│       ├── AuthResponse.java
│       └── UsuarioResponse.java
├── entity/
│   ├── enums/
│   │   ├── TipoUsuario.java
│   │   └── StatusAgendamento.java
│   ├── Usuario.java
│   └── Agendamento.java
├── exception/
│   ├── BusinessException.java
│   └── GlobalExceptionHandler.java
├── repository/
│   ├── UsuarioRepository.java
│   └── AgendamentoRepository.java
├── security/
│   ├── CustomUserDetailsService.java
│   ├── JwtAuthenticationFilter.java
│   ├── JwtService.java
│   └── SecurityConfig.java
├── service/
│   ├── AuthService.java
│   ├── UsuarioService.java
│   └── AgendamentoService.java
└── CedroApplication.java
```

## Requisitos Funcionais Implementados

- ✅ RF01 – Cadastro de usuários
- ✅ RF02 – Login com autenticação segura (JWT)
- ✅ RF03 – CRUD de usuários
- ✅ RF04 – Aprovação de profissionais
- ✅ RF05 – CRUD de agendamentos
- ✅ RF06 – Validação de conflito de horários
- ✅ RF07 – Listagem de profissionais

## Requisitos Não Funcionais Implementados

- ✅ RNF01 – API REST segura com JWT
- ✅ RNF02 – Arquitetura escalável em camadas
- ✅ RNF03 – Código organizado (Clean Code)
- ✅ RNF04 – Validação de dados (Bean Validation)
- ✅ RNF05 – Tratamento global de exceções

## Próximos Passos

Para implementar as demais tabelas (PerfilPsicologo, Especialidades, Mensagens, etc.), 
siga o mesmo padrão:

1. Criar Entity em `entity/`
2. Criar Repository em `repository/`
3. Criar DTOs em `dto/request` e `dto/response`
4. Criar Service em `service/`
5. Criar Controller em `controller/`

O padrão está estabelecido e funcionando!


## Novas Funcionalidades Implementadas

### Perfil de Psicólogo

#### 14. Criar Perfil de Psicólogo
**POST** `/perfis-psicologo/usuario/{usuarioId}`

```json
{
  "registroProfissional": "CRP 12345",
  "biografia": "Psicólogo especializado em terapia cognitivo-comportamental",
  "precoConsulta": 150.00,
  "especialidadesIds": [1, 2]
}
```

#### 15. Listar Todos os Perfis
**GET** `/perfis-psicologo`

#### 16. Buscar Perfil por Usuário
**GET** `/perfis-psicologo/usuario/{usuarioId}`

### Especialidades

#### 17. Listar Especialidades
**GET** `/especialidades`

#### 18. Criar Especialidade (Apenas ADMIN)
**POST** `/especialidades`

```json
{
  "nome": "Terapia Cognitivo-Comportamental",
  "descricao": "Abordagem focada em pensamentos e comportamentos"
}
```

### Sistema de Mensagens

#### 19. Criar Conversa
**POST** `/conversas?pacienteId=1&psicologoId=2`

#### 20. Listar Minhas Conversas
**GET** `/conversas/minhas`

#### 21. Enviar Mensagem
**POST** `/conversas/{conversaId}/mensagens`

```json
{
  "conteudo": "Olá, gostaria de agendar uma consulta"
}
```

**Regra de Segurança:** Apenas participantes da conversa podem enviar mensagens.

#### 22. Listar Mensagens da Conversa
**GET** `/conversas/{conversaId}/mensagens`

**Regra de Segurança:** Apenas participantes da conversa podem visualizar as mensagens.

## Fluxo Completo de Uso

### 1. Cadastro e Perfil de Psicólogo
```bash
# 1. Registrar como profissional
POST /auth/register
{
  "nome": "Dr. João",
  "email": "joao@psi.com",
  "senha": "senha123",
  "tipo": "PROFISSIONAL_SAUDE"
}

# 2. Admin aprova o profissional
PATCH /usuarios/{id}/aprovar

# 3. Criar especialidades (se não existirem)
POST /especialidades
{
  "nome": "Terapia Cognitivo-Comportamental"
}

# 4. Criar perfil do psicólogo
POST /perfis-psicologo/usuario/{usuarioId}
{
  "registroProfissional": "CRP 12345",
  "biografia": "Especialista em TCC",
  "precoConsulta": 150.00,
  "especialidadesIds": [1]
}
```

### 2. Sistema de Mensagens
```bash
# 1. Criar conversa entre paciente e psicólogo
POST /conversas?pacienteId=1&psicologoId=2

# 2. Enviar mensagem
POST /conversas/1/mensagens
{
  "conteudo": "Olá, preciso de ajuda"
}

# 3. Listar mensagens
GET /conversas/1/mensagens

# 4. Listar todas as conversas do usuário
GET /conversas/minhas
```

## Tabelas Implementadas

✅ **Usuarios** - Gerenciamento de usuários  
✅ **Agendamentos** - Sistema de agendamentos com validação de conflito  
✅ **PerfilPsicologo** - Perfil profissional dos psicólogos  
✅ **Especialidades** - Especialidades dos profissionais  
✅ **PsicologoEspecialidade** - Relacionamento Many-to-Many (gerenciado pelo JPA)  
✅ **Conversas** - Conversas entre pacientes e psicólogos  
✅ **Mensagens** - Sistema de mensagens com segurança  

## Tabelas Pendentes (Para Expansão)

⏳ **Pagamentos** - Sistema de pagamento de consultas  
⏳ **LogsAuditoria** - Registro de ações do sistema  

## Regras de Segurança Implementadas

1. **Autenticação JWT** - Todas as rotas protegidas requerem token
2. **Controle de Acesso** - Roles (ADMIN, PROFISSIONAL_SAUDE, USUARIO_RECUPERACAO)
3. **Validação de Mensagens** - Apenas participantes da conversa podem enviar/visualizar
4. **Aprovação de Profissionais** - Apenas ADMIN pode aprovar
5. **Validação de Conflito** - Sistema impede agendamentos conflitantes
