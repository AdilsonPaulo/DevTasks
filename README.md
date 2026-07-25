# DevTasks

## Descrição

DevTasks é um aplicativo Android para gerenciamento de tarefas desenvolvido com foco em demonstrar conhecimentos em desenvolvimento Android moderno.

---

## Funcionalidades

### Autenticação

- Login com e-mail e senha
- Cadastro de usuário
- Recuperação de senha
- Persistência da sessão
- Logout

### Gerenciamento de tarefas

- Criar tarefas
- Editar tarefas
- Excluir tarefas
- Marcar tarefas como concluídas
- Pesquisar tarefas
- Filtrar tarefas
- Ordenar tarefas

### Categorias

- Criar categorias
- Editar categorias
- Excluir categorias

### Dashboard

- Tarefas do dia
- Tarefas pendentes
- Estatísticas
- Produtividade semanal
- Produtividade mensal

### Notificações

- Lembretes
- Notificações agendadas

### Configurações

- Tema claro e escuro
- Configurações de notificações
- Preferências persistidas com DataStore

### Sincronização

- Funcionamento offline
- Sincronização automática com Firebase

---

## Tecnologias

- Kotlin
- Jetpack Compose
- Material Design 3
- MVVM
- Clean Architecture
- Hilt
- Room
- Firebase Authentication
- Firebase Firestore
- Firebase Storage
- Retrofit
- Coroutines
- Flow
- DataStore
- Navigation Compose
- JUnit
- MockK
- GitHub Actions

---

## Arquitetura

O projeto utiliza Clean Architecture dividida em três camadas principais.

```
Presentation
    │
    ▼
Domain
    │
    ▼
Data
```

### Presentation

Responsável pela interface da aplicação.

Contém:

- Screens
- Components
- Navigation
- ViewModels
- UI State

### Domain

Responsável pelas regras de negócio.

Contém:

- Models
- Repository Interfaces
- Use Cases

### Data

Responsável pelo acesso aos dados.

Contém:

- Repository Implementations
- Local Data Source
- Remote Data Source
- Room
- Firebase
- Retrofit
- DTOs
- Mappers

---

## Estrutura do projeto

```
app/

core/
    common/
    database/
    datastore/
    network/
    designsystem/

data/
    datasource/
    local/
    remote/
    mapper/
    repository/

domain/
    model/
    repository/
    usecase/

presentation/
    navigation/
    screens/
    components/
    viewmodel/
```

---

## Modelo de domínio

### User

- id
- name
- email

### Task

- id
- title
- description
- category
- priority
- completed
- createdAt
- dueDate

### Category

- id
- name
- color
- icon

### Reminder

- id
- taskId
- reminderDate

Relacionamentos

```
User
 └── Task
      ├── Category
      └── Reminder
```

---

## Requisitos Funcionais

- RF01 - Cadastrar usuário.
- RF02 - Realizar login.
- RF03 - Recuperar senha.
- RF04 - Editar perfil.
- RF05 - Criar categoria.
- RF06 - Editar categoria.
- RF07 - Excluir categoria.
- RF08 - Criar tarefa.
- RF09 - Editar tarefa.
- RF10 - Excluir tarefa.
- RF11 - Marcar tarefa como concluída.
- RF12 - Pesquisar tarefas.
- RF13 - Filtrar tarefas.
- RF14 - Ordenar tarefas.
- RF15 - Visualizar dashboard.
- RF16 - Agendar lembretes.
- RF17 - Receber notificações.
- RF18 - Sincronizar dados.
- RF19 - Utilizar o aplicativo offline.
- RF20 - Alterar configurações.

---

## Requisitos Não Funcionais

- Desenvolvimento em Kotlin.
- Interface construída com Jetpack Compose.
- Arquitetura baseada em Clean Architecture.
- Padrão MVVM.
- Material Design 3.
- Persistência local utilizando Room.
- Sincronização utilizando Firebase.
- Navegação utilizando Navigation Compose.
- Persistência de preferências utilizando DataStore.
- Utilização de Coroutines e Flow.
- Testes unitários para a camada de domínio.
- Compatibilidade com Android 8.0 ou superior.

---

## Decisões Técnicas

| Tecnologia | Motivo |
|------------|--------|
| Kotlin | Linguagem oficial para desenvolvimento Android |
| Jetpack Compose | Framework moderno para construção de interfaces |
| Clean Architecture | Separação de responsabilidades e facilidade de manutenção |
| MVVM | Organização da camada de apresentação |
| Hilt | Injeção de dependência oficial do ecossistema Android |
| Room | Persistência local integrada ao Jetpack |
| Firebase | Autenticação e sincronização em nuvem |
| Retrofit | Consumo de APIs REST |
| Coroutines | Programação assíncrona |
| Flow | Fluxo reativo de dados |

---

## Fluxo de Desenvolvimento

O desenvolvimento seguirá o seguinte fluxo:

1. Criar uma Issue para cada funcionalidade.
2. Criar uma branch baseada na Issue.
3. Desenvolver a funcionalidade.
4. Realizar commits seguindo Conventional Commits.
5. Abrir Pull Request.
6. Realizar merge na branch principal.
7. Encerrar a Issue.

---

## Como executar

Clone o repositório.

```bash
git clone https://github.com/seu-usuario/DevTasks.git
```

Abra o projeto no Android Studio.

Sincronize as dependências do Gradle.

Execute o aplicativo em um dispositivo físico ou em um emulador Android.

---

## Status do Projeto

Em desenvolvimento.