# PawPal – Kartoteka pasa

## Opis projekta

PawPal je desktop aplikacija razvijena u programskom jeziku Java, namijenjena vođenju evidencije pasa u skloništu. Aplikacija omogućava unos, pregled, izmjenu i brisanje podataka o psima, kao i evidentiranje njihovog udomljavanja.

Za pohranu podataka koristi se MongoDB baza podataka, dok je grafičko korisničko sučelje izrađeno pomoću Java Swing biblioteke.

## Korištene tehnologije

- Java JDK 11
- Java Swing – grafičko korisničko sučelje
- MongoDB Community Server 6.0.29
- MongoDB Java Sync Driver 4.11.3
- IntelliJ IDEA

## Arhitektura projekta

Projekt je organizovan kroz nekoliko paketa:

- `database` – povezivanje s MongoDB bazom podataka.
- `gui` – grafičko korisničko sučelje aplikacije.
- `model` – klasa `Dog`, koja predstavlja podatke o jednom psu.
- `services` – klasa `DogService`, koja sadrži operacije nad podacima.

Glavna klasa `Main.java` pokreće aplikaciju i inicijalizira potrebne komponente.

## Funkcionalnosti

Aplikacija omogućava:

1. Prikaz svih pasa u tabeli.
2. Dodavanje novog psa.
3. Izmjenu podataka o odabranom psu.
4. Brisanje kartona uz potvrdu korisnika.
5. Evidentiranje udomljavanja promjenom statusa psa na „Udomljen“.
6. Osvježavanje prikaza podataka.
7. Prikaz statistike o ukupnom broju pasa, udomljenim psima i psima na liječenju.
8. Izvoz podataka i statističkog pregleda u TXT datoteku.
9. Evidentiranje aktivnosti aplikacije u datoteci `aktivnosti.txt`.

Svaki pas se u MongoDB bazi pohranjuje kao poseban dokument. MongoDB identifikator koristi se interno za pronalaženje i izmjenu zapisa, ali se ne prikazuje korisniku u tabeli.

## Podaci o psu

Svaki zapis sadrži sljedeće podatke:

- Ime psa
- Dob
- Pasminu
- Status
- Veličinu

Mogući statusi psa su:

- U skloništu
- Udomljen
- Na liječenju

Moguće veličine su:

- Mali
- Srednji
- Veliki

## MongoDB baza podataka

Naziv baze podataka: `PawPalDB`

Naziv kolekcije: `dogs`

Prilikom prvog pokretanja aplikacija provjerava da li kolekcija sadrži podatke. Ako je kolekcija prazna, automatski se dodaju četiri početna zapisa.

Početni podaci:

- Rex – 3 godine – Mješanac
- Luna – 2 godine – Labrador
- Boris – 7 godina – Mješanac
- Zara – 1 godina – Husky

Početni podaci se ne dodaju ponovo ako kolekcija već sadrži zapise.

## Evidencija aktivnosti

Aplikacija vodi evidenciju važnih operacija nad podacima. Aktivnosti se zapisuju u datoteku `logs/aktivnosti.txt` zajedno s datumom i vremenom izvršavanja.

## Pokretanje aplikacije

Za pokretanje aplikacije potrebno je:

1. Instalirati JDK 11.
2. Instalirati i pokrenuti MongoDB Community Server.
3. Osigurati lokalnu MongoDB konekciju na adresi `mongodb://localhost:27017`.
4. Otvoriti projekat u IntelliJ IDEA.
5. Dodati MongoDB Java Driver biblioteke iz direktorija `lib`.
6. Pokrenuti glavnu klasu `Main.java`.



Student: Mirza Čičkušić
Broj indeksa: 0-430/26

IPI Akademija Tuzla

Predmet: Programiranje u Javi

Akademska godina: 2026/2027
