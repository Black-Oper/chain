# Chain of Responsibility - Sistema de Aprovação de Compras

## 📋 Descrição

Implementação do padrão de projeto **Chain of Responsibility** para sistema de aprovação de compras com diferentes níveis de autoridade.

## 🎯 Objetivo

Encapsular a cadeia de responsabilidade de forma que o programador precise conhecer apenas a classe de alto nível, sem se preocupar com a sequência de encadeamento ou construção dos objetos concretos.

## 🏗️ Estrutura

- **absHandler**: Classe abstrata base da cadeia
- **compradorHandler**: Aprova compras até R$ 1.000
- **gerenteHandler**: Aprova compras até R$ 50.000
- **diretorHandler**: Aprova qualquer valor
- **AprovadorCompras**: Facade que encapsula toda a cadeia

## 💡 Como Usar

```java
// Instanciar o aprovador
AprovadorCompras aprovador = new AprovadorCompras();

// Solicitar aprovação
aprovador.aprovarCompra(500);     // Comprador aprova
aprovador.aprovarCompra(25000);   // Gerente aprova
aprovador.aprovarCompra(100000);  // Diretor aprova
```

## ✅ Vantagens da Encapsulação

- Simplicidade de uso
- Baixo acoplamento
- Fácil manutenção
- Programador não precisa conhecer a cadeia interna

## 🚀 Execução

```bash
javac AprovadorCompras.java
java TesteChain
```

## 📊 Saída Esperada

```
Teste 1 - Valor: 500
Compra autorizada para o comprador

Teste 2 - Valor: 25000
Compra autorizada para o gerente

Teste 3 - Valor: 100000
Compra autorizada para o diretor
```