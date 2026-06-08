# 🚀 Stack Society Orbital System - Stack Society

## 📌 Sobre o Projeto

O **Stack Society Orbital System** é uma aplicação desenvolvida para a Global Solution FIAP 2026, alinhada ao tema **"Tecnologia Espacial Aplicada a Desafios Reais"**.

A solução simula um sistema de monitoramento ambiental baseado em satélites, capaz de coletar dados de sensores, gerar leituras automaticamente, identificar situações de risco e emitir alertas para auxiliar na tomada de decisões.

O sistema demonstra como tecnologias espaciais podem ser utilizadas para monitorar eventos ambientais críticos como:

- 🔥 Focos de incêndio
- 🌳 Desmatamento
- 🌡️ Temperaturas extremas
- 💧 Risco de enchentes
- ☁️ Emissão elevada de CO₂
- 🌵 Baixa umidade

Toda a simulação é persistida em banco de dados, permitindo o armazenamento do histórico de monitoramentos realizados.

---

# 🎯 Objetivo

Desenvolver uma solução que utilize conceitos da economia espacial para monitorar eventos ambientais por meio de satélites e sensores, simulando a coleta e análise de dados orbitais para geração automática de alertas.

---

# 🛰️ Funcionalidades

### Satélites

- Cadastrar satélite
- Listar satélites
- Buscar satélite por ID
- Atualizar satélite
- Remover satélite

### Sensores

- Cadastrar sensor
- Listar sensores
- Buscar sensor por ID
- Atualizar sensor
- Remover sensor

### Alertas

- Listar alertas
- Buscar alerta por ID
- Buscar alertas por satélite
- Buscar alertas por sensor
- Buscar alertas críticos

### Monitoramento

- Simular Monitoramento
- Listar Monitoramentos

---

# 🛠️ Tecnologias Utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- Banco H2
- PostgreSQL
- Maven

---

# 📂 Estrutura do Projeto

```text
src
│
├── model
│   ├── Satelite
│   ├── Sensor
│   ├── Alerta
│   ├── Monitoramento
│   └── LeituraSensor
│
├── repository
│
├── service
│
├── util
│
├── exception
│
└── config
```

---

# 🧠 Conceitos Aplicados

### Programação Orientada a Objetos

- Encapsulamento
- Abstração
- Herança
- Polimorfismo

### Spring Framework

- Injeção de Dependência
- Camada Service
- Camada Repository

### Banco de Dados

- Relacionamentos JPA
- Persistência de Dados
- Consultas Customizadas

### Tratamento de Exceções

- Exceções personalizadas
- Validação de dados
- Controle de erros de execução

---

# 🛰️ Fluxo da Aplicação

```text
┌────────────────────┐
│ Cadastro Satélite  │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Cadastro Sensor    │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Simular            │
│ Monitoramento      │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Gerar Leituras     │
│ dos Sensores       │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Analisar Dados     │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Detectar Riscos    │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Gerar Alertas      │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Salvar Histórico   │
│ de Monitoramento   │
└────────────────────┘
```

---

# 🗄️ Modelo de Dados

```text
Satelite
    │
    ├── Sensor
    │      │
    │      └── LeituraSensor
    │
    └── Monitoramento
                    │
                    └── Alerta
```

---

# 🚨 Exemplo de Simulação

```text
Monitoramento iniciado...

Satélite: Sentinel-1

Sensor TEMPERATURA
Leitura: 47.8

Sensor FOCO_CALOR
Leitura: 92.4

ALERTA CRÍTICO:
Incêndio de grande proporção detectado

Monitoramento concluído.

Sensores analisados: 2
Alertas gerados: 1
```

---

# ⚙️ Como Executar

### Clonar o projeto

```bash
git clone <url-do-repositorio>
```

### Entrar na pasta

```bash
cd gs-space-monitor
```

### Executar

```bash
mvn spring-boot:run
```

---

# 👥 Integrantes

| Nome | RM |
|--------|--------|
| Giovanni Romano Provazi | 560434 |
| Leonardo Fernandes Mesquita | 559623 |
| Guilherme Augusto Caseiro | 559765 |
| Vitor de Lima Domingues | 561008 |
| Caio Berardo de Araújo | 560357 |


---

# 🌎 Alinhamento com os ODS

## ODS 9
Indústria, Inovação e Infraestrutura

## ODS 11
Cidades e Comunidades Sustentáveis

## ODS 13
Ação Contra a Mudança Global do Clima

## ODS 2
Fome Zero e Agricultura Sustentável

---

# 🎓 Global Solution FIAP 2026
