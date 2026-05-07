package vilot;

import java.util.InputMismatchException;
import java.util.Scanner;


import vilot.controller.vilottController;
import vilot.model.produt;
import vilot.model.produtoCamiseta;
import vilot.model.produtoJaqueta;

public class Menu {

	private static final Scanner leia = new Scanner(System.in);
	private static final vilottController vilottController  = new vilottController();
	
	public static void main(String[] args) {

		///
		criarProdutosTeste();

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
			System.out.println("            3 - Buscar Produto por Nome              ");
			System.out.println("            4 - Atualizar Produto                    ");
			System.out.println("            5 - Remover Produto                      ");
			System.out.println("            6 - Adicionar ao Carrinho                ");
			System.out.println("            7 - Finalizar Compra                     ");
			System.out.println("            8 - Visualizar Carrinho                  ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Entre com a opção desejada:                          ");
			
			//
			try {
			    opcao = leia.nextInt();
			    leia.nextLine(); // limpa o ENTER do buffer
			} 
			catch (InputMismatchException e) {
				opcao = -1;
				System.out.println("\nDigite um número inteiro!");
				leia.nextLine();
			    
			}
			
			//
			if (opcao == 0) {
				System.out.println("\n Seja Bem-Vindo(a) a sua Loja!");
				sobre();
				leia.close();
				System.exit(0);
			}
			
			//
			switch (opcao) {
			case 1:
				System.out.println("Cadastrar Produto");
				cadastrar();
				keyPress();
							
				break;
			case 2:
				System.out.println("Listar Todos os Produtos\n\n");
				
				listaTodos();
				
				keyPress();
			
				
				break;
			case 3:
				System.out.println("Digite o nome da Roupa:");
				
				procurarPorNome();
				
				keyPress();
				
				break;
			case 4:
				System.out.println("Atualizar Produto\n\n");
				
				atualizar();
				
				keyPress();
				
				break;
			case 5:
				System.out.println("Remover Produto\n\n");
				keyPress();
				
				break;
			case 6:
				System.out.println("Adicionar Produto ao Carrinho\n\n");
				keyPress();
				
				break;
			case 7:
				System.out.println("Finalizar Compra\n\n");
				keyPress();
				
				break;
			case 8:
				System.out.println("Visualizar Carrinho\n\n");
				keyPress();
				
				break;
			case 0:
				System.out.println("Vilot Store - Volte Sempre!");
				System.exit(0);
				
				keyPress();
				
			default:
				
				System.out.println("\nOpção Inválida!\n");
				keyPress();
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
	
	private static void listaTodos() {
		vilottController.listaTodos();
	}
	
	private static void cadastrar() {
		
	    System.out.print("Digite o nome do produto: ");
	    String nomeProduto = leia.nextLine();

	    System.out.print("Digite a categoria (Ex: Camiseta ou Jaqueta): ");
	    String categoria = leia.nextLine();

	    System.out.print("Digite o tamanho: ");
	    String tamanho = leia.nextLine();

	    System.out.print("Digite a cor: ");
	    String cor = leia.nextLine();

	    System.out.print("Digite o preço: ");
	    float preco = leia.nextFloat();

	    System.out.print("Digite a quantidade em estoque: ");
	    int quantidadeEstoque = leia.nextInt();

	    System.out.println("\nTipo de produto:");
	    System.out.println("1 - Camiseta");
	    System.out.println("2 - Jaqueta");
	    int tipo = leia.nextInt();

	    switch (tipo) {

	        case 1 -> {
	            vilottController.cadastrar(
	                new produtoCamiseta(nomeProduto, categoria, tamanho, cor, preco, quantidadeEstoque, nomeProduto)
	            );
	        }

	        case 2 -> {
	            vilottController.cadastrar(
	                new produtoJaqueta(nomeProduto, categoria, tamanho, cor, preco, quantidadeEstoque, nomeProduto)
	            );
	        }

	        default -> {
	            System.out.println("Tipo de produto inválido!");
	        }
	    }
	}
	
	private static void criarProdutosTeste() {

	    vilottController.cadastrar(
	        new produtoCamiseta(
	            "Nike Basic", "Camiseta", "M", "Preta", 99.90f, 10, "Camiseta"
	        )
	    );

	    vilottController.cadastrar(
	        new produtoCamiseta(
	            "Adidas Sport", "Camiseta", "G", "Branca", 119.90f, 5, "Camiseta"
	        )
	    );

	    vilottController.cadastrar(
	        new produtoJaqueta(
	            "Jaqueta Jeans", "Jaqueta", "M", "Azul", 199.90f, 3, "Jaqueta"
	        )
	    );

	    vilottController.cadastrar(
	        new produtoJaqueta(
	            "Jaqueta Preta Premium", "Jaqueta", "G", "Preta", 249.90f, 2, "Jaqueta"
	        )
	    );
	}
	
	
	private static void procurarPorNome() {
		System.out.print("Digite o nome da Roupa: ");
		
	    String nome = leia.nextLine();
	    leia.nextLine();
	    
		
		vilottController.buscarPorNome(nome);
	}
	
	private static void atualizar() {

	    System.out.print("Digite o nome do Produto: ");
	    String nome = leia.nextLine();

	    produt produto = vilottController.buscarNaCollection(nome);

	    if (produto != null) {

	        String nomeProduto = produto.getNomeProduto();
	        String categoria = produto.getCategoria();
	        String tamanho = produto.getTamanho();
	        String cor = produto.getCor();
	        float preco = produto.getPreco();
	        int estoque = produto.getQuantidadeEstoque();

	        System.out.printf( "Nome atual: %s\nNovo nome (pressione ENTER para manter): ",
	            nomeProduto );
	        String entrada = leia.nextLine();
	        nomeProduto = entrada.isEmpty() ? nomeProduto : entrada;
	      
	        
	        System.out.printf(
	            "Categoria atual: %s\nNova categoria (pressione ENTER para manter): ",
	            categoria);
	        entrada = leia.nextLine();
	        categoria = entrada.isEmpty() ? categoria : entrada;
	        

	        System.out.printf(
	            "Tamanho atual: %s\nNovo tamanho (pressione ENTER para manter): ",
	            tamanho);
	        entrada = leia.nextLine();
	        tamanho = entrada.isEmpty() ? tamanho : entrada;

	        System.out.printf(
	            "Cor atual: %s\nNova cor (pressione ENTER para manter): ",
	            cor);
	        entrada = leia.nextLine();
	        cor = entrada.isEmpty() ? cor : entrada;

	        System.out.printf(
	            "Preço atual: R$ %.2f\nNovo preço (pressione ENTER para manter): ",
	            preco);
	        entrada = leia.nextLine();
	        preco = entrada.isEmpty()  ? preco : Float.parseFloat(entrada.replace(',', '.'));

	        System.out.printf(
	            "Estoque atual: %d\nNovo estoque (pressione ENTER para manter): ",
	            estoque);
	        entrada = leia.nextLine();
	        estoque = entrada.isEmpty() ? estoque : Integer.parseInt(entrada);

	       
	        if (produto instanceof produtoCamiseta) {

	            vilottController.atualizar(produto);

	        } else if (produto instanceof produtoJaqueta) {

	            vilottController.atualizar(produto);

	        } else {

	            System.out.println("Tipo de produto inválido!");
	        }

	    } else{

	    	System.out.printf(
	    		    "\nO produto %s não foi encontrado!\n",
	    		    nome
	    		);
	    }
	}
	
	
	public static void keyPress() {
		System.out.println("\nPressione Enter para continuar...");
		leia.nextLine();
	}

}
