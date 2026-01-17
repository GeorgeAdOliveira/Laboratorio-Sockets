# 📡 Laboratório de Sockets – Serviço de Mensagens

## 👨‍💻 Autor

George Azevedo de Oliveira

---

## 📌 Descrição do Projeto

Este projeto consiste no desenvolvimento de uma aplicação distribuída baseada no paradigma
cliente/servidor, utilizando a API de sockets da linguagem Java.

O sistema implementa um serviço de mensagens, no qual um servidor armazena um conjunto
de mensagens e atende requisições de múltiplos clientes por meio de conexões TCP.

Cada cliente pode solicitar uma mensagem específica, solicitar uma mensagem aleatória
ou receber uma mensagem de erro caso o número solicitado seja inválido.

O servidor utiliza uma arquitetura multithread, criando uma thread para cada cliente conectado,
e a comunicação é realizada de forma persistente, permitindo que várias requisições sejam
realizadas na mesma conexão.

---

## 🛠️ Tecnologias Utilizadas

- Java (Sockets TCP)
- ServerSocket e Socket
- DataInputStream e DataOutputStream
- Multithreading
- Terminal / Console

---

## 📁 Estrutura do Projeto

```
laboratorio-sockets/
    ├── mensagens.txt
    ├── README.md
    └── src/   
        ├── MessageServer.java
        └── MessageClient.java
```

---

## ▶️ Como Executar o Projeto

### 1️⃣ Pré-requisitos

- Java JDK 17 ou superior instalado
- VS Code ou outro editor de sua preferência
- Terminal (PowerShell, CMD ou Git Bash)

Verifique se o Java está instalado:`

```
java -version
ou 
javac -version
```

---

### 2️⃣ Compilar o Projeto

Abra o terminal na pasta raiz do projeto e execute:

```
javac src\MessageServer.java src\MessageClient.java
```

---

### 3️⃣ Executar o Servidor

Ainda na pasta raiz do projeto, execute:

```
java -cp src MessageServer
```

O servidor será iniciado na porta 5000 e ficará aguardando conexões de clientes.

---

### 4️⃣ Executar o Cliente

Abra um novo terminal e execute:

```
java -cp src MessageClient
```

Siga as instruções exibidas no terminal para solicitar mensagens ao servidor.

---

## 🧪 Exemplos de Execução

### Execução do Servidor

Exemplo de saída no terminal:

Servidor iniciado na porta 5000...


![](imagens/10.png)

---

### Execução do Cliente

Exemplo de interação com o cliente:

Digite o numero da mensagem (0 aleatoria): 1  
Encerrar conexao? (true/false): false  

Mensagem: A persistencia e o caminho para o sucesso.

![](imagens/11.png)

---

## 📄 Observações Importantes

- O arquivo mensagens.txt deve estar localizado na raiz do projeto
- A primeira linha do arquivo indica o número total de mensagens
- Cada mensagem possui no máximo 100 caracteres
- Para evitar problemas de codificação no Windows, as mensagens exibidas no terminal
  não utilizam acentuação no código fonte


---

## 📚 Considerações Finais

Este projeto atende aos requisitos propostos no Laboratório de Sockets, demonstrando
o uso de comunicação cliente/servidor, definição de protocolo, concorrência por meio
de múltiplas threads e persistência de conexões utilizando sockets em Java.
