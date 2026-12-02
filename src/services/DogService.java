
package service;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import database.MongoDBConnection;
import model.Dog;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DogService {

    private final MongoCollection<Document> collection;

    public DogService() {
        MongoDatabase database = MongoDBConnection.getDatabase();
        collection = database.getCollection("dogs");
    }

    // Zapisivanje aktivnosti u log datoteku
    private void logActivity(String activity) {

        try {
            Path logFolder = Paths.get("logs");
            Files.createDirectories(logFolder);

            Path logFile = logFolder.resolve("aktivnosti.txt");

            String dateTime = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm:ss")
            );

            String logEntry = dateTime + " - " + activity
                    + System.lineSeparator();

            Files.write(
                    logFile,
                    logEntry.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

        } catch (IOException e) {
            System.out.println("Greska pri zapisivanju aktivnosti: "
                    + e.getMessage());
        }
    }

    public void insertInitialDogs() {

        if (collection.countDocuments() == 0) {

            List<Document> initialDogs = Arrays.asList(

                    new Document("name", "Rex")
                            .append("age", 3)
                            .append("breed", "Mješanac")
                            .append("status", "U skloništu")
                            .append("size", "Srednji"),

                    new Document("name", "Luna")
                            .append("age", 2)
                            .append("breed", "Labrador")
                            .append("status", "Na liječenju")
                            .append("size", "Veliki"),

                    new Document("name", "Boris")
                            .append("age", 7)
                            .append("breed", "Mješanac")
                            .append("status", "Udomljen")
                            .append("size", "Mali"),

                    new Document("name", "Zara")
                            .append("age", 1)
                            .append("breed", "Husky")
                            .append("status", "U skloništu")
                            .append("size", "Mali")
            );

            collection.insertMany(initialDogs);

            System.out.println("Pocetni psi su uspjesno dodani!");
        }
    }

    public List<Dog> getAllDogs() {

        List<Dog> dogs = new ArrayList<>();

        for (Document document : collection.find()) {

            Dog dog = new Dog(
                    document.getObjectId("_id").toString(),
                    document.getString("name"),
                    document.getInteger("age", 0),
                    document.getString("breed"),
                    document.getString("status"),
                    document.getString("size")
            );

            dogs.add(dog);
        }

        return dogs;
    }

    public void addDog(Dog dog) {

        Document document = new Document("name", dog.getName())
                .append("age", dog.getAge())
                .append("breed", dog.getBreed())
                .append("status", dog.getStatus())
                .append("size", dog.getSize());

        collection.insertOne(document);

        logActivity("Dodan pas: " + dog.getName());
    }

    public void updateDog(Dog dog) {

        Document updatedData = new Document("name", dog.getName())
                .append("age", dog.getAge())
                .append("breed", dog.getBreed())
                .append("status", dog.getStatus())
                .append("size", dog.getSize());

        collection.updateOne(
                new Document("_id", new ObjectId(dog.getId())),
                new Document("$set", updatedData)
        );

        logActivity("Azuriran pas: " + dog.getName()
                + " (ID: " + dog.getId() + ")");
    }

    public void deleteDog(String id) {

        collection.deleteOne(
                new Document("_id", new ObjectId(id))
        );

        logActivity("Obrisan karton psa (ID: " + id + ")");
    }

    public void adoptDog(String id) {

        collection.updateOne(
                new Document("_id", new ObjectId(id)),
                new Document("$set",
                        new Document("status", "Udomljen"))
        );

        logActivity("Udomljen pas (ID: " + id + ")");
    }
}
