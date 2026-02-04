# PetShop - Sistema de Controle de Banho

## 📋 Descrição da Atividade

Escreva um código onde temos o controle de banho de um petshop. A máquina de banhos dos pets deve ter as seguintes operações:

### Operações Disponíveis

1. Dar banho no pet
2. Abastecer com água
3. Abastecer com shampoo
4. Verificar nível de água
5. Verificar nível de shampoo
6. Verificar se tem pet no banho
7. Colocar pet na máquina
8. Retirar pet da máquina
9. Limpar máquina

## 🔧 Regras de Implementação

A implementação deve seguir as seguintes regras:

- ✅ A máquina de banho deve permitir **somente 1 pet por vez**
- 💧 Cada banho realizado irá consumir **10 litros de água** e **2 litros de shampoo**
- 📊 A máquina tem capacidade máxima de **30 litros de água** e **10 litros de shampoo**
- 🚿 Se o pet for retirado da máquina sem estar limpo, será necessário **limpar a máquina** para permitir a entrada de outro pet
- 🧹 A limpeza da máquina irá consumir **3 litros de água** e **1 litro de shampoo**
- ⚡ O abastecimento de água e shampoo deve permitir **2 litros por vez** que for acionado

## 📁 Estrutura do Projeto

```
PetShop/
├── src/
│   ├── PetShop.java      # Classe principal com menu interativo
│   ├── PetMachine.java   # Lógica da máquina de banho
│   └── Pet.java          # Modelo do Pet
├── bin/                  # Arquivos compilados
└── lib/                  # Dependências (se houver)
```

## 🚀 Como Executar

1. Compile o projeto:
```bash
javac -d bin src/*.java
```

2. Execute a aplicação:
```bash
java -cp bin PetShop
```

## 💻 Uso do Sistema

Ao executar o programa, será exibido um menu interativo com todas as operações disponíveis. Selecione a opção desejada digitando o número correspondente.
