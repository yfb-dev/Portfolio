package aplicacion;

public class Inscripcion {
	
	private int id_inscripcion;
	private int id_cliente;
	private int id_actividad;
	private String fecha;
	private String cliente;
	private String actividad;
	private int capacidad;
	
	public Inscripcion(int id_inscripcion, int id_cliente, int id_actividad, String fecha,
			String cliente, String actividad, int capacidad) {
		this.id_inscripcion = id_inscripcion;
		this.id_cliente = id_cliente;
		this.id_actividad = id_actividad;
		this.fecha = fecha;
		this.cliente = cliente;
		this.actividad = actividad;
		this.capacidad = capacidad;
	}
	
	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {		
		this.cliente = cliente;
	}

	public String getActividad() {
		return actividad;
	}

	public void setActividad(String actividad) {
		this.actividad = actividad;
	}

	public int getIdInscripcion() {
		return id_inscripcion;
	}

	public void setId_inscripcion(int id_inscripcion) {
		this.id_inscripcion = id_inscripcion;
	}

	public int getIdCliente() {
		return id_cliente;
	}

	public void setId_cliente(int id_cliente) {
		this.id_cliente = id_cliente;
	}

	public int getIdActividad() {
		return id_actividad;
	}

	public void setId_actividad(int id_actividad) {
		this.id_actividad = id_actividad;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public int getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(int capacidad) {
		this.capacidad = capacidad;
	}
	
}
