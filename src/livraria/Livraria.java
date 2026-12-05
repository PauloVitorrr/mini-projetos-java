package livraria;

import java.util.Scanner;

public class Livraria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do{
            System.out.println("Bem-vindo ao sistema da livraria.");
            System.out.println("Gostaria de ver os livros disponiveis?");
            System.out.println("Digite 1 para ver os livros");
            System.out.println("Digite 2 para encerrar");

            opcao = scanner.nextInt();
            
            if(opcao == 1){
                System.out.println("Vendo livros....");
            }
        } while(opcao != 2);
            System.out.println("Encerrando sistema!");
            scanner.close();
    }
}
