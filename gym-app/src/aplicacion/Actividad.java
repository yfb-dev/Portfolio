package aplicacion;

import almacenarBBDD.InscripcionDAO;

public class Actividad {
	
	private int id;
	private String nombreActividad;
	private String monitor;
	private int capacidad;
	private String horario;
	private int inscritos;
	
	public Actividad(int id, String nombreActividad, String monitor, int capacidad, String horario, int inscritos) {
		this.id = id;
		this.nombreActividad = nombreActividad;
		this.monitor = monitor;
		this.capacidad = capacidad;
		this.horario = horario;
		this.inscritos = inscritos;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {		
		this.id = id;
	}

	public String getNombreActividad() {
		return nombreActividad;
	}

	public void setActividad(String actividad) {
		this.nombreActividad = actividad;
	}

	public String getMonitor() {
		return monitor;
	}

	public void setMonitor(String monitor) {
		this.monitor = monitor;
	}

	public int getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(int capacidad) {
		this.capacidad = capacidad;
	}

	public String getHorario() {
		return horario;
	}

	public void setHorario(String horario) {
		this.horario = horario;
	}

	public int getInscritos() {
		return inscritos;
	}

	public void setInscritos(int inscritos) {
		InscripcionDAO insc = new InscripcionDAO();
		this.inscritos = insc.getTotalInscripciones();
	}
	
	
	
	
}
