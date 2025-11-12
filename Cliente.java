import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;

public class Cliente {

    public static void main(String[] args) {
        InetSocketAddress dir = new InetSocketAddress("localhost", 6666);

        try (
                Socket socket = new Socket();
        ) {
            socket.connect(dir);
            System.out.println("Conectado al servidor en puerto 6666.");

            PrintWriter escritorServidor = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader lectorServidor = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedReader lectorTeclado = new BufferedReader(new InputStreamReader(System.in));

            String lineaTeclado;
            String respuestaServidor;

            while (true) {
                System.out.print("Tú: ");
                lineaTeclado = lectorTeclado.readLine();

                if (lineaTeclado == null) {
                    break;
                }

                escritorServidor.println(lineaTeclado);

                if (lineaTeclado.equalsIgnoreCase("adios")) {
                    break;
                }

                respuestaServidor = lectorServidor.readLine();
                if (respuestaServidor != null) {
                    System.out.println(respuestaServidor);
                } else {
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println("Error en el cliente: " + e.getMessage());
        }
        System.out.println("Cliente terminado.");
    }
}
