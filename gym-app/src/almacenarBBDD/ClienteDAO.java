package almacenarBBDD;

import aplicacion.Cliente;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
	
	public static URL urlError = ClienteDAO.class.getResource("/img/error.jpg");
	public static URL urlCorrecto = ClienteDAO.class.getResource("/img/ok.png");
	
	public int getTotalClientes() {
		
		int total = 0;
		
		ConectarBBDD con = new ConectarBBDD();
		
        try (Connection conexion = con.conectarBBDD();
	        PreparedStatement st = conexion.prepareStatement(
	        	"SELECT COUNT(*) FROM clientes")) {

           ResultSet rs = st.executeQuery();

           if (rs.next()) {
               total = rs.getInt(1);
           }

       } catch (SQLException e) {
           e.printStackTrace();
           AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
       }
		
		return total;
		
	}
	
	
	public static List<Cliente> cargarClientes() {
		
		List<Cliente> lista = new ArrayList<>();
		String nombre,telefono;
		int edad,id;
		
		
		ConectarBBDD conexion = new ConectarBBDD();
		try (Connection con = conexion.conectarBBDD()) {
			
			PreparedStatement st = con.prepareStatement("SELECT * FROM clientes");
			ResultSet rs = st.executeQuery();
			
			
			while (rs.next()) {
				id = rs.getInt("id_cliente");
				nombre = rs.getString("nombre");
				edad = rs.getInt("edad");
				telefono = rs.getString("telefono");
				Cliente cliente = new Cliente(id, nombre, edad, telefono);
				lista.add(cliente);
			}
			
		} catch (SQLException e) {
            e.printStackTrace();
            AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
        }
		
		return lista;
	}
	
	
	public static void insertarCliente(Cliente cliente) {
		
		String sql = "INSERT INTO clientes (nombre, edad, telefono) VALUES (?, ?, ?)";
		
		ConectarBBDD conexion = new ConectarBBDD();
		try (Connection con = conexion.conectarBBDD()) {
				
				PreparedStatement st = con.prepareStatement(sql);
				
				st.setString(1, cliente.getNombre());
				st.setInt(2, cliente.getEdad());
				st.setString(3, cliente.getTelefono());
				st.executeUpdate();
			
		} catch (SQLException e) {
            e.printStackTrace();
            AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
        }
		
	}


	public static int eliminarCliente(int id) {
		
		String sql = "DELETE FROM clientes WHERE id_cliente = ?";
		String sqlInscripciones = "DELETE FROM inscripciones WHERE id_cliente = ?";
		int filasEliminadas = 0;
		
		ConectarBBDD conexion = new ConectarBBDD();
		try (Connection con = conexion.conectarBBDD()) {
			
			PreparedStatement st1 = con.prepareStatement(sqlInscripciones);
	        st1.setInt(1, id);
	        st1.executeUpdate();
			
			PreparedStatement st2 = con.prepareStatement(sql);
			st2.setInt(1, id);
			filasEliminadas = st2.executeUpdate();
			
		} catch (SQLException e) {
            e.printStackTrace();
            AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
        }
		
		return filasEliminadas;
	}
	
	
	public int getIdCliente(String telefono) {
		
		String sql = "SELECT id_cliente FROM clientes WHERE telefono = ?";
		int id = 0;
		
		ConectarBBDD conexion = new ConectarBBDD();
		try (Connection con = conexion.conectarBBDD()) {
			
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, telefono);
			
			ResultSet rs = st.executeQuery();
			
			if (rs.next()) {
				id = Integer.valueOf(rs.getInt("id_cliente"));
			}
			
		} catch (SQLException e) {
            e.printStackTrace();
            AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
        }
		
		return id;
		
	}


	public static String getNombreCliente(int id) {
		
		String sql = "SELECT nombre FROM clientes WHERE id_cliente = ?";
		String nombreCliente = "";
		
		try (Connection con = new ConectarBBDD().conectarBBDD();
	         PreparedStatement st = con.prepareStatement(sql)) {
			
	        st.setInt(1, id);
	        ResultSet rs = st.executeQuery();
	        
	        if (rs.next()) {
	        		nombreCliente = rs.getString("nombre");
	        }
	        
		} catch (SQLException e) { 
			e.printStackTrace(); 
			AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
		}
		
		return nombreCliente;
	}	
	
	
}
