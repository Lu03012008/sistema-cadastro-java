
 

import java.sql.Connection;
import java.sql.DriverManager;




public class AcessoBD{
 
    public static Connection conectar(String DB) throws Exception {
        String url = "jdbc:mysql://localhost:3306/"+DB;
        String user = "root"; // Altere para o seu usuário
        String password = ""; // Altere para sua senha

        // O driver é carregado automaticamente pelo DriverManager a partir do Java 6
        return DriverManager.getConnection(url, user, password);
    }

}
