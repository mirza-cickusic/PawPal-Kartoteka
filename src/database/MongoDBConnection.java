package database;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class MongoDBConnection {

    private static MongoClient mongoClient;
    private static MongoDatabase database;

    public static void connect() {
        try {
            mongoClient = MongoClients.create("mongodb://localhost:27017");
            database = mongoClient.getDatabase("PawPalDB");

            database.runCommand(new Document("ping", 1));

            System.out.println("Uspjesno povezivanje s MongoDB bazom!");

        } catch (Exception e) {
            System.out.println("Greska pri povezivanju: " + e.getMessage());
        }
    }

    public static MongoDatabase getDatabase() {
        return database;
    }
}