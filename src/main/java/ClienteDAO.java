

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;


public class ClienteDAO {
	


    public static ArrayList<Cliente>  listar()  {
 	   try {
    	Connection c = AcessoBD.conectar("clientes");
        String sql = "SELECT *  FROM clientes";
        Statement stmt = c.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        ArrayList<Cliente> listaClientes = new ArrayList<>();        
        
        // O resultado será processado no próximo tópico
        while (rs.next()) {
        	Cliente cli = new Cliente();
        	cli.setCodigo(rs.getInt("CODIGO"));
        	cli.setNome(rs.getString("NOME"));
            cli.setCpf(rs.getString("CPF"));
            cli.setRg(rs.getString("RG"));
            cli.setTelefone(rs.getString("TELEFONE"));
            cli.setEmail(rs.getString("EMAIL"));
            cli.setSenha(rs.getString("SENHA"));
            cli.setStatus(rs.getString("STATUS"));
           
        	listaClientes.add(cli);
        }
        c.close();
        return(listaClientes);
        } catch (SQLException e) {
            System.out.println("Erro ao buscar clientes " +e);
        } catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   return null;
    }
    
    @SuppressWarnings("finally")
	public static Cliente buscarPorCodigo(int codigo) throws Exception {
        String sql = "SELECT * FROM clientes WHERE codigo = " + codigo;
        Cliente c = new Cliente();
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
	            String senha = rs.getString("SENHA");
	            String status = rs.getString("STATUS");
	            
            	c = new Cliente(codigo, nome, cpf, rg, tel, email, senha, status );
	            System.out.printf("ID: %d, Nome: %s, cpf: %s,RG: %s,Telefone: %s,Email: %s, Senha: %s, Status:  %s, sigla: %s   \n", codigo, nome, cpf, rg, tel, email, senha, status);
            } else {
                System.out.println("Nenhum cliente encontrado com o codigo " + codigo);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar cliente: " + e.getMessage());
        } finally {
            return (c);
        }
    }
    
    
    public static void excluir(Cliente c) {
        String sql = "Delete from clientes WHERE CODIGO = ?";
        try (Connection conexao = AcessoBD.conectar("clientes")) {
        	PreparedStatement stmt = conexao.prepareStatement(sql);
        	stmt.setLong(1, c.getCodigo());
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println(linhasAfetadas + " linha(s) afetada(s).");
        } catch (SQLException e) {
            System.out.println("Erro ao excluir cliente: " + e.getMessage());
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    }
    
    public static void atualizar(Cliente c) {
        String sql = "Update clientes set NOME = ? , CPF= ?, RG= ?, TELEFONE= ? , EMAIL= ?, SENHA = ?, STATUS= ? WHERE CODIGO = ?";
        try (Connection conexao = AcessoBD.conectar("clientes")) {
        	PreparedStatement stmt = conexao.prepareStatement(sql);
        	stmt.setString(1, c.getNome());
        	stmt.setString(2, c.getCpf());
        	stmt.setString(3, c.getRg());
        	stmt.setString(4, c.getTelefone());
        	stmt.setString(5, c.getEmail());
        	stmt.setString(6, c.getSenha());
        	stmt.setString(7, c.getStatus());
        	stmt.setLong(8, c.getCodigo());
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Cliente '" + c.getNome() + "' atualizado com sucesso!");
            System.out.println(linhasAfetadas + " linha(s) afetada(s).");
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar ciente: " + e.getMessage());
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    }
    
    public static void inserir(Cliente c) {
        String sql = "INSERT INTO clientes (NOME, CPF, RG, TELEFONE, EMAIL, SENHA, STATUS) "
        		+ "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conexao = AcessoBD.conectar("clientes");
             ) {
        	PreparedStatement stmt = conexao.prepareStatement(sql);
        	stmt.setString(1, c.getNome());
        	stmt.setString(2, c.getCpf());
        	stmt.setString(3, c.getRg());
        	stmt.setString(4, c.getTelefone());
        	stmt.setString(5, c.getEmail());
        	stmt.setString(6, c.getSenha());
        	stmt.setString(7, c.getStatus());
            //System.out.println(stmt.toString());
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Cliente '" + c.getNome() + "' inserido com sucesso!");
            System.out.println(linhasAfetadas + " linha(s) afetada(s).");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir ciente: " + e.getMessage());
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        
    }

}
