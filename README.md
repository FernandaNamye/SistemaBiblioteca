# 📚 Library Management System

Sistema desktop para gerenciamento de bibliotecas desenvolvido com **JavaFX** e **Spring Boot**. O projeto foca em oferecer uma experiência de usuário fluida e um controle de dados robusto para a gestão de acervos e empréstimos.

## 🚀 Tecnologias Utilizadas
* **Java 21**: Linguagem base do projeto.
* **Spring Boot 3**: Framework para gerenciamento de injeção de dependências e persistência.
* **JavaFX**: Biblioteca para construção da interface gráfica rica e responsiva.
* **Spring Data JPA / Hibernate**: Abstração da camada de dados e ORM.
* **MySQL**: Banco de Dados Relacional para persistência de longo prazo.
* **Maven**: Gerenciador de dependências e automação de build.

## 📸 Demonstração do Sistema

Abaixo, as principais interfaces do sistema em operação:

### 🏠 Dashboard e Mural de Avisos
A porta de entrada do sistema com acesso rápido às principais funções.
![Tela de Início](src/main/resources/imagens/screenshotsProjeto/telaAbertura.png.png)

### 🔄 Gestão de Empréstimos e Status "Renovado"
Interface de gestão de prazos. Note o feedback visual na coluna **Status** após a ação de renovação.
![Consultar Empréstimos](src/main/resources/imagens/screenshotsProjeto/consultarEmprestimos.png.png)

### 📖 Gerenciamento de Acervo
Listagem detalhada de todas as obras cadastradas com filtros de busca inteligentes.
![Consultar Acervo](src/main/resources/imagens/screenshotsProjeto/consultarAcervo.png.png)

### ➕ Cadastros (Obras e Leitores)
Formulários intuitivos para a expansão do catálogo e registro de novos usuários.
<p align="center">
  <img src="src/main/resources/imagens/screenshotsProjeto/adicionarNovaObra.png.png" width="48%" />
  <img src="src/main/resources/imagens/screenshotsProjeto/cadastroLeitores.png.png" width="48%" />
</p>

---

## 🏗️ Modelagem de Dados (Database Schema)

O banco de dados foi projetado seguindo as normas de integridade referencial, utilizando o motor **InnoDB** do MySQL para suporte a transações e chaves estrangeiras.

### 📊 Diagrama de Entidades e Relacionamentos
![Esquema do Banco de Dados](src/main/resources/imagens/screenshotsProjeto/Captura%20de%20ecrã%202026-05-08%20033959.jpg)

### 🗄️ Dicionário de Tabelas

#### 1. Tabela: `/emprestar`
Tabela associativa que conecta Leitores a Livros, gerenciando o ciclo de vida do empréstimo.
| Coluna | Tipo | Atributos | Descrição |
| :--- | :--- | :--- | :--- |
| `id_emprestimo` | INT | PK, AI | Identificador único do registro. |
| `data_emprestimo`| DATE | NOT NULL | Data de retirada do exemplar. |
| `data_prevista` | DATE | NOT NULL | Data calculada para devolução. |
| `data_real`     | DATE | NULL | Data da entrega efetiva. |
| `id_livro`      | INT | FK | Relacionamento com `acervo_bb(id)`. |
| `id_usuario`    | INT | FK | Relacionamento com `leitores(id_leitor)`. |
| `status`        | ENUM | NOT NULL | Estados: `ATIVO`, `ATRASADO`, `DEVOLVIDO`, `RENOVADO`. |

#### 2. Tabela: `acervo_bb`
Repositório central de obras literárias.
| Coluna | Tipo | Descrição |
| :--- | :--- | :--- |
| `id` | INT | PK, AI. Identificador da obra. |
| `nome_obra` | VARCHAR(255)| Título do livro. |
| `nome_autor` | VARCHAR(255)| Autor responsável. |
| `editora` | VARCHAR(100)| Empresa publicadora. |
| `genero` | VARCHAR(50) | Categoria literária. |
| `status_item` | VARCHAR(20) | Disponibilidade física do item. |

#### 3. Tabela: `leitores`
Cadastro de usuários ativos na biblioteca.
| Coluna | Tipo | Atributos | Descrição |
| :--- | :--- | :--- | :--- |
| `id_leitor` | INT | PK, AI | Identificador único do membro. |
| `nome` | VARCHAR(255)| NOT NULL | Nome completo. |
| `email` | VARCHAR(100)| UNIQUE | E-mail para notificações. |
| `telefone` | VARCHAR(20) | - | Telefone de contato. |
| `data_cadastro` | DATE | NOT NULL | Data de adesão ao sistema. |

#### 4. Tabela: `autenticacao`
Camada de segurança para acesso administrativo.
| Coluna | Tipo | Descrição |
| :--- | :--- | :--- |
| `id` | INT | PK, AI. ID do administrador. |
| `login` | VARCHAR(50) | Nome de usuário único. |
| `senha` | VARCHAR(255)| Hash da senha (armazenamento seguro). |

---

### 🛠️ Script de Evolução do Schema
Para implementar a funcionalidade de renovação via código Java, a estrutura foi atualizada com o seguinte comando SQL:
```sql
ALTER TABLE `/emprestar` 
MODIFY COLUMN status ENUM('ATIVO', 'ATRASADO', 'DEVOLVIDO', 'RENOVADO');