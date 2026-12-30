# Gestão de Loja de Roupas

Sistema de gestão para loja de roupas, com controle de estoque por cor e tamanho.

Projeto próprio, em desenvolvimento.

## O que já funciona

- Cadastro de produto com nome, preço e variações de cor e tamanho
- Entrada de peças no estoque
- Reserva de peças para venda condicional
- Devolução e venda das peças reservadas
- Validações de preço, quantidade, saldo e variação repetida

## Venda condicional

A cliente leva peças para provar em casa e decide depois com quais vai ficar.

| Ação | Disponível | Reservado |
|---|---|---|
| Entrada de 5 peças | 5 | 0 |
| Cliente leva 5 | 0 | 5 |
| Devolve 3 | 3 | 2 |
| Compra 2 | 3 | 0 |

## Tecnologias

- Java 21
- Maven
- JUnit 5

## Como rodar os testes

Com Java 21 e Maven instalados:

```
mvn test
```

No VS Code, com o Extension Pack for Java, os testes também rodam pela aba Testing.

## Próximas etapas

- [ ] API REST com Spring Boot e SQL Server
- [ ] Telas em Angular com PO UI
- [ ] Vendas, trocas e login
- [ ] Integração SOAP com serviço simulado de nota fiscal
- [ ] Docker

## Autor

Gabriel Tomé Gomes | [github.com/GabrielGomes55](https://github.com/GabrielGomes55)