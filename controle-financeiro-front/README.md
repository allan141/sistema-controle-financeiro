# 💰 Sistema de Controle Financeiro

Aplicação full stack para gerenciamento financeiro pessoal, permitindo o controle de receitas, despesas e análise por categoria.

---

## 🚀 Tecnologias utilizadas

### Backend

* Java 17
* Spring Boot
* Spring Data JPA
* MySQL
* Maven

### Frontend

* Angular
* TypeScript
* HTML / CSS

---

## 📌 Funcionalidades

### 👤 Usuários

* Cadastro de usuário
* Listagem de usuários

### 🏷️ Categorias

* Cadastro de categorias
* Listagem de categorias

### 💸 Lançamentos

* Cadastro de receitas e despesas
* Listagem de lançamentos
* Filtro por usuário

### 📊 Dashboard financeiro

* Total de receitas
* Total de despesas
* Saldo final
* Resumo por mês e ano
* Resumo por categoria

---

## 📡 Endpoints principais

### Usuários

```http
POST /usuarios
GET /usuarios
```

### Categorias

```http
POST /categorias
GET /categorias
```

### Lançamentos

```http
POST /lancamentos
GET /lancamentos
GET /lancamentos/usuario/{usuarioId}
```

### Dashboard

```http
GET /dashboard/usuario/{usuarioId}
GET /dashboard/usuario/{usuarioId}/resumo?mes=3&ano=2026
GET /dashboard/usuario/{usuarioId}/categorias?mes=3&ano=2026
```

---

## 🖥️ Como rodar o projeto

### Backend

1. Configure o banco MySQL:

```sql
CREATE DATABASE controle_financeiro;
```

2. Configure o `application.properties`

3. Execute:

```bash
./mvnw spring-boot:run
```

---

### Frontend

1. Acesse a pasta:

```bash
cd controle-financeiro-web
```

2. Instale dependências:

```bash
npm install
```

3. Rode o projeto:

```bash
ng serve
```

4. Acesse:

```text
http://localhost:4200
```

---

## 🔗 Integração

* Backend: http://localhost:8080
* Frontend: http://localhost:4200

---

## 📷 Futuras melhorias

* Autenticação com JWT
* Gráficos com Chart.js
* Deploy na nuvem (Render / Railway / Vercel)
* Interface mais avançada (Angular Material)

---

## 👨‍💻 Autor

**Allan Arthur Cavalcante**

* GitHub: https://github.com/allan141
* LinkedIn: https://www.linkedin.com/in/allancavalcante-dev/
