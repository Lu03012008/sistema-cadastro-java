import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.Connection;
import java.util.*;

@SuppressWarnings("serial")
@WebServlet("/ProcessaProduto")
public class ProcessaProduto extends HttpServlet {

	private List<String> produtos = new ArrayList<>();
    
	 protected void rodaPagina(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	        
	    }
	 
	//  LISTAR PRODUTOS
	    
	// LISTAR PRODUTOS — LAYOUT IGUAL AO DE CLIENTES
	 @Override
	 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	         throws ServletException, IOException {

	     resp.setContentType("text/html; charset=UTF-8");
	     PrintWriter out = resp.getWriter();

	     out.println("<html>");
	     out.println("<body style='background-color:#F5A8B2; margin:0; font-family:Arial;'>");

	     out.println("<style>");

	     out.println("table { width: 100%; border-collapse: collapse; margin-top: 0; table-layout: fixed; }");

	     out.println("th:nth-child(1), td:nth-child(1) { width: 25%; }"); // código
	     out.println("th:nth-child(2), td:nth-child(2) { width: 25%; }"); // nome
	     out.println("th:nth-child(3), td:nth-child(3) { width: 25%; }"); // preço
	     out.println("th:nth-child(4), td:nth-child(4) { width: 25%; }"); // quantidade

	     out.println("td, th {");
	     out.println("   padding: 14px;");
	     out.println("   text-align: left;");
	     out.println("   padding-left: 25px;");
	     out.println("   color: white;");
	     out.println("}");

	     out.println("td { background-color: #F5A8B2; border-bottom: 1px solid #1D953E; }");

	     out.println("th {");
	     out.println("   background-color: #1D953E;");
	     out.println("   font-size: 18px;");
	     out.println("   position: sticky;");
	     out.println("   top: 0;");
	     out.println("   z-index: 10;");
	     out.println("}");

	     out.println(".tabela-container {");
	     out.println("   max-height: 80vh;");
	     out.println("   overflow-y: auto;");
	     out.println("}");

	     out.println(".btn {");
	     out.println("   background-color: #1D953E;");
	     out.println("   color: white;");
	     out.println("   border: none;");
	     out.println("   padding: 16px 26px;");
	     out.println("   border-radius: 8px;");
	     out.println("   cursor: pointer;");
	     out.println("   font-size: 16px;");
	     out.println("   font-weight: bold;");
	     out.println("   width: 180px;");
	     out.println("}");

	     out.println(".btn:hover { background-color:#177a33; }");

	     out.println(".rodape-fixo {");
	     out.println("   position: fixed;");
	     out.println("   bottom: 0;");
	     out.println("   left: 0;");
	     out.println("   width: 100%;");
	     out.println("   background-color: #F5A8B2;");
	     out.println("   padding: 20px 0;");
	     out.println("   display: flex;");
	     out.println("   justify-content: center;");
	     out.println("   gap: 20px;");
	     out.println("}");

	     out.println("</style>");

	     out.println("<h1 style='text-align:center; color:#1D953E; padding:25px; margin:0;font-family: Ravenscroft;'>LISTA DE PRODUTOS</h1>");

	     try {
	         ArrayList<Produto> listaProdutos = ProdutoDAO.listar();

	         out.println("<div class='tabela-container'>");

	         out.println("<table>");
	         out.println("<tr>");
	         out.println("<th>Código</th>");
	         out.println("<th>Nome</th>");
	         out.println("<th>Preço</th>");
	         out.println("<th>Quantidade</th>");
	         out.println("</tr>");

	         for (Produto produto : listaProdutos) {

	             // FORMATAR PREÇO EM R$ 0,00
	             String precoFormatado = String.format("R$ %.2f", produto.getPrecoProduto());

	             out.println("<tr>");
	             out.println("<td>" + produto.getCodigoProduto() + "</td>");
	             out.println("<td>" + produto.getNomeProduto() + "</td>");
	             out.println("<td>" + precoFormatado + "</td>");
	             out.println("<td>" + produto.getQuantidadeEstoque() + "</td>");
	             out.println("</tr>");
	         }

	         out.println("</table>");
	         out.println("</div>");

	     } catch (Exception e) {
	         e.printStackTrace();
	         out.println("<p style='color:white; text-align:center;'>Erro ao listar produtos!</p>");
	     }

	     out.println("<div class='rodape-fixo'>");
	     out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/inserirProduto.html'\">Inserir Produto</button>");
	     out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/alterarProduto.html'\">Alterar Produto</button>");
	     out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/excluirProduto.html'\">Excluir Produto</button>");
	     out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/PaginaADM.html'\">Voltar ao Menu</button>");
	     out.println("</div>");

	     out.println("</body></html>");
	 }


	    
	 @Override
	 protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	         throws ServletException, IOException {

	     resp.setContentType("text/html; charset=UTF-8");
	     PrintWriter out = resp.getWriter();

	     try {

	         String nomeProduto = req.getParameter("nomeProduto");
	         double precoProduto = Double.parseDouble(req.getParameter("precoProduto"));
	         int quantidadeEstoque = Integer.parseInt(req.getParameter("quantidadeEstoque"));

	         Produto produto = new Produto(0, nomeProduto, precoProduto, quantidadeEstoque);
	         ProdutoDAO.inserir(produto);

	         // --- TELA DE SUCESSO (IGUAL INSERIR CLIENTE) ---
	         out.println("<html>");
	         out.println("<head><meta charset='UTF-8'></head>");

	         out.println("<body style='"
	                 + "font-family: Arial, sans-serif;"
	                 + "background-color: #F5A8B2;"
	                 + "color: #1D953E;"
	                 + "margin: 0; padding: 0;'>");

	         out.println("<h1 style='"
	                 + "text-align: center;"
	                 + "margin-top: 40px;"
	                 + "font-size: 40px;"
	                 + "font-weight: bold;'>"
	                 + "Inserir Produto</h1>");

	         out.println("<div style='"
	                 + "background: white;"
	                 + "width: 50%;"
	                 + "margin: 40px auto;"
	                 + "padding: 30px;"
	                 + "border-radius: 15px;"
	                 + "box-shadow: 0px 0px 15px rgba(0,0,0,0.15);"
	                 + "font-size: 22px;"
	                 + "color: #1D953E;'>");

	         out.println("<p style='font-size: 24px; font-weight: bold;'>Produto inserido com sucesso!</p>");

	         out.println("<p style='font-size: 20px;'>"
	                 + "Nome do produto: <strong>" + nomeProduto + "</strong></p>");

	         out.println("<hr style='border: 1px solid #1D953E;'>");

	         out.println("<a href='http://localhost:8080/clienteDAO1/ProcessaProduto'"
	                 + " style='"
	                 + "display: block;"
	                 + "width: 60%;"
	                 + "margin: 25px auto 0 auto;"
	                 + "text-align: center;"
	                 + "padding: 15px;"
	                 + "background-color: #1D953E;"
	                 + "color: #F5A8B2;"
	                 + "text-decoration: none;"
	                 + "font-size: 22px;"
	                 + "font-weight: bold;"
	                 + "border-radius: 10px;"
	                 + "transition: 0.2s;'>"
	                 + "Voltar para lista</a>");

	         out.println("</div>");
	         out.println("</body></html>");

	     } catch (Exception e) {

	         out.println("<html><body style='background-color:#F5A8B2; color:#1D953E;'>");
	         out.println("<h1 style='text-align:center; margin-top:40px;'>Erro ao inserir produto!</h1>");
	         out.println("<p style='text-align:center; color:red; font-size:22px;'>"
	                 + e.getMessage() + "</p>");
	         out.println("</body></html>");
	     }
	 }


	    
	    
