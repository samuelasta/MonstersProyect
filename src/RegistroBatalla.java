import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class RegistroBatalla {

    private BufferedWriter writer;

    public RegistroBatalla() {
        try {
            writer = new BufferedWriter(new FileWriter("registro.txt", true));
        } catch (IOException e) {
            System.err.println("Error al crear registro: " + e.getMessage());
        }
    }

    public void escribir(String mensaje) {
        try {
            if (writer != null) {
                writer.write(mensaje);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al escribir: " + e.getMessage());
        }
    }

    public void cerrar() {
        try {
            if (writer != null) {
                writer.close();
            }
        } catch (IOException e) {
            System.err.println("Error al cerrar: " + e.getMessage());
        }
    }
}
