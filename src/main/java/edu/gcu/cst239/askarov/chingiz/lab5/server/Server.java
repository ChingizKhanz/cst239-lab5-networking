package edu.gcu.cst239.askarov.chingiz.lab5.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import edu.gcu.cst239.askarov.chingiz.lab5.service.DataService;
import edu.gcu.cst239.askarov.chingiz.lab5.service.ParserService;

public class Server {
    private final ParserService parserService;

    public Server(ParserService parserService) {
        this.parserService = parserService;
    }

    public void start(int port) {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server listening on port " + port);
            while (true) {
                Socket clientSocket = serverSocket.accept();
                Runnable worker = new ServerWorker(clientSocket, parserService);
                new Thread(worker).start();
            }
        } catch (IOException ex) {
            System.err.println("Server stopped: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        DataService dataService = DataService.createWithSampleData();
        ParserService parserService = new ParserService(dataService);
        new Server(parserService).start(5050);
    }
}