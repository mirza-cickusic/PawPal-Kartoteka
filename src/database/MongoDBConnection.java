// Određujemo da ova klasa pripada paketu database.
package database;

// Uvozimo MongoClient koji omogućava povezivanje sa MongoDB bazom.
import com.mongodb.client.MongoClient;

// Uvozimo MongoClients pomoću kojeg kreiramo vezu sa bazom.
import com.mongodb.client.MongoClients;

// Uvozimo MongoDatabase za pristup odabranoj bazi podataka.
import com.mongodb.client.MongoDatabase;

// Uvozimo Document za slanje komandi MongoDB bazi.
import org.bson.Document;

// Kreiramo klasu koja je zadužena za povezivanje sa MongoDB bazom.
public class MongoDBConnection {

    // Kreiramo zajedničku varijablu u kojoj čuvamo vezu sa MongoDB serverom.
    private static MongoClient mongoClient;

    // Kreiramo zajedničku varijablu u kojoj čuvamo odabranu bazu podataka.
    private static MongoDatabase database;

    // Metoda koja uspostavlja vezu sa MongoDB bazom.
    public static void connect() {

        // Pokrećemo dio koda u kojem može doći do greške prilikom povezivanja.
        try {

            // Povezujemo se sa MongoDB serverom koji radi na lokalnom računaru.
            mongoClient = MongoClients.create("mongodb://localhost:27017");

            // Biramo bazu podataka koja se zove PawPalDB.
            database = mongoClient.getDatabase("PawPalDB");

            // Šaljemo ping komandu kako bismo provjerili da li veza sa bazom radi.
            database.runCommand(new Document("ping", 1));

            // Ispisujemo poruku da je povezivanje uspješno.
            System.out.println("Uspjesno povezivanje s MongoDB bazom!");

        // Ako dođe do greške prilikom povezivanja, izvršava se ovaj dio.
        } catch (Exception e) {

            // Ispisujemo poruku sa informacijama o nastaloj grešci.
            System.out.println("Greska pri povezivanju: " + e.getMessage());
        }
    }

    // Metoda koja vraća odabranu bazu podataka kako bi je druge klase mogle koristiti.
    public static MongoDatabase getDatabase() {

        // Vraćamo vezu sa bazom podataka.
        return database;
    }
}
