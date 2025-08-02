package CadastroProdutos;

import java.util.Scanner;


public class Main {
	 public static void main(String[] args) {
	        CadastroProduto cadastro = new CadastroProduto();
	        Scanner scanner = new Scanner(System.in);
	        int opcao;
	        
	        do {
	            System.out.println("1. Cadastrar Produto");
	            System.out.println("2. Listar Produtos");
	            System.out.println("0. Sair");
	            System.out.print("Escolha uma opção: ");
	            opcao = scanner.nextInt();
	            
	            switch (opcao) {
                case 1:
                    cadastro.cadastrarProduto();
                    break;
                case 2:
                    cadastro.listarProdutos();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
	        } while (opcao != 0);
	    }
}







































































