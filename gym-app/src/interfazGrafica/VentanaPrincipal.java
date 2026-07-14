package interfazGrafica;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;

import almacenarBBDD.ActividadDAO;
import almacenarBBDD.ClienteDAO;
import almacenarBBDD.InscripcionDAO;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.Toolkit;
import javax.swing.ImageIcon;

public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton botonSalir;
	private JButton botonEntrar;
	private JLabel gifGatoSalir;
	private JLabel informacionGimnasio;
	private JLabel titulo;
	private JLabel imagenEntrar;
	private JLabel imagenSalir;

	public VentanaPrincipal() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("img\\favicon.png"));
		setTitle("Michinasio");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 476, 384);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.add(getBotonSalir());
		contentPane.add(getBotonEntrar());
		contentPane.add(getImagenSalir());
		contentPane.add(getImagenEntrar());
		contentPane.add(getGifGatoSalir());
		contentPane.add(getInformacionGimnasio());
		contentPane.add(getTitulo());

	}
	
	private JButton getBotonSalir() {
		if (botonSalir == null) {
			botonSalir = new JButton("SALIR");
			botonSalir.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseEntered(MouseEvent e) {
					botonSalir.setBackground(new Color(31, 113, 164));
				}

				@Override
				public void mouseExited(MouseEvent e) {
					botonSalir.setBackground(new Color(51, 153, 204));
				}
				@Override
				public void mouseClicked(MouseEvent e) {
					System.exit(0);
				}
			});
			botonSalir.setForeground(new Color(255, 255, 255));
			botonSalir.setBorder(new CompoundBorder(new LineBorder(new Color(25, 25, 112), 1, true), 
					new BevelBorder(BevelBorder.RAISED, null, null, null, null)));
			botonSalir.setFont(new Font("Candara", Font.BOLD, 15));
			botonSalir.setBackground(new Color(51, 153, 204));
			botonSalir.setBounds(242, 268, 204, 48);
		}
		return botonSalir;
	}
	
	private JButton getBotonEntrar() {
		if (botonEntrar == null) {
			botonEntrar = new JButton("GESTIONAR GIMNASIO");
			botonEntrar.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseEntered(MouseEvent e) {
					botonEntrar.setBackground(new Color(31, 113, 164));
				}

				@Override
				public void mouseExited(MouseEvent e) {
					botonEntrar.setBackground(new Color(51, 153, 204));
				}
				
				@Override
				public void mouseClicked(MouseEvent e) {
					dispose();
					
					VentanaGestion ventana2 = new VentanaGestion();
					ventana2.setVisible(true);
				}
			});
			botonEntrar.setForeground(Color.WHITE);
			botonEntrar.setFont(new Font("Candara", Font.BOLD, 15));
			botonEntrar.setBorder(new CompoundBorder(new LineBorder(new Color(25, 25, 112), 1, true), 
					new BevelBorder(BevelBorder.RAISED, null, null, null, null)));
			botonEntrar.setBackground(new Color(51, 153, 204));
			botonEntrar.setBounds(18, 267, 204, 48);
		}
		return botonEntrar;
	}
	
	private JLabel getGifGatoSalir() {
		if (gifGatoSalir == null) {
			gifGatoSalir = new JLabel("");
			gifGatoSalir.setBounds(242, 91, 204, 222);
		}
		return gifGatoSalir;
	}
	
	private JLabel getInformacionGimnasio() {
		if (informacionGimnasio == null) {
			ClienteDAO cliente = new ClienteDAO();
			ActividadDAO actividad = new ActividadDAO();
			InscripcionDAO inscripcion = new InscripcionDAO();
			
			informacionGimnasio = new JLabel(cliente.getTotalClientes() + " clientes | " 
					+ actividad.getTotalActividades() + " actividades | " + inscripcion.getTotalInscripciones() + " inscripciones");
			informacionGimnasio.setHorizontalAlignment(SwingConstants.CENTER);
			
			informacionGimnasio.setFont(new Font("Consolas", Font.ITALIC, 15));
			informacionGimnasio.setBounds(18, 45, 428, 48);
		}
		return informacionGimnasio;
	}
	
	private JLabel getTitulo() {
		if (titulo == null) {
			titulo = new JLabel("MICHINASIO TIENE REGISTRADOS");
			titulo.setHorizontalAlignment(SwingConstants.CENTER);
			titulo.setFont(new Font("Consolas", Font.BOLD, 18));
			titulo.setBounds(18, 26, 428, 22);
		}
		return titulo;
	}
	private JLabel getImagenEntrar() {
		if (imagenEntrar == null) {
			imagenEntrar = new JLabel("");
			imagenEntrar.setIcon(new ImageIcon("img\\entrar.gif"));
			imagenEntrar.setBounds(18, 103, 204, 175);
		}
		return imagenEntrar;
	}
	private JLabel getImagenSalir() {
		if (imagenSalir == null) {
			imagenSalir = new JLabel("");
			imagenSalir.setIcon(new ImageIcon("img\\salir.gif"));
			imagenSalir.setBounds(242, 103, 204, 173);
		}
		return imagenSalir;
	}
}
