# Kikilo — Sistema de Comandas para Restaurante por Quilo

> 🎓 **Projeto acadêmico** desenvolvido para a disciplina de **Persistência de Objetos (POB)** do curso de Tecnologia em Sistemas para Internet — **IFPB, Campus João Pessoa**.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![db4o](https://img.shields.io/badge/db4o-8.1-4479A1?style=for-the-badge)

## Sobre

Aplicação de console que gerencia as **comandas (cartões)** de um restaurante self-service por quilo. O objetivo da disciplina é exercitar a **persistência orientada a objetos** — armazenar objetos Java diretamente no banco, com seus relacionamentos, sem mapeamento objeto-relacional.

O banco utilizado é o **db4o**, que grava o grafo de objetos de forma nativa e suporta tanto modo *embedded* (arquivo local) quanto *client-server*.

## Modelo de domínio

```
Cartao 1 ──── * Item * ──── 1 Produto
```

| Classe | Responsabilidade |
|---|---|
| `Produto` | Item do cardápio: `nome`, `preco` e a flag `pesado`, que indica venda por quilo (self-service) em vez de por unidade |
| `Item` | Linha de uma comanda: referencia um `Produto`, guarda a `quantidade` (unidades ou quilos) e calcula o `valorItem` |
| `Cartao` | A comanda: `dataHora` de abertura, a lista de itens consumidos e o `valorCartao` total |

O relacionamento `Cartao → Item → Produto` é persistido em cascata (`cascadeOnUpdate` e `cascadeOnActivate`), de modo que gravar um cartão grava toda a sua composição.

## Estrutura

```
src/
├── model/                 # Classes de domínio persistentes
│   ├── Produto.java
│   ├── Item.java
│   └── Cartao.java
├── appconsole/            # Operações executáveis (cada uma tem seu main)
│   ├── Cadastrar.java     # Popula o banco com produtos e comandas
│   ├── Listar.java        # Lista os objetos persistidos
│   ├── Consultar.java     # Consultas do tema (por data, itens de um cartão, cartões com mais de X itens)
│   ├── Alterar.java       # Atualização de objetos
│   └── Deletar.java       # Remoção de objetos
├── util/
│   ├── Util.java          # Conexão com o banco (local ou remoto) — fornecida pelo professor
│   ├── GeradorID.java     # Geração automática de IDs via triggers do db4o — fornecida pelo professor
│   └── ip.properties      # Define se a conexão é local ou remota
docs/                      # Enunciado do projeto e lista de temas
lib/                       # JARs do db4o 8.1
```

> As classes `Util` e `GeradorID` fazem parte do arcabouço disponibilizado pelo **Prof. Fausto Maranhão Ayres** para a disciplina. O trabalho autoral está no pacote `model` e nas operações de `appconsole`.

## Como executar

**Pré-requisitos:** JDK 21+ (o código usa `List.getFirst()`) e os JARs em `lib/` no classpath.

1. Defina o modo de conexão em `src/util/ip.properties`:

   ```properties
   ip=localhost        # banco local (arquivo banco.db4o na pasta do projeto)
   #ip=10.0.71.85      # banco remoto (exige servidor db4o ativo)
   ```

2. Compile e execute a operação desejada:

   ```bash
   javac -cp "lib/*" -d bin $(find src -name "*.java")
   java -cp "bin:lib/*:src" appconsole.Cadastrar
   ```

3. Ordem sugerida na primeira execução: `Cadastrar` → `Listar` → `Consultar` → `Alterar` → `Deletar`.

Em modo local, os arquivos `banco.db4o` e `sequencia.db4o` são criados automaticamente na raiz do projeto.

## Consultas implementadas

- Comandas abertas em uma data específica
- Itens consumidos em uma determinada comanda
- Comandas com mais de *X* itens

---

<sub>Repositório de estudo. O código reflete o escopo e as restrições definidas pelo enunciado da disciplina.</sub>
