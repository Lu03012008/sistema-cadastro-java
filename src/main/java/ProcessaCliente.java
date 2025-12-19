
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.Connection;
import java.util.*;

@SuppressWarnings("serial")
@WebServlet("/ProcessaCliente")
public class ProcessaCliente extends HttpServlet {

    private List<String> clientes = new ArrayList<>();
    
    
    protected void rodaPagina(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
    }

 // LISTAR CLIENTES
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

        out.println("<h1 style='text-align:center; color:#1D953E; padding:25px; margin:0; font-family: Ravenscroft; '>LISTA DE CLIENTES</h1>");

        try {
            ArrayList<Cliente> listaClientes = ClienteDAO.listar();

            out.println("<div class='tabela-container'>");

            out.println("<table>");
            out.println("<tr>");
            out.println("<th>Código</th>");
            out.println("<th>Nome</th>");
            out.println("<th>CPF</th>");
            out.println("<th>RG</th>");
            out.println("<th>Telefone</th>");
            out.println("<th>Email</th>"); 
            out.println("<th>Senha</th>");
            out.println("<th>Status</th>");
            out.println("</tr>");

            for (Cliente cliente : listaClientes) {
                out.println("<tr>");
                out.println("<td>" + cliente.getCodigo() + "</td>");
                out.println("<td>" + cliente.getNome() + "</td>");
                out.println("<td>" + cliente.getCpf() + "</td>");
                out.println("<td>" + cliente.getRg() + "</td>");
                out.println("<td>" + cliente.getTelefone() + "</td>");
                out.println("<td>" + cliente.getEmail() + "</td>");
                out.println("<td>" + cliente.getSenha() + "</td>");
                out.println("<td>" + cliente.getStatus() + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            out.println("</div>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p style='color:white; text-align:center;'>Erro ao listar clientes!</p>");
        }

        out.println("<div class='rodape-fixo'>");
        out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/inserirCliente.html'\">Inserir Cliente</button>");
        out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/alterarCliente.html'\">Alterar Cliente</button>");
        out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/excluirCliente.html'\">Excluir Cliente</button>");
        out.println("<button class='btn' onclick=\"window.location.href='http://localhost:8080/clienteDAO1/PaginaADM.html'\">Voltar ao Menu</button>");
        out.println("</div>");

        out.println("</body></html>");
    }





    // INSERIR NOVO CLIENTE
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String nome = req.getParameter("nome");
        String cpf = req.getParameter("cpf");
        String rg = req.getParameter("rg");
        String telefone = req.getParameter("telefone");
        String email = req.getParameter("email");
        String senha = req.getParameter("senha");
        String status = req.getParameter("status");

        Cliente cliente = new Cliente(0, nome, cpf, rg, telefone, email, senha, status);
        ClienteDAO.inserir(cliente);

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

        out.println("<p style='font-size: 24px; font-weight: bold;'>Cliente inserido com sucesso!</p>");

        out.println("<p style='font-size: 20px;'>"
                + "Nome do cliente: <strong>" + nome + "</strong></p>");

        out.println("<hr style='border: 1px solid #1D953E;'>");

        out.println("<a href='http://localhost:8080/clienteDAO1/ProcessaCliente'"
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
        out.println("<h1>Excluir Cliente</h1>");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
	    	System.out.println(codigo);
			Cliente c = ClienteDAO.buscarPorCodigo(Integer.valueOf(codigo));
	        ClienteDAO.excluir(c);
	    } catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        out.println("Cliente excluido: " + codigo);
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
        out.println("<h1>Alterar Cliente</h1>");

        try {
            int codigo = Integer.parseInt(req.getParameter("codigo"));
            String nome = req.getParameter("nome");
            String cpf = req.getParameter("cpf");
            String rg = req.getParameter("rg");
            String telefone = req.getParameter("telefone");
            String email = req.getParameter("email");
            String status = req.getParameter("status");

            Cliente c = ClienteDAO.buscarPorCodigo(codigo);

            if (c == null) {
                out.println("<p style='color:red'>Cliente não encontrado!</p>");
            } else {
                c.setNome(nome);
                c.setCpf(cpf);
                c.setRg(rg);
                c.setTelefone(telefone);
                c.setEmail(email);
                c.setStatus(status);

                ClienteDAO.atualizar(c);

                out.println("<p>Cliente atualizado com sucesso!</p>");
            }

        } catch (Exception e) {
            out.println("<p style='color:red'>Erro: " + e.getMessage() + "</p>");
        }

        out.println("<br><a href='PaginaADM.html'>Voltar ao menu</a>");
        out.println("</body></html>");
    }

        
        
    }

