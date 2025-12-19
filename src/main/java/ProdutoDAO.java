import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;


public class ProdutoDAO {

	public static ArrayList<Produto>  listar()  {
	 	   try {
	    	Connection p = AcessoBD.conectar("clientes");
	        String sql = "SELECT *  FROM produtos";
	        Statement stmt = p.createStatement();//mudei
	        ResultSet rs = stmt.executeQuery(sql);
	        ArrayList<Produto> listaProdutos = new ArrayList<>();        
	        
	        // O resultado será processado no próximo tópico
	        while (rs.next()) {
	        	Produto pro = new Produto();
	        	pro.setCodigoProduto(rs.getInt("CODIGOPRODUTO"));
	        	pro.setNomeProduto(rs.getString("NOMEPRODUTO"));
	            pro.setPrecoProduto(rs.getDouble("PRECOPRODUTO"));
	            pro.setQuantidadeEstoque(rs.getInt("QUANTIDADEESTOQUE"));
	            
	        	listaProdutos.add(pro);
	        }
	        p.close();
	        return(listaProdutos);
	        } catch (SQLException e) {
	            System.out.println("Erro ao listar produtos " +e);
	        } catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		   return null;
	    }
	public static void excluir(Produto p) {
	    String sql = "DELETE FROM produtos WHERE codigoProduto = ?";

	    try (Connection conexao = AcessoBD.conectar("clientes");
	         PreparedStatement stmt = conexao.prepareStatement(sql)) {

	        stmt.setInt(1, p.getCodigoProduto());

	        int linhas = stmt.executeUpdate();
	        System.out.println(linhas + " produto(s) excluído(s).");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

    
    public static void atualizar(Produto p) {
        String sql = "Update produtos set NOMEPRODUTO = ? , PRECOPRODUTO= ? , QUANTIDADEESTOQUE= ?  WHERE CODIGOPRODUTO= ?";
        try (Connection conexao = AcessoBD.conectar("clientes")) {
        	PreparedStatement stmt = conexao.prepareStatement(sql);
        	stmt.setString(1, p.getNomeProduto());
        	stmt.setDouble(2, p.getPrecoProduto());
        	stmt.setInt(3, p.getQuantidadeEstoque());
        	stmt.setLong(4, p.getCodigoProduto());
        	
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Produto '" + p.getNomeProduto() + "' atualizado com sucesso!");
            System.out.println(linhasAfetadas + " linha(s) afetada(s).");
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar produto: " + e.getMessage());
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    }
    
    public static void inserir(Produto p) {
        String sql = "INSERT INTO produtos (nomeProduto, precoProduto, quantidadeEstoque) " //mudei aqui
        		+ "VALUES (?, ?, ?)";
        try (Connection conexao = AcessoBD.conectar("clientes");
             ) {
        	PreparedStatement stmt = conexao.prepareStatement(sql);
        	stmt.setString(1, p.getNomeProduto());
        	stmt.setDouble(2, p.getPrecoProduto());
        	stmt.setInt(3, p.getQuantidadeEstoque());
        	
            //System.out.println(stmt.toString());
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Produto '" + p.getNomeProduto() + "' inserido com sucesso!");
            System.out.println(linhasAfetadas + " linha(s) afetada(s).");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir Produto: " + e.getMessage());
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        
    }
    public static Produto buscarPorCodigo(int codigo) throws Exception {
        String sql = "SELECT * FROM produtos WHERE codigoProduto = ?";
        Produto p = null;

        try (Connection conexao = AcessoBD.conectar("clientes");
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                p = new Produto();
                p.setCodigoProduto(rs.getInt("codigoProduto"));
                p.setNomeProduto(rs.getString("nomeProduto"));
                p.setPrecoProduto(rs.getDouble("precoProduto"));
                p.setQuantidadeEstoque(rs.getInt("quantidadeEstoque"));
                
            }
        }

        return p;
    }


}