		// EXCLUIR CLIENTE
	    @Override
	    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {

	        String cod = req.getParameter("codigoProduto");

	        PrintWriter out = resp.getWriter();
	        out.println("<html><body>");

	        try {
	            Produto p = ProdutoDAO.buscarPorCodigo(Integer.parseInt(cod));

	            if (p == null) {
	                out.println("<p style='color:red'>Produto não encontrado.</p>");
	            } else {
	                ProdutoDAO.excluir(p);
	                out.println("<p>Produto excluído: " + cod + "</p>");
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	            out.println("<p>Erro: " + e.getMessage() + "</p>");
	        }

	        out.println("</body></html>");
	    }
 
	    @Override
	    protected void doPut(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {

	        resp.setContentType("text/html; charset=UTF-8");
	        PrintWriter out = resp.getWriter();

	        out.println("<html><body>");
	        out.println("<h1>Alterar Produto</h1>");

	        try {
	            String codigoParam = req.getParameter("codigoProduto");
	            String nomeProduto = req.getParameter("nomeProduto");
	            String precoProdutoStr = req.getParameter("precoProduto");
	            String quantidadeEstoques = req.getParameter("quantidadeEstoque");

	            // Verifica se recebeu tudo
	            if (codigoParam == null || nomeProduto == null || precoProdutoStr == null || quantidadeEstoques == null) {
	                out.println("<p style='color:red'>Parâmetros ausentes no PUT.</p>");
	                return;
	            }

	            int codigoProduto = Integer.parseInt(codigoParam);
	            int quantidadeEstoque = Integer.parseInt(quantidadeEstoques);
	            double precoProduto = Double.parseDouble(precoProdutoStr.replace(",", "."));

	            Produto p = ProdutoDAO.buscarPorCodigo(codigoProduto);
	            if (p == null) {
	                out.println("<p style='color:red'>Produto não encontrado.</p>");
	            } else {
	                p.setNomeProduto(nomeProduto);
	                p.setPrecoProduto(precoProduto);
	                p.setQuantidadeEstoque(quantidadeEstoque);

	                ProdutoDAO.atualizar(p);

	                out.println("<p>Produto atualizado com sucesso!</p>");
	            }

	        } catch (Exception e) {
	            out.println("<p style='color:red'>Erro: " + e.getMessage() + "</p>");
	            e.printStackTrace();
	        }

	        out.println("<a href='index.html'>Voltar</a>");
	        out.println("</body></html>");
	    }

	    }
