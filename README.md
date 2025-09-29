
# Técnicas de Programação – Exercício com Threads



## 🎯 Objetivo

Praticar o uso de **threads em Java** comparando um processamento **síncrono (single-thread)** com abordagens **paralelas** utilizando:

-  `ExecutorService`

-  `CompletableFuture`

-  `parallelStream`



---



## 📂 Estrutura do Projeto

```

src/

└── App.java # Versão síncrona inicial

dados.txt # Arquivo de entrada

```



---



## 📄 O Arquivo de Entrada (`dados.txt`)

Exemplo de conteúdo fornecido:

```

Registro1

Registro2

Registro3

Registro4

Registro5

```



## 📊 O que observar

- Na versão **síncrona**, cada linha é processada uma de cada vez (tempo total = nº de linhas × 500ms).

- Posteriormente você deverá criar versões paralelas utilizando **ExecutorService**, **CompletableFuture** e **parallelStream** para comparar tempos e saídas.







## 💡 Dicas

- Note que cada linha é **independente**: isso torna o problema ideal para paralelização.

- O `ExecutorService` permite **controlar o número de threads**.

- O `CompletableFuture` permite **compor tarefas assíncronas**.

- O `parallelStream` facilita o processamento paralelo em coleções, mas sem controle sobre o pool.

