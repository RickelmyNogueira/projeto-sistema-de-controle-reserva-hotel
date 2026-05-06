import com.sistemadereserva.entity.Reserva;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class SistemaControleReservaHotel {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);

        Reserva[] reserva = new Reserva[10];

        int opcaoUsuario;
        do {
            System.out.println("Escolha uma das opções: ");
            System.out.println("(1) - Nova reserva");
            System.out.println("(2) - Listar reservas");
            System.out.println("(3) - Burscar reserva por nome de hospedes");
            System.out.println("(4) - Ordenar as reservas por números de dias");
            System.out.println("(5) - Calcular valor total por hóspede");
            System.out.println("(6) - Sair");
            System.out.print("Digite sua opção aqui: ");
            opcaoUsuario = sc.nextInt();

            sc.nextLine();

            if (opcaoUsuario == 1) {
                boolean hotelCheio = true;
                for (int i = 0; i < reserva.length; i++) {
                    if (reserva[i] == null) {
                        System.out.print("Nome do hospede: ");
                        String nome = sc.nextLine();
                        System.out.print("Esolha o tipo do quarto: Standard, Luxo, Presidencial: ");
                        String tipo = sc.nextLine();
                        System.out.print("Número de dias de estadia: ");
                        int numeroDiaria = sc.nextInt();

                        reserva[i] = new Reserva(nome, tipo, numeroDiaria);
                        System.out.println("Reserva realizada com sucesso!");
                        hotelCheio = false;
                        break;
                    }
                }
                if (hotelCheio){
                    System.out.println("Não é possível fazer novas reservas");
                }
            } else if (opcaoUsuario == 2) {
                System.out.println("\nLista de Reservas: ");
                    for (Reserva reservas : reserva) {
                        if (reservas != null)
                            System.out.println(" - " + reservas.getNomeHospede() + " | " + reservas.getTipoQuarto() + "|" + reservas.getNumeroDiasDiaria() + " dias");
                    }
            } else if (opcaoUsuario == 3) {
                System.out.println("Digite o nome do hospede");
                String nomePesquisar = sc.nextLine();
                boolean encontrado = false;

                for (int i = 0; i < reserva.length; i++) {
                    if (reserva[i] != null && reserva[i].getNomeHospede().equalsIgnoreCase(nomePesquisar)) {
                        System.out.println("Hóspede "+ reserva[i].getNomeHospede() + " encontrado no ídice " + i + "!\n");
                    } else{
                        System.out.println("Hóspede " + reserva[i] + " encontrado no índice " + i + "!\n");
                        encontrado = true;
                        break;
                    }
                }
                if (!encontrado){
                    System.out.println("Hóspede não encontrado.\n");
                }

            } else if (opcaoUsuario == 4) {
                Arrays.sort(reserva, Comparator.nullsLast((r1, r2) -> Integer.compare(r2.getNumeroDiasDiaria(), r1.getNumeroDiasDiaria())));

                System.out.println("\nReservas ordenadas por dias (Decrescente):");
                for (Reserva reservas : reserva){
                    if (reservas != null){
                        System.out.println(" - " + reservas.getNomeHospede() + " (" + reservas.getNumeroDiasDiaria() + " dias)");
                    }
                }
            } else if (opcaoUsuario == 5){
                System.out.println("Valor total de diárias por hópede: ");
                boolean temReserva = false;

                for (Reserva reservas : reserva){
                    if (reservas != null) {
                        double valorTotal = reservas.calcularValorTotal();

                        System.out.println(" - " + reservas.getNomeHospede() + " | Valor a pagar: R$ " + valorTotal);
                        temReserva = true;
                    }
                }
                if (!temReserva){
                    System.out.println("Nenhuma reserva cadasstrada.\n");
                }
            }

        } while (opcaoUsuario != 6);
        System.out.println("Você saiu do sistema");
    }
}
