# Changelog

O formato baseado em [Keep a Changelog](https://keepachangelog.com/pt-BR/1.0.0/)

## [1.0.0] - 2025-09-29
### Adicionado
- Nova funcionalidade de notificação quando um pedido é realizado

### Corrigido
- Sem correções

### Modificado
- Sem modificações

## [1.1.0] - 2025-10-06

### Adicionado
- Criada a interface `Notificador` para padronizar os serviços de notificação.

### Corrigido
- Sem correções

### Modificado
- Refatorado o sistema de notificação para utilizar o padrão de projeto Observer, desacoplando o `NotificacaoService` dos notificadores concretos.