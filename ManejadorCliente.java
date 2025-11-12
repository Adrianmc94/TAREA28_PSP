import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ManejadorCliente extends Thread {
    private Socket socketCliente;

    public ManejadorCliente(Socket socket) {
        this.socketCliente = socket;
    }

    @Override
    public void run() {
        try (
                // try-with-resources para asegurar el cierre de streams
                PrintWriter escritorCliente = new PrintWriter(socketCliente.getOutputStream(), true);
                BufferedReader lectorCliente = new BufferedReader(new InputStreamReader(socketCliente.getInputStream()));
        ) {
            String lineaCliente;

            while (true) {
                lineaCliente = lectorCliente.readLine();

                if (lineaCliente == null || lineaCliente.equalsIgnoreCase("adios")) {
                    break;
                }

                System.out.println("Cliente dice: " + lineaCliente);

                String respuestaEco = "ECO: " + lineaCliente;
                escritorCliente.println(respuestaEco);
            }

        } catch (IOException e) {
        } finally {
            try {
                if (socketCliente != null && !socketCliente.isClosed()) {
                    socketCliente.close();
                    System.out.println("Conexión con cliente cerrada.");
                }
            } catch (IOException e) {
            }
        }
    }
}
