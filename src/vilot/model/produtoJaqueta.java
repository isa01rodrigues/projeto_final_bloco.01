package vilot.model;

public class produtoJaqueta  extends produt {
	
	String produtoJaqueta;

	public produtoJaqueta(String nomeProduto, String categoria, String tamanho, String cor, float preco,
			int quantidadeEstoque, String produtoJqueta) {
		super(nomeProduto, categoria, tamanho, cor, preco, quantidadeEstoque);
		this.produtoJaqueta = produtoJqueta;
	}

	public String getProdutoJaqueta() {
		return produtoJaqueta;
	}

	public void setProdutoJaqueta(String produtoJaqueta) {
		this.produtoJaqueta = produtoJaqueta;
	}

	 public void visualizar() {
	        super.visualizar();
	        System.out.println("Tipo: Jaqueta:  " + this.produtoJaqueta);
	    }
}
