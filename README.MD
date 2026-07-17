# Sistema de E-Commerce Simples 🛒

Uma aplicação de backend em Java que simula uma plataforma de e-commerce. Este projeto demonstra conceitos fundamentais de Programação Orientada a Objetos (POO), manipulação de listas, lógica de filtragem e um controle robusto de gerenciamento de estoque.

## 🚀 Funcionalidades

- **Gerenciamento de Produtos:** Criação dinâmica de produtos com atributos customizados (Nome, Preço, Categoria e Estoque).
- **Filtragem Avançada:** Métodos personalizados para filtrar produtos com base em critérios de preço (ex: filtros para produtos premium ou Black Friday).
- **Sistema de Carrinho de Compras:** Adição de itens dinamicamente a um carrinho de compras.
- **Controle de Estoque:** - Valida a disponibilidade do item antes de permitir a adição ao carrinho.
    - Atualiza e diminui o estoque automaticamente após cada compra bem-sucedida.
    - Mensagens de UX personalizadas para quando o estoque zera completamente ou quando o cliente tenta comprar mais unidades do que o disponível.

## 🛠️ Tecnologias Utilizadas

- **Java** (Programação Orientada a Objetos)
- **Collections Framework** (Manipulação de listas com `ArrayList`)
- **IntelliJ IDEA** (Ambiente de Desenvolvimento)

## 📦 Como Funciona

O sistema verifica os níveis de inventário usando estruturas condicionais (`if`, `else if`, `else`) antes de qualquer item ser adicionado ao carrinho:

1. **Estoque Suficiente:** O item é adicionado e a quantidade desejada é subtraída do estoque principal do produto.
2. **Quantidade Exata (Alerta de Esgotado):** Se o cliente comprar as últimas unidades restantes, o sistema processa o pedido com sucesso e avisa que o produto agora está esgotado.
3. **Estoque Insuficiente:** O sistema bloqueia a operação, exibe um erro mostrando a quantidade exata que ainda está disponível e instrui o usuário a digitar uma quantidade válida.