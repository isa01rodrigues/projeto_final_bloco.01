package vilot.repository;

import vilot.model.produt;

public interface vilotRepositoryc {
	
	// Criação do Crud
	
	public void listaTodos();
	  public void cadastrar(produt produto);

	    public void buscarPorNome(String nome);

	    public void atualizar(produt produto);

	    public void deletar(String nome);

}
