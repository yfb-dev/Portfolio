package almacenarBBDD;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;

public class AlmacenarFichero {

	private static Path directorio = Path.of("data");
	private static Path archivo = Path.of("data/debug.log");
	
	public static void guardarErroresFichero(String mensaje) {
		
		try {
			
			if(!Files.exists(directorio)) Files.createDirectory(directorio);
			if(!Files.exists(archivo)) Files.createFile(archivo);
			
			mensaje = LocalDate.now() + " - " + mensaje + "\n";
			Files.writeString(archivo, mensaje, StandardOpenOption.APPEND);
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
}
