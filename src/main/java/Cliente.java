

public class Cliente {

	private int codigo;
    private String nome ;
    private String cpf ;
    private String rg ;
    private String telefone ;
    private String email ;
    private String senha;
    private String status;
    
    public Cliente() {}
    
	public Cliente(int codigo, String nome, String cpf, String rg, String telefone, String email, String senha, String status ) {
		this.codigo = codigo;
		this.nome = nome;
		this.cpf = cpf;
		this.rg = rg;
		this.telefone = telefone;
		this.email = email;
		this.senha = senha;
		this.status = status;
		
	}

    
	public String getSenha() {
		return senha;
	}

	
	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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
	public String getCpf() {
		return cpf;
	}
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	public String getRg() {
		return rg;
	}
	public void setRg(String rg) {
		this.rg = rg;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	@Override
	public String toString() {
		return "==== [\n codigo=" + codigo + ", \n nome=" + nome + ",\n  cpf=" + cpf + ", \n rg=" + rg + ", \n telefone=" + telefone
				+ ",\n email=" + email +  ", \n senha= " + senha+ ", \n status=" + status + "====";
	}
}
