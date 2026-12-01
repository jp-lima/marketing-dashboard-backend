# 📊 Central de Tráfego Pago

Plataforma web que reúne campanhas, resultados e clientes em um único lugar —
projeto de faculdade (Programação de Computadores).

> 🔗 **Frontend:** [github.com/eugabrielnc/projetodeprograma-ao](https://github.com/eugabrielnc/projetodeprograma-ao)
> 🌐 **Deploy (Swagger):** <https://marketing-dashboard-backend-ql9x.onrender.com/swagger-ui/index.html>

---

## 🎯 O problema

Quem trabalha com tráfego pago sobe campanhas no Meta Ads, no Google Ads, no
Instagram e em outras plataformas. Cada uma delas tem o seu próprio painel, com
o seu próprio jeito de mostrar os números. Isso gera três dificuldades:

1. **Dependência de planilhas** — para entender o resultado de cada campanha, o
   gestor precisa exportar dados, cruzar informações e montar as próprias contas.
2. **Informação espalhada** — os dados ficam em várias fontes e o gestor vive
   pulando de um painel para outro.
3. **Cliente longe da campanha** — os clientes que chegaram por essas campanhas,
   o que eles compraram e quanto gastaram ficam sem ligação direta com a
   campanha que os trouxe.

Na prática, o gestor gasta mais tempo montando relatórios do que decidindo onde
investir.

## 💡 A solução: tudo em um só lugar

Uma plataforma única onde o gestor:

- **Cadastra campanhas** para Meta Ads, Google Ads, TikTok e outras plataformas,
  sem precisar abrir cada painel separadamente;
- **Acompanha os resultados de forma centralizada**, com análises já prontas
  (gráficos e métricas do dashboard) — sem planilhas;
- **Vê os clientes gerados por cada campanha** e o histórico de compras de cada
  um, ligando o resultado da campanha à venda que ela trouxe.

O que muda: mais organização, menos trabalho manual e decisões mais rápidas.

---

## ⚙️ Funcionalidades

| Módulo | Descrição |
|---|---|
| **Autenticação** | Registro e login de gestores com JWT |
| **Produtos** | CRUD completo — o que está sendo anunciado |
| **Campanhas** | CRUD completo com plataforma, orçamento, público-alvo e período de exibição |
| **Clientes** | Leads capturados pelas campanhas, atribuídos à campanha de origem |
| **Compras** | Vendas atribuídas a cliente e campanha, com valor e status (Pago / Pendente / Cancelado) |
| **Dashboard** | Métricas e gráficos: vendas por plataforma, vendas ao longo do tempo, top produtos e comparação entre campanhas, com filtros de data e plataforma |
| **Webhooks** | Recebimento de leads e compras "enviados pelas plataformas" (integração simulada) |

> ℹ️ As integrações com as plataformas de anúncios são **simuladas** — é um
> escopo acadêmico, sem chamadas reais a APIs externas.

## 🛠️ Stack

- **Backend:** Java 17 + Spring Boot 4 (Web, Data JPA, Security, Validation)
- **Banco de dados:** PostgreSQL (Supabase)
- **Frontend:** HTML, CSS e JavaScript ([repositório separado](https://github.com/eugabrielnc/projetodeprograma-ao))
- **Documentação da API:** Springdoc OpenAPI (Swagger UI)
- **Outros:** Lombok, JJWT, Dotenv

## 🏗️ Arquitetura

```
controller -> service -> repository -> entity
     ^           v
     +------- mapper (manual, @Component)
```

- IDs auto-gerados (UUID)
- Valores monetários em `BigDecimal`
- Enums persistidos como STRING (`Platform`: META_ADS, TIKTOK, GOOGLE_ADS /
  `PurchaseStatus`: PAID, PENDING, CANCELED)
- Autenticação stateless via filtro JWT

## 🚀 Como rodar

### 1. Configurar variáveis de ambiente

Copie `.env.example` para `.env` e preencha:

```properties
DB_URL=jdbc:postgresql://<host>:5432/postgres?sslmode=require
DB_USER=postgres
DB_PASSWORD=<senha>
JWT_SECRET=<chave-com-32-bytes-ou-mais>
```

### 2. Executar

```bash
# compilar
mvn compile

# rodar localmente
mvn spring-boot:run
```

A aplicação sobe em `http://localhost:8080`.

## 🔑 Acesso de demonstração

| Campo | Valor |
|---|---|
| E-mail | `joao2@gmail.com` |
| Senha | `12345678` |

## 📚 Principais endpoints

| Rota | Descrição |
|---|---|
| `POST /auth/register` · `POST /auth/login` | Registro e login (retorna JWT) |
| `/products` | CRUD de produtos |
| `/campaign` | CRUD de campanhas (inclui `PATCH` para atualização parcial) |
| `/purchases` | Listagem de compras (somente leitura — criadas via webhook) |
| `/analytics` | Métricas e dados dos gráficos do dashboard |
| `POST /webhooks/lead` · `POST /webhooks/purchase` | Recebimento de leads e compras de plataformas externas |

- **Swagger UI (deploy):** <https://marketing-dashboard-backend-ql9x.onrender.com/swagger-ui/index.html>
- **Swagger UI (local):** `http://localhost:8080/swagger-ui/index.html`
- **JSON da API:** `http://localhost:8080/v3/api-docs`

---

_Este projeto foi desenvolvido para fins acadêmicos e as integrações com
plataformas de anúncios são simuladas._

## 📄 Licença

Este projeto está licenciado sob a [MIT License](LICENSE).
