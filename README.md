# 📦 Sistema de Inventário

> Sistema de gerenciamento de produtos via terminal, desenvolvido em Java puro como parte dos meus estudos de back-end.

![Status](https://img.shields.io/badge/Status-Conclu%C3%ADdo-brightgreen?style=flat-square)
![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![License](https://img.shields.io/badge/License-MIT?style=flat-square)

---

## 💡 Sobre o Projeto

Sistema de inventário desenvolvido em Java para rodar no terminal (console). O objetivo foi praticar lógica de programação, estrutura de dados e os fundamentos da **Programação Orientada a Objetos** em um projeto funcional e real.

---

## ✅ Funcionalidades

- [x] Cadastrar novo produto
- [x] Listar todos os produtos
- [x] Remover produto do inventário
- [ ] Editar produto *(planejado)*
- [ ] Salvar dados em arquivo/banco *(planejado)*

---

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Finalidade |
|------------|------------|
| Java 17+   | Linguagem principal |
| Git & GitHub | Versionamento |

---

## 🚀 Como Rodar o Projeto

### Pré-requisitos

- [Java JDK 17+](https://adoptium.net/) instalado
- [Git](https://git-scm.com/) instalado

### Passo a passo

```bash
# 1. Clone o repositório
git clone https://github.com/Ryan22-ai/sistema-inventario-java.git

# 2. Entre na pasta do projeto
cd sistema-inventario-java

# 3. Compile o projeto
javac -d bin src/*.java

# 4. Execute
java -cp bin Main
```

> ✅ Não precisa de banco de dados nem dependências externas — roda direto com Java!

---

## 📁 Estrutura do Projeto

```
sistema-inventario-java/
├── src/
│   ├── Main.java
│   ├── Produto.java
│   └── Inventario.java
├── .gitignore
└── README.md
```

---

## 🧠 Aprendizados

Este foi um dos meus primeiros projetos completos em Java. Durante o desenvolvimento, pratiquei:

- **Orientação a Objetos** — criação de classes, atributos e métodos
- **ArrayList** — para armazenar e manipular a lista de produtos em memória
- **Scanner** — para capturar entradas do usuário via terminal
- **Estruturas de controle** — loops e condicionais para o menu interativo
- **Organização de código** — separando responsabilidades em classes diferentes

---

## 🔮 Próximas Melhorias

- [ ] Persistência de dados com MySQL
- [ ] Funcionalidade de editar produto
- [ ] Filtro por categoria
- [ ] Refatoração usando padrão MVC

---

## Autor

**Ryan Nicolas**

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=flat-square&logo=linkedin&logoColor=white)](https://linkedin.com/in/ryan-linhares)
[![Gmail](https://img.shields.io/badge/Gmail-D14836?style=flat-square&logo=gmail&logoColor=white)](mailto:ryan22.nicolas@gmail.com)
[![GitHub](https://img.shields.io/badge/GitHub-181717?style=flat-square&logo=github&logoColor=white)](https://github.com/Ryan22-ai)

---

⭐ Se este projeto te ajudou de alguma forma, deixa uma estrela!
