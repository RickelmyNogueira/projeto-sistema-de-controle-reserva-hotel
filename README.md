# Sistema de Controle de Reservas de Hotel
 
Aplicação de console em Java que gerencia reservas de um hotel com capacidade para 10 hóspedes. Por meio de um menu, é possível cadastrar, listar, buscar e ordenar reservas, além de calcular o valor das diárias.
 
## Funcionalidades
 
| Opção | Descrição |
|---|---|
| 1 | Nova reserva: informa nome do hóspede, tipo do quarto (Standard, Luxo ou Presidencial) e número de dias |
| 2 | Lista todas as reservas cadastradas |
| 3 | Busca uma reserva pelo nome do hóspede (sem diferenciar maiúsculas e minúsculas) |
| 4 | Ordena as reservas por número de dias, do maior para o menor |
| 5 | Calcula o valor total da estadia de cada hóspede |
| 6 | Sai do sistema |
 
Quando as 10 vagas estão ocupadas, o sistema avisa que não é possível fazer novas reservas.
 
## Estrutura
 
| Arquivo | Descrição |
|---|---|
| `SistemaControleReservaHotel.java` | Classe principal: menu, controle do vetor de reservas e as operações |
| `com/sistemadereserva/entity/Reserva.java` | Entidade `Reserva` com hóspede, tipo de quarto, dias, valor da diária e cálculo do total |

## Exemplo de execução
 
```
Escolha uma das opções:
(1) - Nova reserva
(2) - Listar reservas
(3) - Burscar reserva por nome de hospedes
(4) - Ordenar as reservas por números de dias
(5) - Calcular valor total por hóspede
(6) - Sair
Digite sua opção aqui: 1
Nome do hospede: Ana
Esolha o tipo do quarto: Standard, Luxo, Presidencial: Luxo
Número de dias de estadia: 3
Reserva realizada com sucesso!
 
Digite sua opção aqui: 1
Nome do hospede: Bruno
Esolha o tipo do quarto: Standard, Luxo, Presidencial: Standard
Número de dias de estadia: 5
Reserva realizada com sucesso!
 
Digite sua opção aqui: 2
 
Lista de Reservas:
 - Ana | Luxo|3 dias
 - Bruno | Standard|5 dias
 
Digite sua opção aqui: 4
 
Reservas ordenadas por dias (Decrescente):
 - Bruno (5 dias)
 - Ana (3 dias)
 
Digite sua opção aqui: 6
Você saiu do sistema
```
 
## Conceitos praticados
 
- Vetor de objetos (`Reserva[]`) com controle de vagas livres
- Menu interativo com `do-while`
- Encapsulamento com atributos `private`, getters e setters
- Ordenação com `Arrays.sort` e `Comparator`
- Tratamento de valores `null` com `Comparator.nullsLast`
- Comparação de textos com `equalsIgnoreCase`
- Organização em pacotes (`com.sistemadereserva.entity`)
