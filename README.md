# Factory Method — Sistema de Notificações

## Descrição

Este projeto apresenta a implementação do padrão criacional **Factory Method** em Java, aplicado a um sistema de envio de notificações por e-mail e SMS.

O objetivo é demonstrar como o padrão desacopla a criação dos objetos do código cliente, permitindo maior flexibilidade e facilidade de manutenção.

---

## Problema

A criação direta de objetos concretos gera:

* Alto acoplamento
* Dificuldade para adicionar novos tipos de notificações
* Código menos flexível

---

## Solução

O Factory Method delega a criação dos objetos para subclasses, permitindo que o cliente utilize apenas abstrações e facilitando a extensão do sistema.

---

## Estrutura

* Produto: `Notification`
* Produtos concretos: `EmailNotification`, `SmsNotification`
* Creator: `NotificationCreator`
* Creators concretos: `EmailNotificationCreator`, `SmsNotificationCreator`
* Cliente: `Main`

---

## Como executar

Clonar:
git clone https://github.com/luiz380/Atividade-Ass-ncrona-1---Padr-es-de-Projeto-Criacionais.git

Compilar:
javac Main.java notification/*.java

Executar:
java Main

---

## Autor

Luiz Henrique

