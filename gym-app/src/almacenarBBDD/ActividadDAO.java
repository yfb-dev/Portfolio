package almacenarBBDD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import aplicacion.Actividad;

public class ActividadDAO {
	
	public int getTotalActividades() {
		
		int total = 0;
		
		ConectarBBDD con = new ConectarBBDD();
		
		try (Connection conexion = con.conectarBBDD();
	        PreparedStatement st = conexion.prepareStatement(
	        	"SELECT COUNT(*) FROM actividades")) {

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
	
	
	public static List<Actividad> cargarActividades() {
		
		List<Actividad> lista = new ArrayList<>();
		String actividad,monitor, horario;
		int capacidad, id, inscripciones;
		
		String sql = "SELECT a.*, (SELECT COUNT(*) FROM inscripciones i WHERE i.id_actividad = a.id_actividad) "
				+ "AS total_inscritos FROM actividades a";
		
		ConectarBBDD conexion = new ConectarBBDD();
		try (Connection con = conexion.conectarBBDD()) {
			
			PreparedStatement st = con.prepareStatement(sql);
			ResultSet rs = st.executeQuery();
			
			while (rs.next()) {
				id = rs.getInt("id_actividad");
				actividad = rs.getString("actividad");
				capacidad = rs.getInt("capacidad");
				monitor = rs.getString("monitor");
				horario = rs.getString("horario");				
				inscripciones = rs.getInt("total_inscritos");
				
				Actividad act = new Actividad(id, actividad, monitor, capacidad, horario, inscripciones);
				lista.add(act);
			}
			
		} catch (SQLException e) {
            e.printStackTrace();
            AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
        }
		
		return lista;
	}


	public static void anadirActividad(Actividad act) {
		
		String sql = "INSERT INTO actividades (actividad,monitor,capacidad,horario) VALUES (?, ?, ?, ?)";
		
		ConectarBBDD conexion = new ConectarBBDD();
		try (Connection con = conexion.conectarBBDD()) {
				
			PreparedStatement st = con.prepareStatement(sql);
			
			st.setString(1, act.getNombreActividad());
			st.setString(2, act.getMonitor());
			st.setInt(3, act.getCapacidad());
			st.setString(4, act.getHorario());
			st.executeUpdate();
				
		} catch (SQLException e) {
            e.printStackTrace();
            AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
        }
		
	}


	public static int eliminarActividad(int idAct) {
		
		int filasEliminadas = 0;
		String sql = "DELETE FROM actividades WHERE id_actividad = ?";
		String sqlInscripciones = "DELETE FROM inscripciones WHERE id_actividad = ?";
			
			ConectarBBDD conexion = new ConectarBBDD();
			try (Connection con = conexion.conectarBBDD()) {
				
				PreparedStatement st = con.prepareStatement(sqlInscripciones);
				st.setInt(1, idAct);
				st.executeUpdate();
				
				PreparedStatement st2 = con.prepareStatement(sql);
				st2.setInt(1, idAct);
				filasEliminadas = st2.executeUpdate();
				
			} catch (SQLException e) {
	            e.printStackTrace();
	            AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
	        } 
			
		return filasEliminadas;
	}
	
	
	public static String  getActividad(int id) {
		
		String sql = "SELECT actividad FROM actividades WHERE id_actividad = ?";
		String nombreActividad = "";
		
		try (Connection con = new ConectarBBDD().conectarBBDD();
	         PreparedStatement st = con.prepareStatement(sql)) {
			
	        st.setInt(1, id);
	        ResultSet rs = st.executeQuery();
	        
	        if (rs.next()) {
	        		nombreActividad = rs.getString("actividad");
	        }
	        
		} catch (SQLException e) { 
			e.printStackTrace();
			AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
		}
		
		return nombreActividad;
		
	}
	
	
	public static int getCapacidad(int id) {
		
		String sql = "SELECT capacidad FROM actividades WHERE id_actividad = ?";
		int capacidad = 0;
		
		try (Connection con = new ConectarBBDD().conectarBBDD();
	         PreparedStatement st = con.prepareStatement(sql)) {
			
	        st.setInt(1, id);
	        ResultSet rs = st.executeQuery();
	        
	        if (rs.next()) {
	        		capacidad = rs.getInt("capacidad");
	        }
	        
		} catch (SQLException e) { 
			e.printStackTrace();
			AlmacenarFichero.guardarErroresFichero(e.getLocalizedMessage());
		}
		
		return capacidad;
		
	}
	
}
