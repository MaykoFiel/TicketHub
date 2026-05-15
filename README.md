 🎫 TicketHub - Sistema de Vendas de Ingressos

O TicketHub é uma API REST desenvolvida para gerenciar a venda de ingressos e a ocupação de assentos em eventos. O sistema permite criar eventos com diferentes categorias de assentos (Pista e VIP), realizar reservas e gerar relatórios de faturamento real vs. potencial.

🚀 Funcionalidades

- Gestão de Eventos:** Cadastro de eventos com nome, data e descrição.
- Precificação Inteligente:** Criação automática de assentos baseada em quantidades e preços definidos por categoria.
- Sistema de Vendas:** Reserva e cancelamento de assentos com validação de status.
- Relatório de Ocupação:** Cálculo em tempo real de:
  - Total de assentos disponíveis e ocupados.
  - Porcentagem de ocupação do evento.
  - Faturamento real (vendas confirmadas).
  - Faturamento potencial (se todos os ingressos forem vendidos).

 🛠️ Tecnologias Utilizadas

- Java 17
- pring Boot 3
- Spring Data JPA (Persistência de dados)
- Spring Security (Proteção de rotas)
- MySQL (Banco de Dados)
- Lombok (Produtividade no código)
- Gradle

 🔧 Como Executar o Projeto

1. Clone o repositório:
   ```bash
   git clone [https://github.com/seu-usuario/vendas-tickethub.git](https://github.com/seu-usuario/vendas-tickethub.git)

   📍 Principais Endpoints

 Eventos
- `POST /eventos`: Cria um novo evento com assentos.
- `GET /eventos/proximos`: Lista eventos futuros.
- `GET /eventos/relatorio/{id}`: Gera o relatório financeiro do evento.

Vendas
- `POST /vendas/reservar/{id}`: Reserva um assento específico.
- `PUT /eventos/reservas/cancelar/{id}`: Cancela uma reserva existente.

Desenvolvido por Mayko Fiel dos Anjos Santos 🚀
