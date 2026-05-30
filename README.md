# MVC Web – Cadastro de Alunos

Projeto didático em **Spring Boot + Thymeleaf** que demonstra na prática o padrão
arquitetural **MVC (Model–View–Controller)**, conectando *diagrama → código → execução*.

---

## Arquitetura

A separação física das pastas reflete a separação arquitetural:

```
mvc-web-alunos/
├─ src/
│  └─ main/
│     ├─ java/com/exemplo/mvc/
│     │  ├─ model/
│     │  │  └─ Aluno.java              # MODEL
│     │  ├─ controller/
│     │  │  └─ AlunoController.java    # CONTROLLER
│     │  └─ MvcApplication.java        # Classe principal (sobe a aplicação)
│     └─ resources/
│        ├─ templates/
│        │  ├─ alunos-form.html        # VIEW (formulário)
│        │  └─ alunos-lista.html       # VIEW (lista)
│        └─ application.properties
├─ pom.xml
└─ README.md
```

### Papel de cada camada

| Camada | Arquivo | Responsabilidade | O que NÃO faz |
|--------|---------|------------------|---------------|
| **Model** | `Aluno.java` | Entidade + regra de negócio (validação de nome e matrícula) | Não conhece HTTP nem HTML |
| **Controller** | `AlunoController.java` | Coordena: recebe a requisição, aciona o Model e escolhe a View | Não valida regra de negócio nem renderiza HTML |
| **View** | `alunos-form.html` / `alunos-lista.html` | Apresenta os dados recebidos do Controller | Não busca dados nem aplica regra de negócio |

### Fluxo da requisição

```
Navegador  →  GET /alunos   →  Controller  →  View (alunos-form)
Navegador  →  POST /alunos  →  Controller  →  Model (cria/valida Aluno)  →  View (alunos-lista)
```

---

## Como executar

### Pré-requisitos
- **Java 17+**
- **Maven** (ou usar o wrapper, se presente)

### Extensões recomendadas no VS Code
- Extension Pack for Java
- Spring Boot Extension Pack

### Passos
1. Clonar o repositório:
   ```bash
   git clone https://github.com/SEU_USUARIO/mvc-web-alunos.git
   ```
2. Abrir a pasta no VS Code (`File → Open Folder`) e aguardar a importação do Maven.
3. Executar de uma das formas:
   - Abrir `MvcApplication.java` e clicar em **▶ Run**; ou
   - No terminal:
     ```bash
     mvn spring-boot:run
     ```
4. Acessar no navegador:
   ```
   http://localhost:8080/alunos
   ```

---

## Funcionalidades
- Formulário de cadastro de alunos (nome + matrícula).
- Validação de regra de negócio no Model (campos obrigatórios).
- Listagem dos alunos cadastrados.
- Exibição de mensagem de erro quando a validação falha.

> Observação: os dados são armazenados **em memória** (lista). Ao reiniciar a
> aplicação, a lista é zerada. Em um projeto real, essa camada seria substituída
> por um banco de dados.
