package almacenarBBDD;

import java.net.URL;
import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import aplicacion.Inscripcion;

public class InscripcionDAO {
	
	public static URL urlError = ClienteDAO.class.getResource("/img/error.jpg");
	public static URL urlCorrecto = ClienteDAO.class.getResource("/img/ok.png");
	
	public int getTotalInscripciones() {
		
		int total = 0;
		
		ConectarBBDD con = new ConectarBBDD();
		
        try (Connection conexion = con.conectarBBDD();
	        PreparedStatement st = conexion.prepareStatement(
	        	"SELECT COUNT(*) FROM inscripciones")) {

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
	
	
	public static List<Inscripcion> cargarInscripciones() {
		
		List<Inscripcion> lista = new ArrayList<>();
		String fecha;
		int id_inscripcion, id_cliente, id_actividad, capacidad;
		String actividad, cliente;
		
		String sql = "SELECT * FROM inscripciones";
		
		ConectarBBDD conexion = new ConectarBBDD();
		try (Connection con = conexion.conectarBBDD()) {
			
			PreparedStatement st = con.prepareStatement(sql);
			ResultSet rs = st.executeQuery();			
			
			while (rs.next()) {
				id_inscripcion = rs.getInt("id_inscripcion");
				id_cliente = rs.getInt("id_cliente");
				id_actividad = rs.getInt("id_actividad");
				fecha = rs.getString("fecha");
				actividad = ActividadDAO.getActividad(id_actividad);
				cliente = ClienteDAO.getNombreCliente(id_cliente);
				capacidad = ActividadDAO.getCapacidad(id_actividad);
				
				Inscripcion insc = new Inscripcion(id_inscripcion, id_cliente, id_actividad, 
						fecha, actividad, cliente, capacidad);
				lista.add(insc);
			}
			
		} catch (SQLException e) {
            e.printStackTrace();
            AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
        }
		
		return lista;
	}
	
	
	public static int getInscritos(int id) {
		
		String sql = "SELECT COUNT(*) FROM inscripciones WHERE id_actividad = ?";
		int inscritos = 0;
		
		try (Connection con = new ConectarBBDD().conectarBBDD();
	         PreparedStatement st = con.prepareStatement(sql)) {
			
	        st.setInt(1, id);
	        ResultSet rs = st.executeQuery();
	        
	        if (rs.next()) {
	        		inscritos = rs.getInt(1);
	        }
	        
		} catch (SQLException e) { 
			e.printStackTrace(); 
			AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
		}
		
		return inscritos;
		
	}
	

	public static int anadirInscripcion(Inscripcion inscrip) {
		
		int inscritosActuales = 0;
		int capacidad;
		String sql = "INSERT INTO inscripciones (id_cliente,id_actividad,fecha) VALUES (?, ?, ?)";
		
		ConectarBBDD conexion = new ConectarBBDD();
		try (Connection con = conexion.conectarBBDD()) {
			
			inscritosActuales = getInscritos(inscrip.getIdActividad());
			capacidad = inscrip.getCapacidad();
			System.out.print(inscritosActuales);
			
			if (inscritosActuales < capacidad) {
				
				PreparedStatement st = con.prepareStatement(sql);
				
				st.setInt(1, inscrip.getIdCliente());
				st.setInt(2, inscrip.getIdActividad());
				st.setString(3, inscrip.getFecha());
				st.executeUpdate();
				
			}
			
		} catch (SQLException e) {
            e.printStackTrace();
            AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
        }
		
		return inscritosActuales;
	}
	
	
	public static boolean yaEstaInscrito(int idCliente, int idActividad) {
	    
		boolean existe = false;
	    String sql = "SELECT COUNT(*) FROM inscripciones WHERE id_cliente = ? AND id_actividad = ?";
	    
	    ConectarBBDD conexion = new ConectarBBDD();
	    try (Connection con = conexion.conectarBBDD();
	         PreparedStatement st = con.prepareStatement(sql)) {
	        
	        st.setInt(1, idCliente);
	        st.setInt(2, idActividad);
	        ResultSet rs = st.executeQuery();
	        
	        if (rs.next() && rs.getInt(1) > 0) {
	            existe = true;
	        }
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	        AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
	    }
	    
	    return existe;
	    
	}
	
	
	public static int eliminarInscripcion(Inscripcion inscrip) {
		
		String sql = "DELETE FROM inscripciones WHERE id_cliente = ? AND id_actividad = ?";
		int filasEliminadas = 0;
		
		ConectarBBDD conexion = new ConectarBBDD();
		try (Connection con = conexion.conectarBBDD();				
			PreparedStatement st = con.prepareStatement(sql)) {
				
				st.setInt(1, inscrip.getIdCliente());
		        st.setInt(2, inscrip.getIdActividad());
				filasEliminadas = st.executeUpdate();
			
				cargarInscripciones();
				ActividadDAO.cargarActividades();
				
		} catch (SQLException e) {
            e.printStackTrace();
            AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
        }
		
		return filasEliminadas;
		
	}
	
	
}
