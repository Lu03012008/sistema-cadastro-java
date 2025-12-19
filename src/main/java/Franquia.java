
public class Franquia {

	private int codigo;
	private String nome;
	private String cidade;
	private String estado;
	private String pais;
	
	public Franquia() {}
	
	public Franquia(int codigo, String nome, String cidade, String estado, String pais) {
		super();
		this.codigo = codigo;
		this.nome = nome;
		this.cidade = cidade;
		this.estado = estado;
		this.pais = pais;
	}
	
	
	public int getCodigo() {
		return codigo;
	}
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCidade() {
		return cidade;
	}
	public void setCidade(String cidade) {
		this.cidade = cidade;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getPais() {
		return pais;
	}
	public void setPais(String pais) {
		this.pais = pais;
	}
	
	@Override
	public String toString() {
		return "Franquia [codigo=" + codigo + ", nome=" + nome + ", cidade=" + cidade + ", estado=" + estado + ", pais="
				+ pais + "]";
	}
}
