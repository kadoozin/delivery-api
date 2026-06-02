# Delivery API — Design Patterns com Spring Boot

API REST de gerenciamento de pedidos de delivery, desenvolvida como projeto prático para demonstrar o uso de **Design Patterns** com Java 21 e Spring Boot 3.

## Padrões Aplicados

### Strategy — Cálculo de Frete
Cada tipo de entregador tem sua própria regra de cálculo, encapsulada em uma implementação separada da interface `FreteStrategy`. O `FreteContext` seleciona e executa a strategy correta sem que o chamador precise conhecer as regras internas.

| Entregador | Regra |
|---|---|
| Moto | R$ 5,00 + 3% do valor |
| Bicicleta | R$ 3,00 fixo |
| Carro | R$ 8,00 + 5% do valor |

### Facade — PedidoService
O `PedidoService` expõe operações simples (`criar`, `buscar`, `atualizarStatus`) enquanto coordena internamente o repositório JPA, o cálculo de frete via Strategy e as regras de negócio. O Controller não conhece nenhum desses detalhes.

### Singleton — Beans Spring
Todos os `@Service`, `@Repository` e `@Component` são gerenciados pelo Spring como Singleton por padrão — uma única instância por bean em todo o ciclo de vida da aplicação.

## Stack

- Java 21
- Spring Boot 3.2.5
- Spring Data JPA
- H2 (banco em memória)
- Springdoc OpenAPI (Swagger UI)
- Lombok

## Como Rodar

```bash
./mvnw spring-boot:run
```

Acesse:
- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console

## Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/pedidos` | Criar pedido |
| GET | `/pedidos` | Listar todos |
| GET | `/pedidos/{id}` | Buscar por ID |
| GET | `/pedidos/status/{status}` | Filtrar por status |
| PATCH | `/pedidos/{id}/status` | Atualizar status |
| DELETE | `/pedidos/{id}` | Cancelar pedido |

## Exemplo de Request

```json
POST /pedidos
{
  "cliente": "João Silva",
  "enderecoEntrega": "Rua das Flores, 123 - Rio de Janeiro",
  "valorProdutos": 45.90,
  "tipoEntregador": "MOTO"
}
```

```json
// Response
{
  "id": 1,
  "cliente": "João Silva",
  "enderecoEntrega": "Rua das Flores, 123 - Rio de Janeiro",
  "valorProdutos": 45.90,
  "tipoEntregador": "MOTO",
  "status": "AGUARDANDO_CONFIRMACAO",
  "valorFrete": 6.38,
  "valorTotal": 52.28,
  "criadoEm": "2024-06-02T18:00:00",
  "atualizadoEm": "2024-06-02T18:00:00"
}
```

## Autor

[Kaio Cesar](https://github.com/kadoozin) — github.com/kadoozin
