# MVC-mönster i Java

Ett enkelt Java-program som demonstrerar MVC-mönstret (Model–View–Controller) med elevinformation.

## Struktur

- `Student.java` – **Model**: lagrar elevens namn och rollnummer.
- `StudentView.java` – **View**: skriver ut elevens information i konsolen.
- `StudentController.java` – **Controller**: hämtar och ändrar modellens data samt uppdaterar vyn.
- `MVCPatternDemo.java` – skapar modell, vy och controller och demonstrerar programmets flöde.
- `Main.java` – alternativ startpunkt som kör `MVCPatternDemo`.

Metoden `retrieveStudentFromDatabase()` i `MVCPatternDemo` simulerar hämtning av elevdata. Programmet använder ingen riktig databas.

## Krav

- Java Development Kit (JDK)

## Kompilera och kör

Kör kommandona från projektets rotmapp:

```bash
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

Du kan också starta klassen `MVCPatternDemo` direkt:

```bash
java -cp out MVCPatternDemo
```

Programmet skriver först ut elevens ursprungliga uppgifter (`Robert`, `10`), ändrar dem via controllern och skriver sedan ut de uppdaterade uppgifterna (`John`, `A102`). Till sist visas värdena som hämtats med controllerns getter-metoder.
