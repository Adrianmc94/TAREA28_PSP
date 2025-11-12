import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {

        InetSocketAddress dir = new InetSocketAddress("localhost", 6666);

        try (
                ServerSocket servidor = new ServerSocket();
        ) {
            servidor.bind(dir);
            System.out.println("Servidor esperando conexiones en puerto 6666...");

            // Bucle principal
            while (true) {
                // Acepta la conexión
                Socket socketCliente = servidor.accept();

                // Crea e inicia un nuevo hilo para ese cliente
                ManejadorCliente hiloCliente = new ManejadorCliente(socketCliente);
                hiloCliente.start();
            }

        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        }
    }
}