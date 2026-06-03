# Comparative Performance Analysis: Spring MVC vs. Spring WebFlux

Este repositório contém a infraestrutura técnica, o código-fonte das APIs e os cenários de testes de carga desenvolvidos para o Trabalho de Conclusão de Curso (TCC) intitulado: **"Análise Comparativa de Desempenho e Consumo de Recursos entre Spring MVC e Spring WebFlux sob Restrição de Hardware"**.

O objetivo desta pesquisa é avaliar o comportamento, a resiliência e a eficiência de recursos entre arquiteturas síncronas (*blocking I/O*) e reativas (*non-blocking I/O*) sob condições estritas de estresse e concorrência massiva.

---

## Estrutura do Repositório

A organização do projeto foi projetada seguindo as melhores práticas de DevOps para garantir um ambiente isolado, controlado e 100% reprodutível:

```text
├── mvc/                     # API Síncrona baseada em Spring MVC e Tomcat (JDBC)
├── webflux/                 # API Reativa baseada em Spring WebFlux e Netty (R2DBC)
├── database/                # Script de população do banco de dados (reprodutibilidade)
│   └── seed-products.sql    # Carga em massa (seed) da base de dados de produtos
├── load-tests/              # Scripts de testes de carga automatizados com K6
│   └── cenario_01_stress.js # Configuração do cenário de estresse com K6
├── assets/                  # Boxplots estatísticos (gerados com Python/Seaborn)
└── docker-compose.yml       # Orquestração do ecossistema completo do experimento
```

## Infraestrutura Tecnológica (Stack)

Graças à conteinerização, o ambiente simula uma arquitetura de microsserviços real de ponta a ponta:

- **Java 25:** Linguagem base utilizada no desenvolvimento das APIs Spring.
- **PostgreSQL:** Banco de dados relacional para persistência de dados.
- **InfluxDB:** Banco de dados de séries temporais (*Time Series*) configurado para coletar e armazenar as métricas em tempo real geradas pelo K6.
- **Grafana:** Painel visual rico para monitoramento e observabilidade em tempo real durante as rodadas de testes.
- **Spring Boot APIs:** Containers individuais para cada framework sendo avaliado.

## Como Rodar o Experimento
### Pré-requisitos

Certifique-se de ter instalado em sua máquina operacional:

- Docker e Docker Compose
- K6 (Ferramenta de testes de carga da Grafana Labs)

### Passo 1: Subir todo o Ecossistema

Para inicializar as APIs, o banco de dados e a stack de monitoramento de forma isolada, execute o seguinte comando na raiz do repositório:

``` 
docker-compose up -d 
```

**Nota sobre o Schema:** As tabelas do banco de dados são geradas automaticamente pelas próprias aplicações Spring Boot durante a inicialização do ecossistema.

### Passo 2: Popular a Base de Dados (Seed via Terminal Docker)
Com os containers ativos, execute o script SQL de população de produtos diretamente no terminal do container do PostgreSQL para garantir a massa de dados necessária para a reprodutibilidade dos testes:

```
docker exec -i postgres-tcc psql -U postgres -d tcc_db < database/seed-products.sql
```

### Passo 3: Verificar Roteamento e Painéis

Após a subida e população, os serviços estarão disponíveis nos seguintes endereços locais:
- **API Spring MVC:** `http://localhost:8080`
- **API Spring WebFlux:** `http://localhost:8081`
- **Grafana Dashboards:** `http://localhost:3000`  
  - **Credentials:** Usuário: `admin` | Senha: `admin` *(Senha definida no docker-compose e usuário padrão do Grafana).*

### Passo 4: Disparar os Testes de Carga (K6)
Execute os scripts de teste de carga apontando o alvo para a porta da API desejada e direcionando os resultados em tempo real para o coletor do InfluxDB:

```
# Executando o cenário de latência de rede e exportando as métricas para o InfluxDB
k6 run --out influxdb=http://localhost:8086/k6 load-tests/cenario_01_networkLatency.js
```

## Autor
- Arthur Sena de Sousa
- Orientador: Dângelo Silva Miranda