

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;


public class FranquiaDAO {
	


    public static ArrayList<Franquia>  listar()  {
 	   try {
    	Connection fr = AcessoBD.conectar("clientes");
        String sql = "SELECT *  FROM franquias";
        Statement stmt = fr.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        ArrayList<Franquia> listaFranquias = new ArrayList<>();        
        
        // O resultado será processado no próximo tópico
        while (rs.next()) {
            Franquia fra = new Franquia();
        	fra.setCodigo(rs.getInt("CODIGO"));
        	fra.setNome(rs.getString("NOME"));
            fra.setCidade(rs.getString("CIDADE"));
            fra.setEstado(rs.getString("ESTADO"));
            fra.setPais(rs.getString("PAIS"));
           
        	listaFranquias.add(fra);
        }
        fr.close();
        return(listaFranquias);
        } catch (SQLException e) {
            System.out.println("Erro ao buscar franquias " +e);
        } catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   return null;
    }
    
    @SuppressWarnings("finally")
	public static Franquia buscarPorCodigo(int codigo) throws Exception {
        String sql = "SELECT * FROM franquias WHERE codigo = " + codigo;
        Franquia fr = new Franquia();
        try {
        	Connection conexao = AcessoBD.conectar("clientes");
            Statement stmt = conexao.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            if (rs.next()) {
	            String nome = rs.getString("NOME");
	            String cidade = rs.getString("CIDADE");
	            String estado = rs.getString("ESTADO");
	            String pais = rs.getString("PAIS");
	            	            
            	fr = new Franquia(codigo, nome, cidade, estado, pais );
	            System.out.printf("ID: %d, Nome: %s, cidade: %s,estado: %s,pais: %s   \n", codigo, nome, cidade, estado, pais);
            } else {
                System.out.println("Nenhuma franquia encontrado com o codigo " + codigo);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar franquia: " + e.getMessage());
        } finally {
            return (fr);
        }
    }
    
    
    public static void excluir(Franquia fr) {
        String sql = "Delete from franquias WHERE CODIGO = ?";
        try (Connection conexao = AcessoBD.conectar("clientes")) {
        	PreparedStatement stmt = conexao.prepareStatement(sql);
        	stmt.setLong(1, fr.getCodigo());
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println(linhasAfetadas + " linha(s) afetada(s).");
        } catch (SQLException e) {
            System.out.println("Erro ao excluir franquia: " + e.getMessage());
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    }
    
    public static void atualizar(Franquia fr) {
        String sql = "Update franquias set NOME = ? , CIDADE= ?, ESTADO= ?, PAIS= ?  WHERE CODIGO = ?";
        try (Connection conexao = AcessoBD.conectar("clientes")) {
        	PreparedStatement stmt = conexao.prepareStatement(sql);
        	stmt.setString(1, fr.getNome());
        	stmt.setString(2, fr.getCidade());
        	stmt.setString(3, fr.getEstado());
        	stmt.setString(4, fr.getPais());
        	stmt.setLong(5, fr.getCodigo());
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Franquia '" + fr.getNome() + "' atualizado com sucesso!");
            System.out.println(linhasAfetadas + " linha(s) afetada(s).");
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar ciente: " + e.getMessage());
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    }
    
    public static void inserir(Franquia fr) {
        String sql = "INSERT INTO franquias (NOME, CIDADE, ESTADO, PAIS) "
        		+ "VALUES (?, ?, ?, ?)";
        try (Connection conexao = AcessoBD.conectar("clientes");
             ) {
        	PreparedStatement stmt = conexao.prepareStatement(sql);
        	stmt.setString(1, fr.getNome());
        	stmt.setString(2, fr.getCidade());
        	stmt.setString(3, fr.getEstado());
        	stmt.setString(4, fr.getPais());
        	
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Franquia '" + fr.getNome() + "' inserido com sucesso!");
            System.out.println(linhasAfetadas + " linha(s) afetada(s).");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir ciente: " + e.getMessage());
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        
    }

}
