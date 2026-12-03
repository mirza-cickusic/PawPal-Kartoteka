// Uvozimo klasu koja služi za povezivanje sa MongoDB bazom podataka.
import database.MongoDBConnection;

// Uvozimo glavni prozor aplikacije.
import gui.MainFrame;

// Uvozimo klasu koja sadrži metode za rad sa podacima o psima.
import service.DogService;

// Uvozimo SwingUtilities za pravilno pokretanje grafičkog interfejsa.
import javax.swing.SwingUtilities;

// Kreiramo glavnu klasu aplikacije.
public class Main {

    // Glavna metoda od koje počinje izvršavanje programa.
    public static void main(String[] args) {

        // Ispisujemo poruku u konzoli kada se aplikacija pokrene.
        System.out.println("PawPal Kartoteka - aplikacija pokrenuta!");

        // Povezujemo aplikaciju sa MongoDB bazom podataka.
        MongoDBConnection.connect();

        // Kreiramo objekat koji omogućava rad sa podacima o psima.
        DogService dogService = new DogService();

        // Ubacujemo početne podatke o psima u bazu podataka.
        dogService.insertInitialDogs();

        // Pokrećemo grafički interfejs aplikacije.
        SwingUtilities.invokeLater(() -> {

            // Kreiramo i pokrećemo glavni prozor aplikacije.
            new MainFrame();
        });
    }
}
