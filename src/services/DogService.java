// Određujemo da ova klasa pripada paketu service.
package service;

// Uvozimo klasu koja omogućava rad sa MongoDB kolekcijom.
import com.mongodb.client.MongoCollection;

// Uvozimo klasu koja omogućava pristup MongoDB bazi.
import com.mongodb.client.MongoDatabase;

// Uvozimo klasu koja upravlja povezivanjem sa MongoDB bazom.
import database.MongoDBConnection;

// Uvozimo klasu Dog koja predstavlja jednog psa.
import model.Dog;

// Uvozimo Document koji koristimo za čuvanje podataka u MongoDB bazi.
import org.bson.Document;

// Uvozimo ObjectId koji koristimo za pronalaženje psa prema njegovom ID-u.
import org.bson.types.ObjectId;

// Uvozimo ArrayList za kreiranje liste pasa.
import java.util.ArrayList;

// Uvozimo Arrays za jednostavno kreiranje liste početnih podataka.
import java.util.Arrays;

// Uvozimo List za rad sa listama pasa.
import java.util.List;

// Uvozimo IOException za obradu grešaka prilikom rada sa datotekama.
import java.io.IOException;

// Uvozimo StandardCharsets kako bismo odredili način zapisivanja teksta.
import java.nio.charset.StandardCharsets;

// Uvozimo Files za kreiranje i zapisivanje datoteka.
import java.nio.file.Files;

// Uvozimo Path za rad sa putanjama do datoteka i foldera.
import java.nio.file.Path;

// Uvozimo Paths za kreiranje putanja do foldera i datoteka.
import java.nio.file.Paths;

// Uvozimo StandardOpenOption za određivanje načina otvaranja datoteke.
import java.nio.file.StandardOpenOption;

// Uvozimo LocalDateTime za uzimanje trenutnog datuma i vremena.
import java.time.LocalDateTime;

// Uvozimo DateTimeFormatter za određivanje formata datuma i vremena.
import java.time.format.DateTimeFormatter;

// Kreiramo klasu koja sadrži metode za upravljanje podacima o psima.
public class DogService {

    // Čuvamo vezu sa kolekcijom pasa u MongoDB bazi.
    private final MongoCollection<Document> collection;

    // Konstruktor koji se izvršava kada kreiramo DogService objekat.
    public DogService() {

        // Uzimamo povezanu MongoDB bazu podataka.
        MongoDatabase database = MongoDBConnection.getDatabase();

        // Povezujemo se sa kolekcijom koja se zove dogs.
        collection = database.getCollection("dogs");
    }

    // Metoda koja zapisuje aktivnosti korisnika u log datoteku.
    private void logActivity(String activity) {

        // Pokrećemo dio koda u kojem može doći do greške pri radu sa datotekama.
        try {

            // Određujemo folder u kojem ćemo čuvati log datoteku.
            Path logFolder = Paths.get("logs");

            // Kreiramo folder ako već ne postoji.
            Files.createDirectories(logFolder);

            // Određujemo naziv log datoteke unutar foldera.
            Path logFile = logFolder.resolve("aktivnosti.txt");

            // Uzimamo trenutni datum i vrijeme i određujemo njihov prikaz.
            String dateTime = LocalDateTime.now().format(

                    // Postavljamo format datuma i vremena.
                    DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm:ss")
            );

            // Spajamo datum, vrijeme i opis aktivnosti u jedan tekst.
            String logEntry = dateTime + " - " + activity
                    + System.lineSeparator();

            // Zapisujemo aktivnost u log datoteku.
            Files.write(

                    // Određujemo datoteku u koju zapisujemo podatke.
                    logFile,

                    // Pretvaramo tekst u niz bajtova koristeći UTF-8.
                    logEntry.getBytes(StandardCharsets.UTF_8),

                    // Kreiramo datoteku ako još ne postoji.
                    StandardOpenOption.CREATE,

                    // Dodajemo novi zapis na kraj datoteke bez brisanja starih zapisa.
                    StandardOpenOption.APPEND
            );

        // Ako dođe do greške prilikom zapisivanja, izvršava se ovaj dio.
        } catch (IOException e) {

            // Ispisujemo poruku o grešci u konzoli.
            System.out.println("Greska pri zapisivanju aktivnosti: "
                    + e.getMessage());
        }
    }

