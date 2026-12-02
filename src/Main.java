import database.MongoDBConnection;
import gui.MainFrame;
import service.DogService;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        System.out.println("PawPal Kartoteka - aplikacija pokrenuta!");

        MongoDBConnection.connect();

        DogService dogService = new DogService();
        dogService.insertInitialDogs();

        SwingUtilities.invokeLater(() -> {
            new MainFrame();
        });
    }
}