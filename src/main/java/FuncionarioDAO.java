import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;


public class FuncionarioDAO {
	


    public static ArrayList<Funcionario>  listar()  {
 	   try {
    	Connection f = AcessoBD.conectar("clientes");
        String sql = "SELECT *  FROM funcionarios";
        Statement stmt = f.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        ArrayList<Funcionario> listaFuncionarios = new ArrayList<>();        
        
        // O resultado será processado no próximo tópico
        while (rs.next()) {
        	Funcionario fun = new Funcionario();
        	fun.setCodigo(rs.getInt("CODIGO"));
        	fun.setNome(rs.getString("NOME"));
            fun.setCpf(rs.getString("CPF"));
            fun.setRg(rs.getString("RG"));
            fun.setTelefone(rs.getString("TELEFONE"));
            fun.setEmail(rs.getString("EMAIL"));
            
        	listaFuncionarios.add(fun);
        }
        f.close();
        return(listaFuncionarios);
        } catch (SQLException e) {
            System.out.println("Erro ao buscar clientes " +e);
        } catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   return null;
    }
    
    @SuppressWarnings("finally")
	public static Funcionario buscarPorCodigo(int codigo) throws Exception {
        String sql = "SELECT * FROM funcionarios WHERE codigo = " + codigo;
        Funcionario f = new Funcionario();
        try {
        	Connection conexao = AcessoBD.conectar("clientes");
            Statement stmt = conexao.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            if (rs.next()) {
	            String nome = rs.getString("NOME");
	            String cpf = rs.getString("CPF");
	            String rg = rs.getString("RG");
	            String tel = rs.getString("TELEFONE");
	            String email = rs.getString("EMAIL");
	            
	            
            	f = new Funcionario(codigo, nome, cpf, rg, tel, email);
	            System.out.printf("ID: %d, Nome: %s, cpf: %s,RG: %s,Telefone: %s,Email: %s   \n", codigo, nome, cpf, rg, tel, email);
            } else {
                System.out.println("Nenhum cliente encontrado com o codigo " + codigo);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar cliente: " + e.getMessage());
        } finally {
            return (f);
        }
    }
    
    
    public static void excluir(Funcionario f) {
        String sql = "Delete from funcionarios WHERE CODIGO = ?";
        try (Connection conexao = AcessoBD.conectar("clientes")) {
        	PreparedStatement stmt = conexao.prepareStatement(sql);
        	stmt.setLong(1, f.getCodigo());
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println(linhasAfetadas + " linha(s) afetada(s).");
        } catch (SQLException e) {
            System.out.println("Erro ao excluir cliente: " + e.getMessage());
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    }
    
    public static void atualizar(Funcionario f) {
        String sql = "Update funcionarios set NOME = ? , CPF= ?, RG= ?, TELEFONE= ? , EMAIL= ? WHERE CODIGO = ?";
        try (Connection conexao = AcessoBD.conectar("clientes")) {
        	PreparedStatement stmt = conexao.prepareStatement(sql);
        	stmt.setString(1, f.getNome());
        	stmt.setString(2, f.getCpf());
        	stmt.setString(3, f.getRg());
        	stmt.setString(4, f.getTelefone());
        	stmt.setString(5, f.getEmail());
        	stmt.setLong(6, f.getCodigo());
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Funcionario '" + f.getNome() + "' atualizado com sucesso!");
            System.out.println(linhasAfetadas + " linha(s) afetada(s).");
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar ciente: " + e.getMessage());
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    }
    
    public static void inserir(Funcionario f) {
        String sql = "INSERT INTO funcionarios (NOME, CPF, RG, TELEFONE, EMAIL) "
        		+ "VALUES (?, ?, ?, ?, ?)";
        try (Connection conexao = AcessoBD.conectar("clientes");
             ) {
        	PreparedStatement stmt = conexao.prepareStatement(sql);
        	stmt.setString(1, f.getNome());
        	stmt.setString(2, f.getCpf());
        	stmt.setString(3, f.getRg());
        	stmt.setString(4, f.getTelefone());
        	stmt.setString(5, f.getEmail());
        	
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Funcionario '" + f.getNome() + "' inserido com sucesso!");
            System.out.println(linhasAfetadas + " linha(s) afetada(s).");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir ciente: " + e.getMessage());
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        
    }

}
