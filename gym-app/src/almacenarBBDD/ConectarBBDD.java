package almacenarBBDD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectarBBDD {
	
	public Connection conectarBBDD() throws SQLException {
		
		try {
			
			return DriverManager.getConnection("jdbc:sqlite:data/gimnasio.db");
			
		} catch(SQLException e) {
			
            System.out.println("Error de conexión: " + e.getLocalizedMessage());
            AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
            
            return null;	
            
		}
	
			
	}
	
	
	
}
