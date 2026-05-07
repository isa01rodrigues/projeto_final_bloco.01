package vilot.model;

public class produtoCamiseta extends produt {

	String produtoCamiseta;
	
	public produtoCamiseta(String nomeProduto, String categoria, String tamanho, String cor, float preco,
			int quantidadeEstoque, String produtoCamiseta) {
		super(nomeProduto, categoria, tamanho, cor, preco, quantidadeEstoque);
		this.produtoCamiseta = produtoCamiseta;
	}

	public String getProdutoCamiseta() {
		return produtoCamiseta;
	}

	public void setProdutoCamiseta(String produtoCamiseta) {
		this.produtoCamiseta = produtoCamiseta;
	}


	    @Override
	    public void visualizar() {
	        super.visualizar();
	        System.out.println("Tipo: Camiseta:  " + this.produtoCamiseta);
	    }
	    
	    
	    
}
