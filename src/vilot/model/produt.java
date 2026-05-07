package vilot.model;

public  abstract class produt {

	
	public String nomeProduto;
	private String categoria;
	private String tamanho;
	private String cor;
	private float preco;
	private int quantidadeEstoque;
	
	
	
	
	public produt(String nomeProduto, String categoria, String tamanho, String cor, float preco,
			int quantidadeEstoque) {
		this.nomeProduto = nomeProduto;
		this.categoria = categoria;
		this.tamanho = tamanho;
		this.cor = cor;
		this.preco = preco;
		this.quantidadeEstoque = quantidadeEstoque;
	}
	
	

	public String getNomeProduto() {
		return nomeProduto;
	}



	public void setNomeProduto(String nomeProduto) {
		this.nomeProduto = nomeProduto;
	}



	public String getCategoria() {
		return categoria;
	}



	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}



	public String getTamanho() {
		return tamanho;
	}



	public void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}



	public String getCor() {
		return cor;
	}



	public void setCor(String cor) {
		this.cor = cor;
	}



	public float getPreco() {
		return preco;
	}



	public void setPreco(float preco) {
		this.preco = preco;
	}



	public int getQuantidadeEstoque() {
		return quantidadeEstoque;
	}



	public void setQuantidadeEstoque(int quantidadeEstoque) {
		this.quantidadeEstoque = quantidadeEstoque;
	}



	//responsavel por o estoque
	public boolean removerEstoque(int quantidade) {
	   
		if (this.quantidadeEstoque < quantidade) {
			System.out.println("\nEstoque insuficiente!"); 
			return false;
		}
		 
		this.quantidadeEstoque = this.quantidadeEstoque - quantidade; 
		return true;
		
	}
	 
	public void adicionarEstoque(int quantidade) {

		this.quantidadeEstoque = this.quantidadeEstoque + quantidade;

	}
	
	public void visualizar() {

		System.out.println("\n\n*************************************************");
		System.out.println("  Dados do Produto                  ");
		System.out.println("*****************************************************");
		System.out.println("Nome do Produto: " + this.nomeProduto);
		System.out.println("Tamanho: " + this.tamanho);
		System.out.println("Cor: " + this.cor);
		System.out.println("Quantidade em Estoque: " + this.quantidadeEstoque);
		System.out.printf("Preço: R$ %.2f%n", this.preco);

	}
	
	
		
}
