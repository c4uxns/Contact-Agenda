import entities.Contatos;

import java.util.Scanner;
import java.util.ArrayList;


public class Agenda {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Contatos> listacontatos = new ArrayList<>();
        Contatos contato = new Contatos();


        System.out.println("---Seja bem vindo a agenda de contato---");

        while (true) {
            System.out.println("--Oq deseja fazer: ");
            System.out.println("1 - Adicionar Contato");
            System.out.println("2 - Sair");
            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    Contatos novocontatos = new Contatos();

                    System.out.println("Nome: ");
                    novocontatos.setNome(scanner.nextLine());
                    System.out.println("Numero telefonico: ");
                    novocontatos.setNumero(scanner.nextLine());

                    listacontatos.add(novocontatos);
                    System.out.println("Contato novo criado ✔ \n");
                    break;

                case 2:
                    System.out.println("Saindo...");
                    scanner.close();
                    return;
            }


            System.out.println("--Contatos Salvos--");
            if (listacontatos.isEmpty()) {
                System.out.println("Nenhum Contato adicionado");
            } else {
                for (Contatos contatos : listacontatos) {
                    System.out.println("Nome: " + contatos.getNome()+ " | Numero telefonico: " + contatos.getNumero()+"\n");
                }

            }


        }



    }
}
