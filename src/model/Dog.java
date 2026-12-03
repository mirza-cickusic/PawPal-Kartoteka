package model; // Ovaj paket sadrži klasu koja predstavlja psa.

public class Dog { // Klasa Dog predstavlja jednog psa u aplikaciji.

    private String id; // Čuva jedinstveni ID psa iz MongoDB baze.
    private String name; // Čuva ime psa.
    private int age; // Čuva starost psa.
    private String breed; // Čuva pasminu psa.
    private String status; // Čuva trenutni status psa.
    private String size; // Čuva veličinu psa.

    // Konstruktor prima podatke o psu prilikom kreiranja objekta.
    public Dog(String id, String name, int age, String breed,
               String status, String size) {
        this.id = id; // Dodjeljuje ID objekta primljenoj vrijednosti.
        this.name = name; // Dodjeljuje ime psa.
        this.age = age; // Dodjeljuje starost psa.
        this.breed = breed; // Dodjeljuje pasminu psa.
        this.status = status; // Dodjeljuje status psa.
        this.size = size; // Dodjeljuje veličinu psa.
    }

    // Metoda vraća ID psa.
    public String getId() {
        return id; // Vraća vrijednost ID-a.
    }

    // Metoda vraća ime psa.
    public String getName() {
        return name; // Vraća ime psa.
    }

    // Metoda vraća starost psa.
    public int getAge() {
        return age; // Vraća starost psa.
    }

    // Metoda vraća pasminu psa.
    public String getBreed() {
        return breed; // Vraća pasminu psa.
    }

    // Metoda vraća trenutni status psa.
    public String getStatus() {
        return status; // Vraća status psa.
    }

    // Metoda vraća veličinu psa.
    public String getSize() {
        return size; // Vraća veličinu psa.
    }
}
