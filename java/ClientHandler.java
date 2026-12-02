package Zad_3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler extends Thread {
    private Socket socket;
    private SharedCounter counter;

    public ClientHandler(Socket socket, SharedCounter counter) {
        this.socket = socket;
        this.counter = counter;
    }

    @Override
    public void run() {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Socket s = socket
        ) {
            String line;
            while ((line = in.readLine()) != null) {
                if ("CLICK".equals(line)) {
                    out.println("Total: " + counter.increase());
                } else if ("QUIT".equals(line)) {
                    break;
                } else {
                    out.println("Unknown command");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
