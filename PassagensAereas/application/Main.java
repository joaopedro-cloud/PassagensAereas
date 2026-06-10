package Sistema_passagens_aereas.application;
import Sistema_passagens_aereas.entities.ClasseEconomica;
import Sistema_passagens_aereas.entities.ClasseExecutiva;
import Sistema_passagens_aereas.entities.Passagem;

import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Sistema de Venda de Passagens Aéreas ---");
        System.out.print("Nome do Passageiro: ");
        String nome = scanner.nextLine();

        System.out.print("Número do Voo: ");
        String voo = scanner.nextLine();

        System.out.print("Preço Regular da Passagem (R$): ");
        double preco = scanner.nextDouble();

        System.out.print("Escolha a Classe (1 - Econômica  2 - Executiva): ");
        int classeOpcao = scanner.nextInt();

        Passagem passagem = null;

        if (classeOpcao == 1) {
            System.out.print("Deseja despachar uma mala? (1 - Sim  2 - Não): ");
            int malaOpcao = scanner.nextInt();
            boolean despachar = (malaOpcao == 1);

            passagem = new ClasseEconomica(nome, voo, preco, despachar);
        } else if (classeOpcao == 2) {
            passagem = new ClasseExecutiva(nome, voo, preco);
        } else {
            System.out.println("Opção de classe inválida!");
            scanner.close();
            return;
        }


        System.out.println("\n" + passagem.toString());

        scanner.close();
    }
}


