# 🛠️ Comandos Úteis - Sistema de Apoio Emocional

## 🚀 Executar o Projeto

### Opção 1: Maven Wrapper (Recomendado)
```bash
cd c:\TCC-Crud\Cedro
.\mvnw.cmd spring-boot:run
```

### Opção 2: VS Code
- Pressione `F5`
- Ou clique em "Run" na classe `CedroApplication.java`

### Opção 3: IntelliJ IDEA
- Clique no botão ▶️ verde ao lado da classe `CedroApplication`

## 📦 Gerenciar Dependências

### Baixar/Atualizar Dependências
```bash
.\mvnw.cmd clean install
```

### Limpar Build
```bash
.\mvnw.cmd clean
```

### Compilar sem Testes
```bash
.\mvnw.cmd clean install -DskipTests
```

## 🧪 Testar Endpoints

### 1. Registrar Usuário Comum
```bash
curl -X POST http://localhost:8080/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"nome\":\"João Silva\",\"email\":\"joao@email.com\",\"senha\":\"senha123\",\"tipo\":\"USUARIO_RECUPERACAO\"}"
```

### 2. Registrar Profissional
```bash
curl -X POST http://localhost:8080/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"nome\":\"Dr. Maria\",\"email\":\"maria@email.com\",\"senha\":\"senha123\",\"tipo\":\"PROFISSIONAL_SAUDE\"}"
```

### 3. Registrar Admin
```bash
curl -X POST http://localhost:8080/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"nome\":\"Admin\",\"email\":\"admin@email.com\",\"senha\":\"admin123\",\"tipo\":\"ADMIN\"}"
```

### 4. Login
```bash
curl -X POST http://localhost:8080/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"email\":\"joao@email.com\",\"senha\":\"senha123\"}"
```

### 5. Listar Profissionais (Público)
```bash
curl http://localhost:8080/usuarios/profissionais
```

### 6. Listar Usuários (Requer Token)
```bash
curl http://localhost:8080/usuarios ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

### 7. Criar Agendamento (Requer Token)
```bash
curl -X POST http://localhost:8080/agendamentos ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI" ^
  -d "{\"psicologoId\":2,\"dataHora\":\"2026-03-15T14:30:00\"}"
```

## 🗄️ SQL Server

### Criar Banco de Dados
```sql
CREATE DATABASE ApoioEmocionalDB;
GO

USE ApoioEmocionalDB;
GO
```

### Verificar Tabelas Criadas
```sql
SELECT TABLE_NAME 
FROM INFORMATION_SCHEMA.TABLES 
WHERE TABLE_TYPE = 'BASE TABLE';
```

### Ver Usuários Cadastrados
```sql
SELECT id, nome, email, tipo, aprovado, dataCriacao 
FROM Usuarios;
```

### Ver Agendamentos
```sql
SELECT a.id, 
       p.nome as paciente, 
       ps.nome as psicologo, 
       a.dataHora, 
       a.status
FROM Agendamentos a
JOIN Usuarios p ON a.paciente_id = p.id
JOIN Usuarios ps ON a.psicologo_id = ps.id;
```

### Aprovar Profissional Manualmente
```sql
UPDATE Usuarios 
SET aprovado = 1 
WHERE tipo = 'PROFISSIONAL_SAUDE' AND id = 2;
```

## 🔍 Logs e Debug

### Ver Logs da Aplicação
Os logs aparecem no console onde você executou o projeto.

### Ativar Logs SQL Detalhados
Já está configurado em `application.properties`:
```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### Ver Queries Executadas
Procure no console por linhas começando com `Hibernate:`

## 🐛 Troubleshooting

### Erro: "Port 8080 already in use"
```bash
# Windows: Encontrar processo usando porta 8080
netstat -ano | findstr :8080

# Matar processo (substitua PID pelo número encontrado)
taskkill /PID <PID> /F
```

### Erro: "Cannot connect to SQL Server"
1. Verifique se SQL Server está rodando
2. Confirme usuário e senha em `application.properties`
3. Teste conexão:
```bash
sqlcmd -S localhost -U seu_usuario -P sua_senha
```

### Erro: "JAVA_HOME not defined"
```bash
# PowerShell
$env:JAVA_HOME="C:\Program Files\Java\jdk-17"

# CMD
set JAVA_HOME=C:\Program Files\Java\jdk-17
```

### Limpar Cache do Maven
```bash
.\mvnw.cmd clean
rmdir /s /q target
```

## 📊 Postman

### Importar Coleção
1. Abra Postman
2. File → Import
3. Selecione `Postman_Collection.json`

### Configurar Variável de Token
1. Faça login e copie o token
2. Em Postman: Collections → Variables
3. Crie variável `token` com o valor copiado
4. Use `{{token}}` nos headers

## 🔄 Git

### Inicializar Repositório
```bash
cd c:\TCC-Crud\Cedro
git init
git add .
git commit -m "Backend completo - Sistema de Apoio Emocional"
```

### Criar .gitignore
```bash
echo target/ > .gitignore
echo .mvn/ >> .gitignore
echo *.log >> .gitignore
echo application-local.properties >> .gitignore
```

## 📝 Gerar Documentação

### JavaDoc
```bash
.\mvnw.cmd javadoc:javadoc
```

### Ver JavaDoc Gerado
Abra: `target/site/apidocs/index.html`

## 🎯 Produtividade

### Hot Reload (Spring DevTools)
Já está configurado! Basta salvar o arquivo e a aplicação recarrega automaticamente.

### Atalhos VS Code
- `F5` - Executar com debug
- `Ctrl+Shift+P` - Command Palette
- `Ctrl+Space` - Autocompletar
- `F12` - Ir para definição
- `Shift+F12` - Ver referências

### Atalhos IntelliJ
- `Shift+F10` - Executar
- `Shift+F9` - Debug
- `Ctrl+Alt+L` - Formatar código
- `Ctrl+N` - Buscar classe
- `Ctrl+Shift+N` - Buscar arquivo

## 🚀 Deploy (Futuro)

### Gerar JAR
```bash
.\mvnw.cmd clean package -DskipTests
```

### Executar JAR
```bash
java -jar target/Cedro-0.0.1-SNAPSHOT.jar
```

### Configurar Perfil de Produção
Crie `application-prod.properties` com configurações de produção.

```bash
java -jar target/Cedro-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

---

## 📚 Recursos Úteis

- [Spring Boot Docs](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring Security Docs](https://docs.spring.io/spring-security/reference/)
- [JWT.io](https://jwt.io/) - Decodificar tokens JWT
- [SQL Server Docs](https://learn.microsoft.com/sql/sql-server/)

---

**Dica:** Salve este arquivo para referência rápida durante o desenvolvimento! 💡
