# README – Exception-workshop (Java)

## formål

Dette lille program er lavet som en **undervisningsøvelse i exception handling i Java**.  
Det viser, hvordan fejl kan **opstå, kastes og håndteres** gennem flere lag i et program – ligesom i et rigtigt system med GUI, service og datalag.

Programmet er opbygget **objektorienteret** og følger en **klassisk 3-lags arkitektur**, hvor vi kan se, hvordan `try`, `catch`, `throw` og `throws` spiller sammen på tværs af lagene.

---

## 1. arkitekturen – de tre lag

Programmet er opdelt i tre logiske lag, som hver har sit ansvar:

### 1. GUI-laget (præsentation)
- Klasser: `MiniApp` og `ConsoleUI`
- Viser menuen og modtager brugerinput.
- Indeholder de fleste `try/catch`-blokke, så fejl håndteres tæt på brugeren.
- Kalder metoder på service-laget.

### 2. Service-/manager-laget (forretningslogik)
- Klasse: `MiniService`
- Binder GUI og logik sammen.
- Har **ingen brugerinput**, men tager imod data fra GUI.
- Bruger `throws` i metodesignaturer for at sende fejl videre til GUI.
- Kan også selv bruge `throw` til at kaste exceptions, når noget ikke giver mening (fx negativt tal).

### 3. Logik- og datalag
- Klasser: `MathLogic`, `AgeValidator`, `TextRepository`
- Indeholder selve reglerne og adgangen til data.
- Her opstår flere exceptions, fx:
    - `ArithmeticException` (division med 0)
    - `InvalidAgeException` (egen exception, når alder ikke er gyldig)
    - `IOException` (når en fil ikke kan åbnes)
- Disse exceptions bliver sendt (boblet) op til service-laget via `throws`.

---

## 2. sådan fungerer programmet

Når du kører programmet (`java MiniApp`), får du en menu:

```
=== mini exception-menu ===
1) division (try/catch)
2) parse ikke-negativt heltal (flere catch, rækkefølge)
3) læs første linje fra fil (IOException bobler op)
4) valider alder (custom checked exception)
0) afslut
```

### valg 1 – division
- Brugeren taster tæller og nævner.
- Hvis nævner = 0, sker en **`ArithmeticException`**.
- GUI-laget fanger den med `catch (ArithmeticException e)` og viser en venlig fejl.

### valg 2 – parse ikke-negativt heltal
- Brugeren taster tekst.
- I service-laget kaldes `Integer.parseInt(s.trim())`, som kan kaste **`NumberFormatException`**.
- Hvis tallet er negativt, bruges et **eksplicit `throw`**:
  ```java
  if (n < 0) throw new IllegalArgumentException("tallet skal være 0 eller større.");
  ```
- I GUI-laget fanges begge typer exceptions i korrekt rækkefølge.

### valg 3 – læs fil (checked exception)
- Kalder `service.readFirstLineUpper(path)`
- Denne metode har `throws IOException` i signaturen.  
  Det betyder: *Jeg håndterer ikke fejlen her, jeg sender den videre.*
- GUI-laget skal derfor bruge `try/catch` omkring kaldet.

### valg 4 – valider alder (custom checked exception)
- Kalder `AgeValidator.validateAdult(int age)`
- Metoden kan **selv kaste** en fejl med `throw new InvalidAgeException(...)`
- Service-laget har `throws InvalidAgeException` i signaturen → GUI skal fange den.

---

## 3. throw vs. throws – forskellen kort forklaret

| nøgleord | bruges hvor | betyder | eksempel |
|-----------|--------------|----------|-----------|
| **`throw`** | inde i en metode | *kast denne exception nu* | `throw new IllegalArgumentException("fejl");` |
| **`throws`** | i metodesignatur | *denne metode kan kaste denne fejl – håndtér den et andet sted* | `public void readFile() throws IOException` |

---

## 4. sammenhæng mellem lagene

```
 [GUI] ConsoleUI
     |
     v
 [SERVICE] MiniService
     |
     v
 [LOGIK/DATA] AgeValidator / TextRepository
```

**Eksempel:**  
Hvis filen ikke findes:
1. `TextRepository.readFirstLine` kaster `IOException`
2. `MiniService.readFirstLineUpper` har `throws IOException` → sender den videre
3. `ConsoleUI.demoReadFirstLine` fanger `IOException` i sin `catch`-blok og viser en besked.

---

## 5. forskellen på checked og unchecked exceptions

| type | eksempel | krav fra compileren | hvor bruges de typisk |
|-------|-----------|----------------------|------------------------|
| **checked** | `IOException`, `InvalidAgeException` | Skal håndteres (`try/catch` eller `throws`) | miljøfejl, I/O, domænefejl |
| **unchecked** | `ArithmeticException`, `NumberFormatException` | Kan håndteres, men behøver ikke | programmeringsfejl, logiske fejl |

---

## 6. pædagogiske pointer og øvelser

### Øvelse 1 – flyt try/catch
Flyt en `try/catch`-blok fra `ConsoleUI` til `MiniService`.  
Diskutér:
- Hvad ændrer det for arkitekturen?
- Hvad betyder det for ansvar og genbrug?

### Øvelse 2 – bytte rækkefølge af catch
Byt rundt på rækkefølgen af `catch`-blokke i `demoParseNonNegative`.  
Hvad siger compileren – og hvorfor?

### Øvelse 3 – ændr custom exception
Lad `InvalidAgeException` arve fra `RuntimeException` i stedet for `Exception`.  
Forsøg at fjerne `throws InvalidAgeException` fra service-laget.
- Hvad sker der?
- Hvad siger det om checked vs. unchecked exceptions?

### Øvelse 4 – ny metode med flere exceptions
Lav en ny metode i `MiniService`, fx `readNumberFromFile(String path)`,  
som både kan kaste `IOException` og `NumberFormatException`.  
Hvordan håndterer du det i GUI-laget?

---

## 7. hvordan kører man programmet

1. Gem alle `.java`-filer i samme mappe.
2. Kompiler alle:
   ```bash
   javac *.java
   ```
3. Kør programmet:
   ```bash
   java MiniApp
   ```
4. Test de fire menupunkter og observer forskellene i, hvordan fejl håndteres.

---

## 8. refleksionsspørgsmål

- Hvilke typer fejl bør håndteres i GUI-laget – og hvilke bør boble op?
- Hvornår giver det mening at lave egne exceptions?
- Hvad er forskellen mellem fejl, der skyldes *brugeren*, og fejl, der skyldes *programmet*?
- Hvad er risikoen ved at ignorere exceptions (tom catch)?
- Hvordan kan `finally`-blokke bruges i stedet for `try-with-resources`?

---

## 9. perspektiv

Denne opgave er et **miniatur-billede af rigtig systemarkitektur**:
- Et GUI-lag (eller web-frontend)
- Et service-lag (eller controller/manager)
- Et datalag (fx database eller filsystem)

I store projekter betyder **korrekt exception handling**:
- Bedre fejlhåndtering for brugeren
- Tydeligere ansvar i koden
- Lettere vedligeholdelse
- Færre utilsigtede programstop

---

## 10. læringsmål

Når du har arbejdet med dette program, skal du kunne:

- Forklare forskellen på `throw` og `throws`  
- Skelne mellem checked og unchecked exceptions  
- Placere `try/catch` korrekt i 3-lags arkitektur  
- Forklare hvorfor rækkefølgen af `catch` betyder noget  
- Lave en egen custom exception  
- Forklare hvordan exceptions bobler gennem lagene
