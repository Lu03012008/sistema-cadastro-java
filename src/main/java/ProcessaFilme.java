
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.Connection;
import java.util.*;

@SuppressWarnings("serial")
@WebServlet("/ProcessaFilme")
public class ProcessaFilme extends HttpServlet {

    private List<String> filmes = new ArrayList<>();
    
    
    protected void rodaPagina(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
    }

 // LISTAR FILMES
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<html>");
        out.println("<body style='background-color:#F5A8B2; margin:0; font-family:Arial;'>");

        out.println("<style>");

        out.println("table { "
                + "width: 100%; "
                + "border-collapse: collapse; "
                + "margin-top: 0; "
                + "table-layout: fixed;"
                + "} ");

        // 🔥 CONFIGURAÇÃO DAS COLUNAS — EMAIL = 20%, RESTO DIVIDE 80%
        out.println("th:nth-child(6), td:nth-child(6) { width: 20%; }");      // EMAIL
        out.println("th:not(:nth-child(6)), td:not(:nth-child(6)) { width: calc(80% / 7); }"); // OUTRAS 7

        out.println("td, th {"
                + "padding: 14px;"
                + "text-align: center;"
                + "color: white;"
                + "overflow: hidden;"
                + "text-overflow: ellipsis;"
                + "white-space: nowrap;"
                + "} ");

        out.println("td { "
                + "background-color: #F5A8B2; "
                + "border-bottom: 1px solid #1D953E; "
                + "} ");

        out.println("th { "
                + "background-color: #1D953E;"
                + "font-size: 18px;"
                + "position: sticky;"
                + "top: 0;"
                + "z-index: 10;"
                + "} ");

        out.println(".tabela-container {"
                + "max-height: 80vh;"
                + "overflow-y: auto;"
                + "} ");

        out.println(".btn {"
                + "background-color: #1D953E;"
                + "color: white;"
                + "border: none;"
                + "padding: 16px 26px;"
                + "border-radius: 8px;"
                + "cursor: pointer;"
                + "font-size: 16px;"
                + "font-weight: bold;"
                + "width: 180px;"
                + "} ");

        out.println(".btn:hover { background-color:#177a33; }");

        out.println(".rodape-fixo {"
                + "position: fixed;"
                + "bottom: 0;"
                + "left: 0;"

                + "width: 100%;"
                + "background-color: #F5A8B2;"
                + "padding: 20px 0;"
                + "display: flex;"
                + "justify-content: center;"
                + "gap: 20px;"
                + "} ");

        out.println("</style>");

        out.println("<h1 style='text-align:center; color:#1D953E; padding:25px; margin:0; font-family: Ravenscroft; '>LISTA DE FILMES</h1>");

        try {
            ArrayList<Filme> listaFilmes = FilmeDAO.listar();

            out.println("<div class='tabela-container'>");

            out.println("<table>");
            out.println("<tr>");
            out.println("<th>Código</th>");
            out.println("<th>Nome</th>");
            out.println("<th>Classificacao</th>");
            out.println("</tr>");

            for (Filme filme : listaFilmes) {
                out.println("<tr>");
                out.println("<td>" + filme.getCodigo() + "</td>");
                out.println("<td>" + filme.getNome() + "</td>");
                out.println("<td>" + filme.getClassificacao() + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            out.println("</div>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p style='color:white; text-align:center;'>Erro ao listar filmes!</p>");
        }

        out.println("<div class='rodape-fixo'>");
        out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/inserirFilme.html'\">Inserir Filme</button>");
        out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/alterarFilme.html'\">Alterar Filme</button>");
        out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/excluirFilme.html'\">Excluir Filme</button>");
        out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/PaginaADM.html'\">Voltar ao Menu</button>");
        out.println("</div>");

        out.println("</body></html>");
    }





    // INSERIR NOVO FILME
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String nome = req.getParameter("nome");
        String classificacao = req.getParameter("classificacao");
       
        Filme filme = new Filme(0, nome, classificacao);
        FilmeDAO.inserir(filme);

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
                + "Inserir Cliente</h1>");

        out.println("<div style='"
                + "background: white;"
                + "width: 50%;"
                + "margin: 40px auto;"
                + "padding: 30px;"
                + "border-radius: 15px;"
                + "box-shadow: 0px 0px 15px rgba(0,0,0,0.15);"
                + "font-size: 22px;"
                + "color: #1D953E;'>");

        out.println("<p style='font-size: 24px; font-weight: bold;'>Filme inserido com sucesso!</p>");

        out.println("<p style='font-size: 20px;'>"
                + "Nome do filme: <strong>" + nome + "</strong></p>");

        out.println("<hr style='border: 1px solid #1D953E;'>");

        out.println("<a href='http://localhost:8080/clienteDAO1/ProcessaFilme'"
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
    }


    // EXCLUIR CLIENTE
    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        System.out.println("--- Request Parameters ---");

        // Method 1: Using getParameterNames() and getParameterValues()
        Enumeration<String> parameterNames = req.getParameterNames();
        while (parameterNames.hasMoreElements()) {
            String paramName = parameterNames.nextElement();
            String[] paramValues = req.getParameterValues(paramName);

            System.out.print(paramName + " = ");
            if (paramValues != null) {
                for (String value : paramValues) {
                    System.out.print(value + " ");
                }
            }
            System.out.println();
        }
    	System.out.println("req.toString()");
    	System.out.println(req.toString());
        String codigo = req.getParameter("codigo");
    	PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        out.println("<h1>Excluir Filme</h1>");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
	    	System.out.println(codigo);
			Filme fi = FilmeDAO.buscarPorCodigo(Integer.valueOf(codigo));
	        FilmeDAO.excluir(fi);
	    } catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        out.println("Filme excluido: " + codigo);
        out.println("<HR>");
    	out.println("<a href='http://localhost:8080/clienteDAO1/index.html'>Voltar para Index</a> ");
        out.println("</body></html>");
    }

    // ALTERAR CLIENTE
    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<html><body>");
        out.println("<h1>Alterar Filme</h1>");

        try {
            int codigo = Integer.parseInt(req.getParameter("codigo"));
            String nome = req.getParameter("nome");
            String classificacao = req.getParameter("classificacao");
           

            Filme fi = FilmeDAO.buscarPorCodigo(codigo);

            if (fi == null) {
                out.println("<p style='color:red'>Filme não encontrado!</p>");
            } else {
                fi.setNome(nome);
                fi.setClassificacao(classificacao);
                

                FilmeDAO.atualizar(fi);

                out.println("<p>Filme atualizado com sucesso!</p>");
            }

        } catch (Exception e) {
            out.println("<p style='color:red'>Erro: " + e.getMessage() + "</p>");
        }

        out.println("<br><a href='PaginaADM.html'>Voltar ao menu</a>");
        out.println("</body></html>");
    }

        
        
    }

