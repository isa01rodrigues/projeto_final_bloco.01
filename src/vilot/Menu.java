package vilot;

import java.util.Scanner;

import vilot.model.produt;

public class Menu {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		produt p1 = new produt("Camiseta 200", "Verão", "P", "Azul", 50 , 100);
		
		p1.visualizar();
		
		p1.setNomeProduto("Camisete 200");
		p1.setCategoria("Verão");
		p1.setTamanho("P");
		p1.setCor("Azul");
		p1.setPreco(50);
		p1.setQuantidadeEstoque(100);
		
		//
		p1.removerEstoque(50);
		p1.visualizar();
		
		//
		p1.adicionarEstoque(30);
		p1.visualizar();
		

		int opcao;
		while (true) {
			System.out.println("*****************************************************");
			System.out.println("                     VILOT STORE *-                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("              E-COMMERCE DE ROUPAS                   ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - Cadastrar Produto                    ");
			System.out.println("            2 - Listar Todos os Produtos             ");
			System.out.println("            3 - Buscar Produto por Código            ");
			System.out.println("            4 - Atualizar Produto                    ");
			System.out.println("            5 - Remover Produto                      ");
			System.out.println("            6 - Adicionar ao Carrinho                ");
			System.out.println("            7 - Finalizar Compra                     ");
			System.out.println("            8 - Visualizar Carrinho                  ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Entre com a opção desejada:                          ");
			System.out.println("                                                     ");
			opcao = leia.nextInt();
			if (opcao == 0) {
				System.out.println("\n Seja Bem-Vindo(a) a sua Loja!");
				sobre();
				leia.close();
				System.exit(0);
			}
			switch (opcao) {
			case 1:
				System.out.println("Cadastrar Produto\n\n");
				break;
			case 2:
				System.out.println("Listar Todos os Produtos\n\n");
				break;
			case 3:
				System.out.println("Buscar Produto por Código\n\n");
				break;
			case 4:
				System.out.println("Atualizar Produto\n\n");
				break;
			case 5:
				System.out.println("Remover Produto\n\n");
				break;
			case 6:
				System.out.println("Adicionar Produto ao Carrinho\n\n");
				break;
			case 7:
				System.out.println("Finalizar Compra\n\n");
				break;
			case 8:
				System.out.println("Visualizar Carrinho\n\n");
				break;
			case 0:
				System.out.println("Vilot Store - Volte Sempre!");
				System.exit(0);
			default:
				System.out.println("\nOpção Inválida!\n");
				break;
			}
		}
	}

	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: Isabella ");
		System.out.println("https://github.com/isa01rodrigues");
		System.out.println("*********************************************************");
	}

}
