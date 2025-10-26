# 📚 Documentação do Sistema de Gerenciamento de Benefícios

## 🎯 Visão Geral

Sistema para gerenciamento de benefícios com arquitetura em camadas, utilizando Spring Boot e EJB. A solução permite criar, consultar, atualizar e excluir benefícios, além de operações financeiras como transferências e atualizações de valores.

## 🏗️ Arquitetura

```
Frontend → Backend (Spring) → EJB (Regras de Negócio) → Banco de Dados
```

### 📦 Componentes Principais

- **Módulo Backend**: API REST usando Spring Boot
- **Módulo EJB**: Regras de negócio e persistência
- **Modelo de Dados**: Entidade Beneficio com controle de versão (JPA)

## 💼 Funcionalidades

- ✅ CRUD completo de benefícios
- 💰 Atualização atômica de valores
- 🔄 Transferência entre benefícios
- 🛡️ Validações de regras de negócio

## 🔍 Principais Classes

### 🌐 API REST (Backend)

- `BeneficioController`: Endpoints REST para gerenciamento de benefícios
- `BeneficioAdapter`: Adaptador entre a API REST e o serviço EJB

### ⚙️ Regras de Negócio (EJB)

- `BeneficioEjbService`: Implementação das operações de negócio
- `BeneficioSpecs`: Especificações e validações de regras de negócio
- `BusinessRule`: Interface funcional para regras de negócio compostas

### 📋 Modelo

- `Beneficio`: Entidade JPA com campos como id, nome, descrição, valor e status

## 🔒 Controle Transacional

- Operações financeiras usam bloqueio otimista (`LockModeType.OPTIMISTIC_FORCE_INCREMENT`)
- Controle de versão para evitar atualizações concorrentes

## 📝 Exemplos de Uso

### Criar um Benefício

```http
POST /v1/beneficios
{
  "nome": "Vale Refeição",
  "descricao": "Benefício para alimentação",
  "valor": 500.00
}
```

### Transferir Valor

```http
POST /v1/beneficios/1/transferir/2?valor=100.00
```

### Atualizar Valor

```http
PUT /v1/beneficios/1/valor?novoValor=600.00
```

## ✅ Boas Práticas Implementadas

1. **Separação de Responsabilidades**: Camadas bem definidas (API, Adaptador, Serviço)
2. **Validações Robustas**: Regras de negócio compostas e reutilizáveis
3. **Controle de Concorrência**: Bloqueio otimista para operações financeiras
4. **Documentação API**: Swagger/OpenAPI para documentar endpoints
5. **Logs**: Registro de operações para auditoria e depuração
6. **Testes**: Cobertura de testes unitários e de integração

## 🚀 Como Executar

1. Compile os módulos: `mvn clean install`
2. Inicie o servidor de aplicação
3. Acesse a API REST: `http://localhost:8081/api/v1/beneficios`

## 📘 Documentação da API (Swagger)

A aplicação utiliza Swagger/OpenAPI para documentação interativa da API:

1. Acesse o Swagger UI: `http://localhost:8081/api/swagger-ui.html`
2. Visualize a especificação OpenAPI: `http://localhost:8081/api/api-docs`

Com o Swagger UI, você pode:
- 📝 Explorar todos os endpoints disponíveis
- 🔍 Visualizar modelos de dados e parâmetros
- ⚡ Testar as APIs diretamente pelo navegador
- 📥 Baixar a especificação OpenAPI
