package vilot.controller;

import java.util.ArrayList;
import java.util.List;


import vilot.model.produt;
import vilot.repository.vilotRepositoryc;

public class vilottController implements vilotRepositoryc {

	private List<produt> listaTodos = new ArrayList<produt>();
	int numero;

	@Override
	public void listaTodos() {
		for (var produt : listaTodos) {
			produt.visualizar();
		}
	}

	@Override
	public void cadastrar(produt produto) {
		listaTodos.add(produto);
		System.out.printf("Foi Adicionado com Sucesso o Produto!");
		System.out.println("Nome: " + produto.getNomeProduto());
	}

	@Override
	public void buscarPorNome(String nome) {
		var produto = buscarNaCollection(nome);

		if (produto != null) {
			produto.visualizar();
		} else {
			System.out.printf("A roupa não foi encontrada!", nome);
		}

	}

	@Override
	public void atualizar(produt produto) {
		  var buscarPeca = buscarNaCollection(produto.getNomeProduto());

		    if (buscarPeca != null) {

		        listaTodos.set(listaTodos.indexOf(buscarPeca), produto);

		        System.out.printf(
		            "O produto %s foi atualizado com sucesso!%n",
		            produto.getNomeProduto()
		        );

		    } else {

		        System.out.printf(
		            "O produto %s não foi encontrado!%n",
		            produto.getNomeProduto()
		        );
		    }
	}

	@Override
	public void deletar(String nome) {

		 var produto = buscarNaCollection(nome);

		    if (produto != null) {

		        if (listaTodos.remove(produto) == true) {
		            System.out.printf( "O produto %s foi removido com sucesso!%n",
		                nome
		            );
		        }

		    } else {
		        System.out.printf("O produto %s não foi encontrado!%n",
		            nome
		        );
		    }
		
	}

	public void listarProdutos() {
		for (var produt : listaTodos) {
			produt.visualizar();
		}

	}

	public int gerarProduto() {
		return ++numero;
	}

	public produt buscarNaCollection(String nome) {

	    for (produt p : listaTodos) {
	        if (p.getNomeProduto().equalsIgnoreCase(nome)) {
	            return p;
	        }
	    }

	    return null;
	}
}
