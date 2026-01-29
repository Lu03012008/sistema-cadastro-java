
public class Produto {

	private int codigoProduto;
	private String nomeProduto;
	private double precoProduto;
	private int quantidadeEstoque;
	
	public Produto() {}

	public Produto(int codigoProduto, String nomeProduto, double precoProduto, int quantidadeEstoque) {
		super();
		this.codigoProduto = codigoProduto;
		this.nomeProduto = nomeProduto;
		this.precoProduto = precoProduto;
		this.quantidadeEstoque = quantidadeEstoque;
	}

	public int getQuantidadeEstoque() {
		return quantidadeEstoque;
	}

	public void setQuantidadeEstoque(int quantidadeEstoque) {
		this.quantidadeEstoque = quantidadeEstoque;
	}

	public int getCodigoProduto() {
		return codigoProduto;
	}

	public void setCodigoProduto(int codigoProduto) {
		this.codigoProduto = codigoProduto;
	}

	public String getNomeProduto() {
		return nomeProduto;
	}

	public void setNomeProduto(String nomeProduto) {
		this.nomeProduto = nomeProduto;
	}

	public double getPrecoProduto() {
		return precoProduto;
	}

	public void setPrecoProduto(double precoProduto) {
		this.precoProduto = precoProduto;
	}

	@Override
	public String toString() {
		return "=== Produto [\n codigoProduto=" + codigoProduto + ", \n nomeProduto=" + nomeProduto + ", \n precoProduto="
				+ precoProduto + "]";
	}
	//testegit
	
}
