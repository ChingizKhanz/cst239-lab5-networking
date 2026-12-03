package edu.gcu.cst239.askarov.chingiz.lab5.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import edu.gcu.cst239.askarov.chingiz.lab5.service.ParserService;

public class ServerWorker implements Runnable {
    private final Socket clientSocket;
    private final ParserService parserService;

    public ServerWorker(Socket clientSocket, ParserService parserService) {
        this.clientSocket = clientSocket;
        this.parserService = parserService;
    }

    @Override
    public void run() {
        System.out.println("Client connected: " + clientSocket.getRemoteSocketAddress());
        try (Socket socket = clientSocket;
                BufferedReader input = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter output = new PrintWriter(socket.getOutputStream(), true)) {
            handleClient(input, output);
        } catch (IOException ex) {
            System.err.println("Client session failed: " + ex.getMessage());
        }
        System.out.println("Client disconnected");
    }

    private void handleClient(BufferedReader input, PrintWriter output) throws IOException {
        String message;
        while ((message = input.readLine()) != null) {
            System.out.println(Thread.currentThread().getName() + " received: " + message);
            if (message.equals(".")) {
                output.println("Goodbye");
                break;
            }
            output.println(parserService.processMessage(message));
        }
    }
}