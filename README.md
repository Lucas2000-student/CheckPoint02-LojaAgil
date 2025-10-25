# API Loja Ágil - Sistema de Gerenciamento de Inventário

## 📋 Sobre o Projeto
API REST para gerenciamento do inventário de uma loja de alimentos, permitindo o cadastro e consulta de categorias e itens com paginação e filtros.

## 🏗️ Modelagem

### Entidades Principais

#### Categoria
- **id**: Identificador único (auto-increment)
- **nome**: Nome da categoria (único, case-insensitive)
- **descricao**: Descrição opcional
- **dataCriacao**: Data de criação automática
- **itens**: Lista de itens associados

#### Item
- **id**: Identificador único (auto-increment)
- **nome**: Nome do produto
- **descricao**: Descrição opcional
- **valorUnitario**: Preço unitário (≥ 0)
- **quantidadeEstoque**: Quantidade disponível (≥ 0)
- **unidadeMedida**: Unidade de venda (kg, unidade, etc.)
- **categoria**: Categoria associada (obrigatória)
- **dataCriacao**: Data de criação automática

### Decisões de Modelagem
1. **Unicidade de Categorias**: Constraints no banco e validação em serviço
2. **Validações Rigorosas**: Bean Validation + validações customizadas
3. **Paginação**: Implementada em todos os endpoints de listagem
4. **Filtros Flexíveis**: Por nome (case-insensitive) e categoria
5. **Tratamento de Erros**: Códigos HTTP apropriados e mensagens claras

## 🚀 Como Executar

### Pré-requisitos
- Java 21
- Gradle 7+

### Execução
```bash
# Clonar o projeto
git clone <url-do-projeto>

# Entrar no diretório
cd quitanda-api

# Executar
./gradlew bootRun

# Ou compilar e executar
./gradlew build
java -jar build/libs/quitanda-1.0.0.jar