    // Metoda koja dodaje početne pse u bazu podataka.
    public void insertInitialDogs() {

        // Provjeravamo da li je kolekcija pasa prazna.
        if (collection.countDocuments() == 0) {

            // Kreiramo listu početnih pasa sa njihovim podacima.
            List<Document> initialDogs = Arrays.asList(

                    // Kreiramo prvi zapis za psa Rex.
                    new Document("name", "Rex")

                            // Dodajemo njegove godine.
                            .append("age", 3)

                            // Dodajemo njegovu rasu.
                            .append("breed", "Mješanac")

                            // Dodajemo njegov trenutni status.
                            .append("status", "U skloništu")

                            // Dodajemo njegovu veličinu.
                            .append("size", "Srednji"),

                    // Kreiramo drugi zapis za psa Luna.
                    new Document("name", "Luna")

                            // Dodajemo njene godine.
                            .append("age", 2)

                            // Dodajemo njenu rasu.
                            .append("breed", "Labrador")

                            // Dodajemo njen trenutni status.
                            .append("status", "Na liječenju")

                            // Dodajemo njenu veličinu.
                            .append("size", "Veliki"),

                    // Kreiramo treći zapis za psa Boris.
                    new Document("name", "Boris")

                            // Dodajemo njegove godine.
                            .append("age", 7)

                            // Dodajemo njegovu rasu.
                            .append("breed", "Mješanac")

                            // Dodajemo njegov trenutni status.
                            .append("status", "Udomljen")

                            // Dodajemo njegovu veličinu.
                            .append("size", "Mali"),

                    // Kreiramo četvrti zapis za psa Zara.
                    new Document("name", "Zara")

                            // Dodajemo njene godine.
                            .append("age", 1)

                            // Dodajemo njenu rasu.
                            .append("breed", "Husky")

                            // Dodajemo njen trenutni status.
                            .append("status", "U skloništu")

                            // Dodajemo njenu veličinu.
                            .append("size", "Mali")
            );

            // Ubacujemo sve početne pse u MongoDB kolekciju.
            collection.insertMany(initialDogs);

            // Ispisujemo poruku da su početni psi uspješno dodani.
            System.out.println("Pocetni psi su uspjesno dodani!");
        }
    }

    // Metoda koja vraća listu svih pasa iz baze podataka.
    public List<Dog> getAllDogs() {

        // Kreiramo praznu listu u koju ćemo smjestiti pse.
        List<Dog> dogs = new ArrayList<>();

        // Prolazimo kroz sve dokumente koji se nalaze u kolekciji.
        for (Document document : collection.find()) {

            // Uzimamo podatke iz dokumenta i kreiramo objekat psa.
            Dog dog = new Dog(

                    // Uzimamo ID psa iz MongoDB baze i pretvaramo ga u tekst.
                    document.getObjectId("_id").toString(),

                    // Uzimamo ime psa iz baze.
                    document.getString("name"),

                    // Uzimamo godine psa, a ako vrijednost ne postoji, koristimo nulu.
                    document.getInteger("age", 0),

                    // Uzimamo rasu psa iz baze.
                    document.getString("breed"),

                    // Uzimamo status psa iz baze.
                    document.getString("status"),

                    // Uzimamo veličinu psa iz baze.
                    document.getString("size")
            );

            // Dodajemo kreiranog psa u listu.
            dogs.add(dog);
        }

        // Vraćamo listu svih pasa.
        return dogs;
    }

    // Metoda koja dodaje novog psa u bazu podataka.
    public void addDog(Dog dog) {

        // Kreiramo novi dokument i dodajemo ime psa.
        Document document = new Document("name", dog.getName())

                // Dodajemo godine psa.
                .append("age", dog.getAge())

                // Dodajemo rasu psa.
                .append("breed", dog.getBreed())

                // Dodajemo status psa.
                .append("status", dog.getStatus())

                // Dodajemo veličinu psa.
                .append("size", dog.getSize());

        // Ubacujemo novi dokument u MongoDB kolekciju.
        collection.insertOne(document);

        // Zapisujemo u log datoteku da je pas dodan.
        logActivity("Dodan pas: " + dog.getName());
    }

    // Metoda koja mijenja podatke o postojećem psu.
    public void updateDog(Dog dog) {

        // Kreiramo dokument sa novim podacima o psu.
        Document updatedData = new Document("name", dog.getName())

                // Dodajemo izmijenjene godine psa.
                .append("age", dog.getAge())

                // Dodajemo izmijenjenu rasu psa.
                .append("breed", dog.getBreed())

                // Dodajemo izmijenjeni status psa.
                .append("status", dog.getStatus())

                // Dodajemo izmijenjenu veličinu psa.
                .append("size", dog.getSize());

        // Ažuriramo podatke o psu u MongoDB bazi.
        collection.updateOne(

                // Pronalazimo psa prema njegovom ID-u.
                new Document("_id", new ObjectId(dog.getId())),

                // Mijenjamo podatke koristeći nove vrijednosti iz dokumenta.
                new Document("$set", updatedData)
        );

        // Zapisujemo u log datoteku da su podaci o psu ažurirani.
        logActivity("Azuriran pas: " + dog.getName()
                + " (ID: " + dog.getId() + ")");
    }

    // Metoda koja briše psa iz baze podataka koristeći njegov ID.
    public void deleteDog(String id) {

        // Pronalazimo psa prema ID-u i brišemo njegov dokument iz kolekcije.
        collection.deleteOne(

                // Pretvaramo tekstualni ID u MongoDB ObjectId.
                new Document("_id", new ObjectId(id))
        );

        // Zapisujemo u log datoteku da je karton psa obrisan.
        logActivity("Obrisan karton psa (ID: " + id + ")");
    }

    // Metoda koja mijenja status psa u Udomljen.
    public void adoptDog(String id) {

        // Pronalazimo psa prema njegovom ID-u i mijenjamo njegov status.
        collection.updateOne(

                // Određujemo kojeg psa želimo pronaći.
                new Document("_id", new ObjectId(id)),

                // Postavljamo novi status psa na Udomljen.
                new Document("$set",
                        new Document("status", "Udomljen"))
        );

        // Zapisujemo u log datoteku da je pas udomljen.
        logActivity("Udomljen pas (ID: " + id + ")");
    }
}
