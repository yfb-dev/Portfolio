package interfazGrafica;

import almacenarBBDD.*;

import aplicacion.*;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.BevelBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.List;

import javax.swing.JTabbedPane;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JSeparator;
import javax.swing.JSpinner;
import java.awt.Font;
import java.awt.Insets;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import javax.swing.JScrollPane;
import javax.swing.border.EtchedBorder;
import javax.swing.SpinnerNumberModel;
import java.awt.Toolkit;

public class VentanaGestion extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTabbedPane tabbedPane;
	private JPanel pestanaClientes;
	private JSeparator separador1;
	private JTextField campoNombreCliente;
	private JTextField campoTelefono;
	private JSpinner campoEdad;
	private JLabel lblNombreCompleto;
	private JLabel lblEdad;
	private JLabel lblTelfono;
	private JButton botonAnadirCliente;
	private JTable tablaClientes;
	private JSeparator separador2;
	private JLabel lblNombreCompleto2;
	private JTextField campoEliminarCliente;
	private JButton botonEliminarCliente;
	private JPanel pestanaActividades;
	private JLabel lblNombre;
	private JTextField campoActividad;
	private JLabel lblCapacidad;
	private JLabel lblHorario;
	private JButton botonAnadirActividad;
	private JLabel lblMonitor;
	private JPanel pestanaInscripciones;
	private JSpinner campoCapacidad;
	private JSeparator separador3;
	private JLabel lblActividadAEliminar;
	private JTextField campoEliminarAct;
	private JButton btnEliminarActividad;
	private JSeparator separador4;
	private JTable tablaActividades;
	private JComboBox campoMonitor;
	private JComboBox campoHorario;
	private JButton botonInscribir;
	private JComboBox campoActividadInscribir;
	private JLabel lblActividades1;
	private JLabel lblClientes1;
	private JComboBox campoClienteInscribir;
	private JSeparator separador5;
	private JComboBox campoClienteDesinscribir;
	private JLabel lblClientes2;
	private JLabel lblActividades2;
	private JComboBox campoActividadDesinscribir;
	private JButton botonDesinscribir;
	private JSeparator separador6;
	private JTable tablaInscripciones;
	private JScrollPane scrollPaneClientes;
	private JScrollPane scrollPaneActividades;
	private JScrollPane scrollPaneInscripciones;
	
	
	public VentanaGestion() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("img\\favicon.png"));
		setTitle("Michinasio");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 678, 398);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.add(getTabbedPane());
	}
	
	private JTabbedPane getTabbedPane() {
		if (tabbedPane == null) {
			tabbedPane = new JTabbedPane(JTabbedPane.TOP);
			tabbedPane.setBackground(new Color(255, 255, 255));
			tabbedPane.setBounds(0, 0, 662, 359);
			tabbedPane.addTab("Clientes", null, getPestanaClientes(), null);
			tabbedPane.addTab("Actividades", null, getPestanaActividades(), null);
			tabbedPane.addTab("Inscripciones", null, getPestanaInscripciones(), null);
		}
		return tabbedPane;
	}
	
	private JPanel getPestanaClientes() {
		
		if (pestanaClientes == null) {
			pestanaClientes = new JPanel();
			pestanaClientes.setLayout(null);
			pestanaClientes.add(getSeparador1());
			pestanaClientes.add(getCampoNombreCliente());
			pestanaClientes.add(getCampoTelefono());
			pestanaClientes.add(getCampoEdad());
			pestanaClientes.add(getLblNombreCompleto());
			pestanaClientes.add(getLblEdad());
			pestanaClientes.add(getLblTelfono());
			pestanaClientes.add(getBotonAnadirCliente());
			pestanaClientes.add(getScrollPaneClientes());
			pestanaClientes.add(getSeparador2());
			pestanaClientes.add(getLblNombreCompleto2());
			pestanaClientes.add(getCampoEliminarCliente());
			pestanaClientes.add(getBotonEliminarCliente());
		}
		return pestanaClientes;
	}
	
	private JSeparator getSeparador1() {
		if (separador1 == null) {
			separador1 = new JSeparator();
			separador1.setBounds(10, 62, 637, 18);
		}
		return separador1;
	}
	
	private JTextField getCampoNombreCliente() {
		if (campoNombreCliente == null) {
			campoNombreCliente = new JTextField();
			campoNombreCliente.setBounds(120, 22, 155, 20);
			campoNombreCliente.setColumns(10);
		}
		return campoNombreCliente;
	}
	
	private JTextField getCampoTelefono() {
		if (campoTelefono == null) {
			campoTelefono = new JTextField();
			campoTelefono.setColumns(10);
			campoTelefono.setBounds(433, 22, 79, 20);
		}
		return campoTelefono;
	}
	
	private JSpinner getCampoEdad() {
		if (campoEdad == null) {
			campoEdad = new JSpinner();
			campoEdad.setModel(new SpinnerNumberModel(16, 16, 90, 1));
			campoEdad.setFont(new Font("Tahoma", Font.PLAIN, 12));
			campoEdad.setBounds(328, 22, 38, 20);
		}
		return campoEdad;
	}
	
	private JLabel getLblNombreCompleto() {
		if (lblNombreCompleto == null) {
			lblNombreCompleto = new JLabel("Nombre completo");
			lblNombreCompleto.setFont(new Font("Candara", Font.BOLD, 12));
			lblNombreCompleto.setBounds(22, 25, 141, 18);
		}
		return lblNombreCompleto;
	}
	
	private JLabel getLblEdad() {
		if (lblEdad == null) {
			lblEdad = new JLabel("Edad");
			lblEdad.setFont(new Font("Candara", Font.BOLD, 12));
			lblEdad.setBounds(295, 24, 43, 18);
		}
		return lblEdad;
	}
	
	private JLabel getLblTelfono() {
		if (lblTelfono == null) {
			lblTelfono = new JLabel("Teléfono");
			lblTelfono.setFont(new Font("Candara", Font.BOLD, 12));
			lblTelfono.setBounds(381, 24, 79, 18);
		}
		return lblTelfono;
	}
	
	private JButton getBotonAnadirCliente() {
		if (botonAnadirCliente == null) {
			botonAnadirCliente = new JButton("AÑADIR CLIENTE");
			botonAnadirCliente.setMargin(new Insets(8, 8, 1, 8));
			botonAnadirCliente.setFont(new Font("Candara", Font.BOLD, 13));
			botonAnadirCliente.setBounds(522, 21, 125, 25);
			botonAnadirCliente.setBackground(new Color(51, 153, 204));
			
			botonAnadirCliente.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseEntered(MouseEvent e) {
					botonAnadirCliente.setBackground(new Color(31, 113, 164));
				}

				@Override
				public void mouseExited(MouseEvent e) {
					botonAnadirCliente.setBackground(new Color(51, 153, 204));
				}
				
				@Override
				public void mouseClicked(MouseEvent e) {
					
					String nombre = campoNombreCliente.getText();
					int edad = (int) campoEdad.getValue();
					String telefono = campoTelefono.getText();
					
					Cliente cliente = new Cliente(0,nombre,edad,telefono);
					
					if (!(campoNombreCliente.getText().isEmpty() || campoTelefono.getText().isEmpty())) {
						ClienteDAO.insertarCliente(cliente);
						advertenciaCorrecto("¡Éxito! Cliente " + cliente.getNombre() + " registrado correctamente");
					} else {
						advertenciaError("¡Gatástrofe! Debes introducir nombre, edad y teléfono");
					}
					
					campoNombreCliente.setText("");
					campoTelefono.setText("");
					refrescarTablaClientes();
					refrescarClientesInscripcion();
					
				}
			});
			botonAnadirCliente.setForeground(Color.WHITE);
			botonAnadirCliente.setBorder(new CompoundBorder(new LineBorder(new Color(25, 25, 112), 1, true),
					new BevelBorder(BevelBorder.RAISED, null, null, null, null)));
			
		}
		return botonAnadirCliente;
	}
	
	public JTable getTablaClientes() {
		if (tablaClientes == null) {
			tablaClientes = new JTable();
			
			tablaClientes.getTableHeader().setReorderingAllowed(false);
			tablaClientes.setBorder(new EtchedBorder(EtchedBorder.RAISED, null, null));
			List<Cliente> listaClientes = ClienteDAO.cargarClientes();
			
			tablaClientes.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"ID CLIENTE", "NOMBRE", "EDAD", "TEL\u00C9FONO"
				}
			) {
				Class[] columnTypes = new Class[] {
					Integer.class, String.class, Integer.class, String.class
				};
				public Class getColumnClass(int columnIndex) {
					return columnTypes[columnIndex];
				}
				boolean[] columnEditables = new boolean[] {
					false, false, false, false
				};
				public boolean isCellEditable(int row, int column) {
					return columnEditables[column];
				}
			});
			
			DefaultTableModel modelo = (DefaultTableModel) tablaClientes.getModel();
			
			for (Cliente c : listaClientes) {
				modelo.addRow(new Object[] {
					c.getId(),
					c.getNombre(),
					c.getEdad(),
					c.getTelefono()
				});
			}
		}
		
		return tablaClientes;
	}
	
	
	public void refrescarTablaClientes() {
		
	    DefaultTableModel modelo = (DefaultTableModel) tablaClientes.getModel();
	    
	    modelo.setRowCount(0);
	    
	    List<Cliente> lista = ClienteDAO.cargarClientes();
	    
	    for (Cliente c : lista) {
	        modelo.addRow(new Object[] {
	            c.getId(), c.getNombre(), c.getEdad(), c.getTelefono()
	        });
	    }
	    
	}
	
	
	private JSeparator getSeparador2() {
		if (separador2 == null) {
			separador2 = new JSeparator();
			separador2.setBounds(10, 123, 637, 18);
		}
		return separador2;
	}
	
	private JLabel getLblNombreCompleto2() {
		if (lblNombreCompleto2 == null) {
			lblNombreCompleto2 = new JLabel("ID del cliente a eliminar");
			lblNombreCompleto2.setFont(new Font("Candara", Font.BOLD, 12));
			lblNombreCompleto2.setBounds(20, 84, 141, 18);
		}
		return lblNombreCompleto2;
	}
	
	private JTextField getCampoEliminarCliente() {
		if (campoEliminarCliente == null) {
			campoEliminarCliente = new JTextField();
			campoEliminarCliente.setColumns(10);
			campoEliminarCliente.setBounds(144, 82, 79, 20);
		}
		return campoEliminarCliente;
	}
	
	private JButton getBotonEliminarCliente() {
		if (botonEliminarCliente == null) {
			botonEliminarCliente = new JButton("ELIMINAR CLIENTE");
			botonEliminarCliente.addMouseListener(new MouseAdapter() {
				
				@Override
				public void mouseEntered(MouseEvent e) {
					botonEliminarCliente.setBackground(new Color(31, 113, 164));
				}

				@Override
				public void mouseExited(MouseEvent e) {
					botonEliminarCliente.setBackground(new Color(51, 153, 204));
				}
				
				@Override
				public void mouseClicked(MouseEvent e) {
					
					try {
						
						if (campoEliminarCliente.getText().isEmpty()) {
							advertenciaError("¡Gatástrofe! Debes introducir un ID de cliente válido");
							return;
						}
						
						int id = Integer.parseInt(campoEliminarCliente.getText());
						
						List<Cliente> listaClientes = ClienteDAO.cargarClientes();
						String nombre = "";
						
						for (Cliente c : listaClientes) if(c.getId() == id) nombre = c.getNombre();
						
						int respuesta = advertenciaPreguntar("¿Eliminar al cliente " + nombre + "?");
						
						if (respuesta == JOptionPane.YES_OPTION) {
							
							int camposEliminados = ClienteDAO.eliminarCliente(id);
							campoEliminarCliente.setText("");
							
							
							if (camposEliminados > 0) {
								
								refrescarTablaClientes();
								refrescarClientesInscripcion();
								refrescarTablaInscripciones();
								refrescarTablaActividades();
								
								advertenciaCorrecto("¡Éxito! Cliente " + nombre + " eliminado correctamente");
								
								
							} else {
								advertenciaError("¡Gatástrofe! No existe ningún cliente con el ID " + id);
							}
							
						}
					
					} catch(NumberFormatException ex) {
						advertenciaError("¡Gatástrofe! Debes introducir un ID de cliente válido");
						AlmacenarFichero.guardarErroresFichero(ex.getLocalizedMessage());
				    }
				}	
			});
			botonEliminarCliente.setMargin(new Insets(8, 8, 1, 8));
			botonEliminarCliente.setForeground(Color.WHITE);
			botonEliminarCliente.setFont(new Font("Candara", Font.BOLD, 13));
			botonEliminarCliente.setBorder(new CompoundBorder(new LineBorder(new Color(25, 25, 112), 1, true),
					new BevelBorder(BevelBorder.RAISED, null, null, null, null)));
			botonEliminarCliente.setBackground(new Color(51, 153, 204));
			botonEliminarCliente.setBounds(241, 81, 125, 25);
		}
		return botonEliminarCliente;
	}
	
	private JPanel getPestanaActividades() {
		if (pestanaActividades == null) {
			pestanaActividades = new JPanel();
			pestanaActividades.setLayout(null);
			pestanaActividades.add(getLblNombre());
			pestanaActividades.add(getCampoActividad());
			pestanaActividades.add(getLblCapacidad());
			pestanaActividades.add(getLblHorario());
			pestanaActividades.add(getBotonAnadirActividad());
			pestanaActividades.add(getLblMonitor());
			pestanaActividades.add(getCampoCapacidad());
			pestanaActividades.add(getSeparador3());
			pestanaActividades.add(getLblActividadAEliminar());
			pestanaActividades.add(getTextField2());
			pestanaActividades.add(getBtnEliminarActividad());
			pestanaActividades.add(getSeparador4());
			pestanaActividades.add(getScrollPaneActividades());
			pestanaActividades.add(getCampoMonitor());
			pestanaActividades.add(getCampoHorario());
		}
		return pestanaActividades;
	}
	
	private JLabel getLblNombre() {
		if (lblNombre == null) {
			lblNombre = new JLabel("Actividad");
			lblNombre.setBounds(10, 26, 92, 15);
			lblNombre.setFont(new Font("Candara", Font.BOLD, 12));
		}
		return lblNombre;
	}
	
	private JTextField getCampoActividad() {
		if (campoActividad == null) {
			campoActividad = new JTextField();
			campoActividad.setBounds(62, 22, 65, 19);
			campoActividad.setColumns(10);
		}
		return campoActividad;
	}
	
	private JLabel getLblCapacidad() {
		if (lblCapacidad == null) {
			lblCapacidad = new JLabel("Capacidad");
			lblCapacidad.setBounds(404, 26, 65, 15);
			lblCapacidad.setFont(new Font("Candara", Font.BOLD, 12));
		}
		return lblCapacidad;
	}
	
	private JLabel getLblHorario() {
		if (lblHorario == null) {
			lblHorario = new JLabel("Horario");
			lblHorario.setBounds(275, 26, 46, 15);
			lblHorario.setFont(new Font("Candara", Font.BOLD, 12));
		}
		return lblHorario;
	}
	
	private JButton getBotonAnadirActividad() {
		if (botonAnadirActividad == null) {
			botonAnadirActividad = new JButton("AÑADIR ACTIVIDAD");
			botonAnadirActividad.addMouseListener(new MouseAdapter() {

				@Override
				public void mouseEntered(MouseEvent e) {
					botonAnadirActividad.setBackground(new Color(31, 113, 164));
				}

				@Override
				public void mouseExited(MouseEvent e) {
					botonAnadirActividad.setBackground(new Color(51, 153, 204));
				}
				
				@Override
				public void mouseClicked(MouseEvent e) {
						
						String actividad = campoActividad.getText();
						String monitor = campoMonitor.getSelectedItem().toString();
						int capacidad = (int) campoCapacidad.getValue();
						String horario = campoHorario.getSelectedItem().toString();
						int inscripciones = 0;
						
						Actividad act = new Actividad(0, actividad, monitor, capacidad, horario, inscripciones);
						
						
						
						if (!campoActividad.getText().isEmpty()) {
							
							ActividadDAO.anadirActividad(act);
							advertenciaCorrecto("¡Éxito! Actividad " + act.getNombreActividad() + " registrada correctamente");
							
						} else {
							advertenciaError("¡Gatástrofe! Debes completar todos los campos");
						}
						
						campoActividad.setText("");
						refrescarTablaActividades();
						refrescarActividadesInscripcion();
						
				}
				
			});
			botonAnadirActividad.setBounds(511, 19, 125, 29);
			botonAnadirActividad.setMargin(new Insets(8, 8, 1, 8));
			botonAnadirActividad.setForeground(Color.WHITE);
			botonAnadirActividad.setFont(new Font("Candara", Font.BOLD, 12));
			botonAnadirActividad.setBorder(new CompoundBorder(new LineBorder(new Color(25, 25, 112), 1, true),					new BevelBorder(BevelBorder.RAISED, null, null, null, null)));
			botonAnadirActividad.setBackground(new Color(51, 153, 204));
		}
		return botonAnadirActividad;
	}
	
	private JLabel getLblMonitor() {
		if (lblMonitor == null) {
			lblMonitor = new JLabel("Monitor");
			lblMonitor.setFont(new Font("Candara", Font.BOLD, 12));
			lblMonitor.setBounds(137, 26, 83, 15);
		}
		return lblMonitor;
	}
	
	private JPanel getPestanaInscripciones() {
		if (pestanaInscripciones == null) {
			pestanaInscripciones = new JPanel();
			pestanaInscripciones.setLayout(null);
			pestanaInscripciones.add(getBotonInscribir());
			pestanaInscripciones.add(getCampoActividadInscribir());
			pestanaInscripciones.add(getLblActividades1());
			pestanaInscripciones.add(getLblClientes1());
			pestanaInscripciones.add(getCampoClienteInscribir());
			pestanaInscripciones.add(getSeparador5());
			pestanaInscripciones.add(getCampoClienteDesinscribir());
			pestanaInscripciones.add(getLblClientes2());
			pestanaInscripciones.add(getLblActividades2());
			pestanaInscripciones.add(getCampoActividadDesinscribir());
			pestanaInscripciones.add(getBotonDesinscribir());
			pestanaInscripciones.add(getSeparador6());
			pestanaInscripciones.add(getScrollPaneInscripciones());
		}
		return pestanaInscripciones;
	}
	
	private JSpinner getCampoCapacidad() {
		if (campoCapacidad == null) {
			campoCapacidad = new JSpinner();
			campoCapacidad.setModel(new SpinnerNumberModel(1, 1, 20, 1));
			campoCapacidad.setFont(new Font("Tahoma", Font.PLAIN, 12));
			campoCapacidad.setBounds(462, 20, 39, 20);
		}
		return campoCapacidad;
	}
	
	private JSeparator getSeparador3() {
		if (separador3 == null) {
			separador3 = new JSeparator();
			separador3.setBounds(10, 69, 637, 2);
		}
		return separador3;
	}
	
	private JLabel getLblActividadAEliminar() {
		if (lblActividadAEliminar == null) {
			lblActividadAEliminar = new JLabel("ID de la actividad");
			lblActividadAEliminar.setFont(new Font("Candara", Font.BOLD, 12));
			lblActividadAEliminar.setBounds(42, 91, 103, 15);
		}
		return lblActividadAEliminar;
	}
	
	private JTextField getTextField2() {
		if (campoEliminarAct == null) {
			campoEliminarAct = new JTextField();
			campoEliminarAct.setColumns(10);
			campoEliminarAct.setBounds(137, 87, 89, 19);
		}
		return campoEliminarAct;
	}
	
	private JButton getBtnEliminarActividad() {
		if (btnEliminarActividad == null) {
			btnEliminarActividad = new JButton("ELIMINAR");
			btnEliminarActividad.addMouseListener(new MouseAdapter() {
				
				@Override
				public void mouseEntered(MouseEvent e) {
					btnEliminarActividad.setBackground(new Color(31, 113, 164));
				}

				@Override
				public void mouseExited(MouseEvent e) {
					btnEliminarActividad.setBackground(new Color(51, 153, 204));
				}
				
				@Override
				public void mouseClicked(MouseEvent e) {
					
					try {
						
						if (campoEliminarAct.getText().isEmpty()) {
						    
						    advertenciaError("¡Gatástrofe! Debes introducir el ID para eliminar una actividad");
						    return;
							
						}
						
						int idActividad = Integer.parseInt(campoEliminarAct.getText());
						String nombreActividad = "";
						
						List<Actividad> listaActividades = ActividadDAO.cargarActividades();
						
						for (Actividad a : listaActividades) {
							if (a.getId() == idActividad) nombreActividad = a.getNombreActividad(); 
						}
						
						int respuesta = advertenciaEliminar("¿Eliminar la actividad " + nombreActividad + "?");
						int filasEliminadas = 0;
						
						if (respuesta == JOptionPane.YES_OPTION) filasEliminadas= ActividadDAO.eliminarActividad(idActividad);
						campoEliminarAct.setText("");
						
						refrescarTablaActividades();
						refrescarTablaInscripciones();
						refrescarClientesInscripcion();
						refrescarActividadesInscripcion();
						
						if (filasEliminadas > 0) advertenciaEliminadoCorrectamente("Actividad " + nombreActividad + " eliminada correctamente");
						else advertenciaNoExiste("No existe la actividad " + nombreActividad);
						
							
					} catch (NumberFormatException ex) {
						advertenciaError("¡Gatástrofe! Debes introducir un ID de cliente válido");
						AlmacenarFichero.guardarErroresFichero(ex.getLocalizedMessage());
					}
					
				}
				
			});
			btnEliminarActividad.setMargin(new Insets(8, 8, 1, 8));
			btnEliminarActividad.setForeground(Color.WHITE);
			btnEliminarActividad.setFont(new Font("Candara", Font.BOLD, 12));
			btnEliminarActividad.setBorder(new CompoundBorder(new LineBorder(new Color(25, 25, 112), 1, true),					new BevelBorder(BevelBorder.RAISED, null, null, null, null)));
			btnEliminarActividad.setBackground(new Color(51, 153, 204));
			btnEliminarActividad.setBounds(245, 84, 92, 29);
		}
		return btnEliminarActividad;
	}
	
	private JSeparator getSeparador4() {
		if (separador4 == null) {
			separador4 = new JSeparator();
			separador4.setBounds(10, 129, 637, 15);
		}
		return separador4;
	}
	
	private JTable getTablaActividades() {
		if (tablaActividades == null) {
			tablaActividades = new JTable();
			
			tablaActividades.getTableHeader().setReorderingAllowed(false);
			tablaActividades.setBorder(new EtchedBorder(EtchedBorder.RAISED, null, null));
			List<Actividad> listaActividades = ActividadDAO.cargarActividades();
			
			tablaActividades.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"ID", "ACTIVIDAD", "MONITOR", "HORARIO", "CAPACIDAD", "INSCRIPCIONES"
				}
			) {
				Class[] columnTypes = new Class[] {
					Integer.class, String.class, String.class, String.class, Integer.class, Integer.class
				};
				public Class getColumnClass(int columnIndex) {
					return columnTypes[columnIndex];
				}
				boolean[] columnEditables = new boolean[] {
					false, false, false, false, false, false
				};
				public boolean isCellEditable(int row, int column) {
					return columnEditables[column];
				}
			});
			
			DefaultTableModel modelo = (DefaultTableModel) tablaActividades.getModel();
			
			for (Actividad a : listaActividades) {
				modelo.addRow(new Object[] {
					a.getId(),
					a.getNombreActividad(),
					a.getMonitor(),
					a.getHorario(),
					a.getCapacidad(),
					a.getInscritos()
				});
				
			}
		}
		
		return tablaActividades;
			
	}
	
	
	public void refrescarTablaActividades() {
		
	    DefaultTableModel modelo = (DefaultTableModel) tablaActividades.getModel();
	    
	    modelo.setRowCount(0);
	    
	    List<Actividad> lista = ActividadDAO.cargarActividades();
	    
	    for (Actividad a : lista) {
	        modelo.addRow(new Object[] {
	        		a.getId(),a.getNombreActividad(),a.getMonitor(),a.getHorario(),
	    			a.getCapacidad(),a.getInscritos()
	        });
	    }		
	}
	
	
	private JComboBox getCampoMonitor() {
		if (campoMonitor == null) {
			campoMonitor = new JComboBox();
			campoMonitor.setBackground(new Color(255, 255, 255));
			campoMonitor.setFont(new Font("Tahoma", Font.PLAIN, 12));
			campoMonitor.setModel(new DefaultComboBoxModel(new String[] {"Karen", "Karencio"}));
			campoMonitor.setBounds(183, 21, 82, 20);
		}
		return campoMonitor;
	}
	
	private JComboBox getCampoHorario() {
		if (campoHorario == null) {
			campoHorario = new JComboBox();
			campoHorario.setBackground(new Color(255, 255, 255));
			campoHorario.setFont(new Font("Tahoma", Font.PLAIN, 12));
			campoHorario.setModel(new DefaultComboBoxModel(new String[] {"Mañana", "Tarde"}));
			campoHorario.setBounds(319, 21, 75, 20);
		}
		return campoHorario;
	}
	
	private JButton getBotonInscribir() {
		if (botonInscribir == null) {
			botonInscribir = new JButton("INSCRIBIR");
			botonInscribir.addMouseListener(new MouseAdapter() {

				@Override
				public void mouseEntered(MouseEvent e) {
					botonInscribir.setBackground(new Color(31, 113, 164));
				}

				@Override
				public void mouseExited(MouseEvent e) {
					botonInscribir.setBackground(new Color(51, 153, 204));
				}
				
				@Override
				public void mouseClicked(MouseEvent e) {
					
					String nombreCliente = (String) campoClienteInscribir.getSelectedItem();
				   	String nombreActividad = (String) campoActividadInscribir.getSelectedItem();
					
					if (nombreCliente == null || nombreActividad == null) {
						
					    advertenciaError("¡Gatástrofe! Debes elegir un cliente y una actividad");
					    return;
					    
					} 
					
					nombreCliente = nombreCliente.toString();
					nombreActividad = nombreActividad.toString();
					String fecha = LocalDate.now().toString();
					int idCliente = 0;
					int idActividad = 0;
					
					List<Cliente> listaClientes = ClienteDAO.cargarClientes();
					for (Cliente c : listaClientes) {
						if (nombreCliente.equalsIgnoreCase(c.getNombre().trim())) {
							idCliente = c.getId();
						}
					}
					
					List<Actividad> listaAct = ActividadDAO.cargarActividades();
					for (Actividad a : listaAct) {
						if (nombreActividad.equalsIgnoreCase(a.getNombreActividad().trim())) {
							idActividad = a.getId();
						}
					}
					
					int capacidad = ActividadDAO.getCapacidad(idActividad);
					int inscritosActuales = InscripcionDAO.getInscritos(idActividad);
					
					if (InscripcionDAO.yaEstaInscrito(idCliente, idActividad)) {
						
					    advertenciaError("¡Gatástrofe! El cliente " + nombreCliente + " ya está apuntado a " + nombreActividad);
					
					} else if (inscritosActuales >= capacidad) {
					    
						advertenciaError("¡Miauforo completo! No hay plazas en " + nombreActividad);
					
					} else {
						
					    Inscripcion inscrip = new Inscripcion(0, idCliente, idActividad, fecha, nombreCliente, nombreActividad, capacidad);
					    InscripcionDAO.anadirInscripcion(inscrip);
					    
					    advertenciaCorrecto("¡Éxito! " + nombreCliente + " inscrito en " + nombreActividad);
					    
					    refrescarTablaInscripciones();
					    refrescarTablaActividades(); 
					    
					}
					
					
				}
				
			});
			botonInscribir.setMargin(new Insets(8, 8, 1, 8));
			botonInscribir.setForeground(Color.WHITE);
			botonInscribir.setFont(new Font("Candara", Font.BOLD, 12));
			botonInscribir.setBorder(new CompoundBorder(new LineBorder(new Color(25, 25, 112), 1, true),					new BevelBorder(BevelBorder.RAISED, null, null, null, null)));
			botonInscribir.setBackground(new Color(51, 153, 204));
			botonInscribir.setBounds(57, 90, 125, 33);
		}
		return botonInscribir;
	}
	
	private JComboBox getCampoActividadInscribir() {
		if (campoActividadInscribir == null) {
			campoActividadInscribir = new JComboBox();
			campoActividadInscribir.setBounds(76, 48, 121, 20);
			
			campoActividadInscribir.setBackground(new Color(255, 255, 255));
			campoActividadInscribir.setFont(new Font("Tahoma", Font.PLAIN, 12));
			
			List<Actividad> listaActividades = ActividadDAO.cargarActividades();
			DefaultComboBoxModel modelo = new DefaultComboBoxModel();
			
			for (Actividad a : listaActividades) {
				modelo.addElement(a.getNombreActividad());
			}
			
			campoActividadInscribir.setModel(modelo);
		}
		return campoActividadInscribir;
	}
	
	private JLabel getLblActividades1() {
		if (lblActividades1 == null) {
			lblActividades1 = new JLabel("Actividad");
			lblActividades1.setFont(new Font("Candara", Font.BOLD, 12));
			lblActividades1.setBounds(20, 53, 61, 15);
		}
		return lblActividades1;
	}
	
	private JLabel getLblClientes1() {
		if (lblClientes1 == null) {
			lblClientes1 = new JLabel("Cliente");
			lblClientes1.setFont(new Font("Candara", Font.BOLD, 12));
			lblClientes1.setBounds(20, 21, 61, 15);
		}
		return lblClientes1;
	}
	
	private JComboBox getCampoClienteInscribir() {
		if (campoClienteInscribir == null) {
			campoClienteInscribir = new JComboBox();
			
			campoClienteInscribir.setBackground(new Color(255, 255, 255));
			campoClienteInscribir.setFont(new Font("Tahoma", Font.PLAIN, 12));
			
			List<Cliente> listaClientes = ClienteDAO.cargarClientes();
			DefaultComboBoxModel<Object> modelo = new DefaultComboBoxModel<>();
			
			for (Cliente clie : listaClientes) {
				modelo.addElement(clie.getNombre());
			}
			
			campoClienteInscribir.setModel(modelo);
			campoClienteInscribir.setBounds(78, 16, 119, 20);
		}
		return campoClienteInscribir;
	}
	
	private JSeparator getSeparador5() {
		if (separador5 == null) {
			separador5 = new JSeparator();
			separador5.setBounds(0, 149, 248, 2);
		}
		return separador5;
	}
	
	private JComboBox getCampoClienteDesinscribir() {
		if (campoClienteDesinscribir == null) {
			campoClienteDesinscribir = new JComboBox();
			campoClienteDesinscribir.setBounds(78, 181, 119, 20);
			
			campoClienteDesinscribir.setBackground(new Color(255, 255, 255));
			campoClienteDesinscribir.setFont(new Font("Tahoma", Font.PLAIN, 12));
			
			
			
			List<Cliente> listaClientes = ClienteDAO.cargarClientes();
			DefaultComboBoxModel<Object> modelo = new DefaultComboBoxModel<>();
			
			for (Cliente clie : listaClientes) {
				modelo.addElement(clie.getNombre());
			}
			
			campoClienteDesinscribir.setModel(modelo);
			
		}
		return campoClienteDesinscribir;
	
	}
	
	private void refrescarClientesInscripcion() {
		
		List<Cliente> listaClientes = ClienteDAO.cargarClientes();
		DefaultComboBoxModel<Object> modeloInscribir = new DefaultComboBoxModel<>();
		DefaultComboBoxModel<Object> modeloDesinscribir = new DefaultComboBoxModel<>();
		
		for (Cliente c : listaClientes) {
			modeloInscribir.addElement(c.getNombre());
			modeloDesinscribir.addElement(c.getNombre());
		}
		
		campoClienteInscribir.setModel(modeloInscribir);	
		campoClienteDesinscribir.setModel(modeloDesinscribir);	
		
	}
	
	private JLabel getLblClientes2() {
		if (lblClientes2 == null) {
			lblClientes2 = new JLabel("Cliente");
			lblClientes2.setFont(new Font("Candara", Font.BOLD, 12));
			lblClientes2.setBounds(20, 186, 61, 15);
		}
		return lblClientes2;
	}
	
	private JLabel getLblActividades2() {
		if (lblActividades2 == null) {
			lblActividades2 = new JLabel("Actividad");
			lblActividades2.setFont(new Font("Candara", Font.BOLD, 12));
			lblActividades2.setBounds(20, 218, 61, 15);
		}
		return lblActividades2;
	}
	
	private JComboBox getCampoActividadDesinscribir() {
		if (campoActividadDesinscribir == null) {
			campoActividadDesinscribir = new JComboBox();
			campoActividadDesinscribir.setBounds(76, 213, 121, 20);
			campoActividadDesinscribir.setBackground(new Color(255, 255, 255));
			campoActividadDesinscribir.setFont(new Font("Tahoma", Font.PLAIN, 12));
			
			List<Actividad> listaActividades = ActividadDAO.cargarActividades();
			DefaultComboBoxModel modelo = new DefaultComboBoxModel();
			
			for (Actividad a : listaActividades) {
				modelo.addElement(a.getNombreActividad());
			}
			
			campoActividadDesinscribir.setModel(modelo);
			
		}
		return campoActividadDesinscribir;
	}
	
	private void refrescarActividadesInscripcion() {
		
		List<Actividad> listaActividades = ActividadDAO.cargarActividades();
		DefaultComboBoxModel<Object> modeloInscribir = new DefaultComboBoxModel<>();
		DefaultComboBoxModel<Object> modeloDesinscribir = new DefaultComboBoxModel<>();
		
		for (Actividad a : listaActividades) {
			modeloInscribir.addElement(a.getNombreActividad());
			modeloDesinscribir.addElement(a.getNombreActividad());
		}
		
		campoActividadInscribir.setModel(modeloInscribir);	
		campoActividadDesinscribir.setModel(modeloDesinscribir);	
		
	}
	
	private JButton getBotonDesinscribir() {
		if (botonDesinscribir == null) {
			botonDesinscribir = new JButton("DESINSCRIBIR");
			botonDesinscribir.addMouseListener(new MouseAdapter() {
				
				@Override
				public void mouseEntered(MouseEvent e) {
					botonDesinscribir.setBackground(new Color(31, 113, 164));
				}

				@Override
				public void mouseExited(MouseEvent e) {
					botonDesinscribir.setBackground(new Color(51, 153, 204));
				}
				
				@Override
				public void mouseClicked(MouseEvent e) {
					
					String cliente = (String) campoClienteDesinscribir.getSelectedItem();
				    String act = (String) campoActividadDesinscribir.getSelectedItem();				    	
					
					if (cliente == null || act == null) {
						
						advertenciaError("¡Gatástrofe! Debes elegir un cliente y una actividad");
					    return;
					    
					} 
					
					String nombreCliente = cliente.toString();
					String actividad = act.toString();
					String fecha = LocalDate.now().toString();
					int idCliente = 0;
					int idActividad = 0;
					
					List<Cliente> listaClientes = ClienteDAO.cargarClientes();
					for (Cliente c : listaClientes) {
						if (nombreCliente.equalsIgnoreCase(c.getNombre().trim())) {
							idCliente = c.getId();
						}
					}
					
					List<Actividad> listaAct = ActividadDAO.cargarActividades();
					for (Actividad a : listaAct) {
						if (actividad.equalsIgnoreCase(a.getNombreActividad().trim())) {
							idActividad = a.getId();
						}
					}
					
					int capacidad = ActividadDAO.getCapacidad(idActividad);
					int inscripcionesEliminadas;
					
					Inscripcion inscrip = new Inscripcion(0,idCliente,idActividad,fecha,
							nombreCliente,actividad,capacidad);
					inscripcionesEliminadas = InscripcionDAO.eliminarInscripcion(inscrip);
					
					refrescarTablaInscripciones();
					refrescarTablaActividades();
					
					if (inscripcionesEliminadas > 0) advertenciaCorrecto("¡Éxito! Inscripción de " + nombreCliente + " en \n" 
				        	+ actividad + " eliminada correctamente");
					else advertenciaError("¡Gatástrofe! No es posible eliminar la inscripción \n de " +  nombreCliente + " en " + actividad);
					
				}				
				
			});
			
			botonDesinscribir.setMargin(new Insets(8, 8, 1, 8));
			botonDesinscribir.setForeground(Color.WHITE);
			botonDesinscribir.setFont(new Font("Candara", Font.BOLD, 12));
			botonDesinscribir.setBorder(new CompoundBorder(new LineBorder(new Color(25, 25, 112), 1, true),					new BevelBorder(BevelBorder.RAISED, null, null, null, null)));
			botonDesinscribir.setBackground(new Color(51, 153, 204));
			botonDesinscribir.setBounds(57, 261, 125, 33);
		}
		return botonDesinscribir;
	}
	
	private JSeparator getSeparador6() {
		if (separador6 == null) {
			separador6 = new JSeparator();
			separador6.setOrientation(SwingConstants.VERTICAL);
			separador6.setBounds(248, 15, 17, 307);
		}
		return separador6;
	}
	
	private JTable getTablaInscripciones() {
		
		if (tablaInscripciones == null) {
			tablaInscripciones = new JTable();
			
			tablaInscripciones.getTableHeader().setReorderingAllowed(false);
			tablaInscripciones.setBorder(new EtchedBorder(EtchedBorder.RAISED, null, null));
			List<Inscripcion> listaInscripciones = InscripcionDAO.cargarInscripciones();
			
			DefaultTableModel modelo = new DefaultTableModel(
				new Object[][] {},
				new String[] {
					"ID", "ACTIVIDAD", "NOMBRE CLIENTE", "ID CLIENTE", "FECHA INSCRIPCIÓN"
				}
			);
			
			for (Inscripcion i : listaInscripciones) {
				
				modelo.addRow(new Object[] {
					i.getIdInscripcion(),
					ActividadDAO.getActividad(i.getIdActividad()),
					ClienteDAO.getNombreCliente(i.getIdCliente()),
					i.getIdCliente(),
					i.getFecha()
				});
				
			}
			
			tablaInscripciones.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"ID", "ACTIVIDAD", "NOMBRE CLIENTE", "ID CLIENTE", "FECHA INSCRIPCI\u00D3N"
				}
			) {
				boolean[] columnEditables = new boolean[] {
					false, false, false, false, false
				};
				public boolean isCellEditable(int row, int column) {
					return columnEditables[column];
				}
			});
	        tablaInscripciones.setBounds(248, 38, 409, 294);
		}
		
		return tablaInscripciones;
	}
	
	
	public void refrescarTablaInscripciones() {
		
	    DefaultTableModel modelo = (DefaultTableModel) tablaInscripciones.getModel();
	    
	    modelo.setRowCount(0);
	    
	    List<Inscripcion> lista = InscripcionDAO.cargarInscripciones();
	    
	    for (Inscripcion i : lista) {
	        modelo.addRow(new Object[] {
	            i.getIdInscripcion(), ActividadDAO.getActividad(i.getIdActividad()), 
	            ClienteDAO.getNombreCliente(i.getIdCliente()), 
	            i.getIdCliente(), i.getFecha()
	        });
	        
	    }    
	    
	}
	
	
	private JScrollPane getScrollPaneClientes() {
		if (scrollPaneClientes == null) {
			scrollPaneClientes = new JScrollPane();
			scrollPaneClientes.setBounds(10, 143, 637, 179);
			scrollPaneClientes.setViewportView(getTablaClientes());
		}
		return scrollPaneClientes;
	}
	
	private JScrollPane getScrollPaneActividades() {
		if (scrollPaneActividades == null) {
			scrollPaneActividades = new JScrollPane();
			scrollPaneActividades.setBounds(0, 143, 657, 189);
			scrollPaneActividades.setViewportView(getTablaActividades());
		}
		return scrollPaneActividades;
	}
	
	private JScrollPane getScrollPaneInscripciones() {
		if (scrollPaneInscripciones == null) {
			scrollPaneInscripciones = new JScrollPane();
			scrollPaneInscripciones.setBounds(248, 38, 409, 294);
			scrollPaneInscripciones.setViewportView(getTablaInscripciones());
		}
		return scrollPaneInscripciones;
	}
	
	private void advertenciaError(String mensaje) {
		
		ImageIcon icono = new ImageIcon("img\\error.jpg");
        JOptionPane.showMessageDialog(VentanaGestion.this, mensaje, "Error en Michinasio", JOptionPane.ERROR_MESSAGE,icono);
        
	}
	
	private void advertenciaCorrecto(String mensaje) {
		
		ImageIcon icono = new ImageIcon("img\\ok.png");
		JOptionPane.showMessageDialog(VentanaGestion.this, mensaje, "Éxito en Michinasio", JOptionPane.INFORMATION_MESSAGE, icono);
		
	}
	
	private int advertenciaPreguntar(String mensaje) {
		
		ImageIcon ico = new ImageIcon("img\\confirmar.gif");
		int respuesta = JOptionPane.showConfirmDialog(VentanaGestion.this, mensaje, "Michinasio", 
				JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, ico);
		return respuesta;
	
	}
	
	private int advertenciaEliminar(String mensaje) {
		
		ImageIcon ico = new ImageIcon("img\\confirmar.gif");
		int respuesta = JOptionPane.showConfirmDialog(VentanaGestion.this, mensaje, 
				"Eliminar del Michinasio", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, ico);
		
		return respuesta;
	}
	
	private void advertenciaEliminadoCorrectamente(String mensaje) {
		
		ImageIcon icono = new ImageIcon("img\\ok.png");
	    JOptionPane.showMessageDialog(VentanaGestion.this, mensaje, 
	    		"Michinasio",JOptionPane.INFORMATION_MESSAGE, icono);
		
	}
	
	
	private void advertenciaNoExiste(String mensaje) {
		
		ImageIcon icono = new ImageIcon("img\\error.jpg");
	    JOptionPane.showMessageDialog(VentanaGestion.this, mensaje, 
	    		"Error en Michinasio", JOptionPane.ERROR_MESSAGE, icono);
		
	}
	
}
