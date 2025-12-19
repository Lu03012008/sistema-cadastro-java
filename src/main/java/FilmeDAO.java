

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;


public class FilmeDAO {
	


    public static ArrayList<Filme>  listar()  {
 	   try {
    	Connection fi = AcessoBD.conectar("clientes");
        String sql = "SELECT *  FROM filmes";
        Statement stmt = fi.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        ArrayList<Filme> listaFilmes = new ArrayList<>();        
        
        // O resultado será processado no próximo tópico
        while (rs.next()) {
        	Filme fli = new Filme();
        	fli.setCodigo(rs.getInt("CODIGO"));
        	fli.setNome(rs.getString("NOME"));
            fli.setClassificacao(rs.getString("CLASSIFICACAO"));
            
        	listaFilmes.add(fli);
        }
        fi.close();
        return(listaFilmes);
        } catch (SQLException e) {
            System.out.println("Erro ao buscar filmes " +e);
        } catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   return null;
    }
    
    @SuppressWarnings("finally")
	public static Filme buscarPorCodigo(int codigo) throws Exception {
        String sql = "SELECT * FROM filmes WHERE codigo = " + codigo;
        Filme fi = new Filme();
        try {
        	Connection conexao = AcessoBD.conectar("clientes");
            Statement stmt = conexao.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            if (rs.next()) {
	            String nome = rs.getString("NOME");
	            String classificacao = rs.getString("CLASSIFICACAO");
	           
	            
            	fi = new Filme(codigo, nome, classificacao );
	            System.out.printf("ID: %d, Nome: %s, classificacao: %s   \n", codigo, nome, classificacao);
            } else {
                System.out.println("Nenhum Filme encontrado com o codigo " + codigo);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar Filme: " + e.getMessage());
        } finally {
            return (fi);
        }
    }
    
    
    public static void excluir(Filme fi) {
        String sql = "Delete from filmes WHERE CODIGO = ?";
        try (Connection conexao = AcessoBD.conectar("clientes")) {
        	PreparedStatement stmt = conexao.prepareStatement(sql);
        	stmt.setLong(1, fi.getCodigo());
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println(linhasAfetadas + " linha(s) afetada(s).");
        } catch (SQLException e) {
            System.out.println("Erro ao excluir filme: " + e.getMessage());
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    }
    
    public static void atualizar(Filme fi) {
        String sql = "Update filmes set NOME = ? , CLASSIFICACAO= ? WHERE CODIGO = ?";
        try (Connection conexao = AcessoBD.conectar("clientes")) {
        	PreparedStatement stmt = conexao.prepareStatement(sql);
        	stmt.setString(1, fi.getNome());
        	stmt.setString(2, fi.getClassificacao());
        	stmt.setLong(3, fi.getCodigo());
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Filme '" + fi.getNome() + "' atualizado com sucesso!");
            System.out.println(linhasAfetadas + " linha(s) afetada(s).");
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar filme: " + e.getMessage());
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    }
    
    public static void inserir(Filme fi) {
        String sql = "INSERT INTO filmes (NOME, CLASSIFICACAO) "
        		+ "VALUES (?, ?)";
        try (Connection conexao = AcessoBD.conectar("clientes");
             ) {
        	PreparedStatement stmt = conexao.prepareStatement(sql);
        	stmt.setString(1, fi.getNome());
        	stmt.setString(2, fi.getClassificacao());
            //System.out.println(stmt.toString());
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Filme '" + fi.getNome() + "' inserido com sucesso!");
            System.out.println(linhasAfetadas + " linha(s) afetada(s).");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir filme: " + e.getMessage());
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        
    }

}
