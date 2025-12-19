
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.Connection;
import java.util.*;

@SuppressWarnings("serial")
@WebServlet("/ProcessaFranquia")
public class ProcessaFranquia extends HttpServlet {

    private List<String> franquias = new ArrayList<>();
    
    
    protected void rodaPagina(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
    }

 // LISTAR FRANQUIAS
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

        out.println("<h1 style='text-align:center; color:#1D953E; padding:25px; margin:0; font-family: Ravenscroft; '>LISTA DE FRANQUIAS</h1>");

        try {
            ArrayList<Franquia> listaFranquias = FranquiaDAO.listar();

            out.println("<div class='tabela-container'>");

            out.println("<table>");
            out.println("<tr>");
            out.println("<th>Código</th>");
            out.println("<th>Nome</th>");
            out.println("<th>Cidade</th>");
            out.println("<th>Estado</th>");
            out.println("<th>Pais</th>");
            out.println("</tr>");

            for (Franquia franquia : listaFranquias) {
                out.println("<tr>");
                out.println("<td>" + franquia.getCodigo() + "</td>");
                out.println("<td>" + franquia.getNome() + "</td>");
                out.println("<td>" + franquia.getCidade() + "</td>");
                out.println("<td>" + franquia.getEstado() + "</td>");
                out.println("<td>" + franquia.getPais() + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            out.println("</div>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p style='color:white; text-align:center;'>Erro ao listar Franquias!</p>");
        }

        out.println("<div class='rodape-fixo'>");
        out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/inserirFranquia.html'\">Inserir Franquia</button>");
        out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/alterarFranquia.html'\">Alterar Franquia</button>");
        out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/excluirFranquia.html'\">Excluir Franquia</button>");
        out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/PaginaADM.html'\">Voltar ao Menu</button>");
        out.println("</div>");

        out.println("</body></html>");
    }





    // INSERIR NOVA FRANQUIA
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String nome = req.getParameter("nome");
        String cidade = req.getParameter("cidade");
        String estado = req.getParameter("estado");
        String pais = req.getParameter("pais");
       

        Franquia franquia = new Franquia(0, nome, cidade, estado, pais);
        FranquiaDAO.inserir(franquia);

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

        out.println("<p style='font-size: 24px; font-weight: bold;'>Franquia inserida com sucesso!</p>");

        out.println("<p style='font-size: 20px;'>"
                + "Nome da franquia: <strong>" + nome + "</strong></p>");

        out.println("<hr style='border: 1px solid #1D953E;'>");

        out.println("<a href='http://localhost:8080/clienteDAO1/ProcessaFranquia'"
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
        out.println("<h1>Excluir Franquia</h1>");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
	    	System.out.println(codigo);
			Franquia fr = FranquiaDAO.buscarPorCodigo(Integer.valueOf(codigo));
	        FranquiaDAO.excluir(fr);
	    } catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        out.println("Franquia excluida: " + codigo);
        out.println("<HR>");
    	out.println("<a href='http://localhost:8080/clienteDAO1/index.html'>Voltar para Index</a> ");
        out.println("</body></html>");
    }

    // ALTERAR FRANQUIA
    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<html><body>");
        out.println("<h1>Alterar Franquia</h1>");

        try {
            int codigo = Integer.parseInt(req.getParameter("codigo"));
            String nome = req.getParameter("nome");
            String cidade = req.getParameter("cidade");
            String estado = req.getParameter("estado");
            String pais = req.getParameter("pais");
       

            Franquia fr = FranquiaDAO.buscarPorCodigo(codigo);

            if (fr == null) {
                out.println("<p style='color:red'>Franquia não encontrada!</p>");
            } else {
                fr.setNome(nome);
                fr.setCidade(cidade);
                fr.setEstado(estado);
                fr.setPais(pais);
              
                FranquiaDAO.atualizar(fr);

                out.println("<p>Franquia atualizada com sucesso!</p>");
            }

        } catch (Exception e) {
            out.println("<p style='color:red'>Erro: " + e.getMessage() + "</p>");
        }

        out.println("<br><a href='PaginaADM.html'>Voltar ao menu</a>");
        out.println("</body></html>");
    }

        
        
    }

