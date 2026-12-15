# Aufgaben für Quizmaster

Diese Aufgaben werden im Laufe des Semesters bearbeitet, jeweils auf einem eigenen Feature-Branch.
Schwierigkeit: ★ leicht · ★★ mittel · ★★★ anspruchsvoll
Labels (auf GitHub): bug · enhancement · good first issue · documentation · ai · advanced

Benötigtes Vorwissen: Java-Grundlagen, Klassen und Objekte, `ArrayList`/`List`, `HashMap`/`Map`. Keine Vererbung nötig.

---

## 1. Mehr Fragen hinzufügen ★
**Typ:** feature  
**Labels:** enhancement, good first issue

Das Quiz hat nur fünf Fragen.

- [ ] In `Main.createQuiz()` mindestens drei neue Fragen ergänzen (z. B. zu Java-Grundlagen).
- [ ] Jede Frage hat mindestens drei Antwortmöglichkeiten.

---

## 2. Absturz bei Texteingabe ★★
**Typ:** fix  
**Labels:** bug

Wird statt einer Zahl Text eingegeben (z. B. `abc`), stürzt das Programm mit einer `InputMismatchException` ab.

- [ ] Bei ungültiger Eingabe erscheint ein Hinweis, und die Frage wird erneut gestellt.
- [ ] Das Programm stürzt nicht mehr ab.

Hinweis: `scanner.hasNextInt()` prüft, ob als Nächstes eine Zahl kommt. `scanner.next()` liest die ungültige Eingabe weg.

---

## 3. Antwortnummer außerhalb des Bereichs ★
**Typ:** fix  
**Labels:** bug, good first issue

Die Eingabe `7` bei einer Frage mit drei Antworten wird einfach als falsch gewertet.

- [ ] Liegt die Nummer nicht zwischen 1 und der Anzahl der Antworten, erscheint ein Hinweis, und die Frage wird erneut gestellt.

---

## 4. Ergebnis in Prozent anzeigen ★
**Typ:** feature  
**Labels:** enhancement, good first issue

- [ ] Am Ende wird zusätzlich der Prozentwert angezeigt, z. B. `Ergebnis: 4 von 5 Punkten (80 %)`.

Hinweis: Auf die Ganzzahldivision achten.

---

## 5. Fragen in zufälliger Reihenfolge ★★
**Typ:** feature  
**Labels:** enhancement

Die Fragen kommen immer in derselben Reihenfolge.

- [ ] Bei jedem Start ist die Reihenfolge der Fragen zufällig.
- [ ] Die Liste im `Quiz`-Objekt bleibt dabei unverändert (Kopie der Liste mischen).

Hinweis: `Collections.shuffle(liste)`

---

## 6. Fragenkatalog in eigene Klasse auslagern ★★
**Typ:** refactor  
**Labels:** enhancement

`Main` erstellt alle Fragen selbst und wird mit jeder Frage länger.

- [ ] Neue Klasse `QuestionCatalog` mit einer Methode, die das fertige `Quiz` liefert.
- [ ] `Main` ruft nur noch diese Methode auf.
- [ ] Das Verhalten des Programms ändert sich nicht.

---

## 7. Kategorien ★★
**Typ:** feature  
**Labels:** enhancement

- [ ] Jede Frage bekommt eine Kategorie (z. B. `"Git"`, `"Java"`).
- [ ] Beim Start werden die vorhandenen Kategorien angezeigt; gespielt werden nur Fragen der gewählten Kategorie.

---

## 8. Auswertung pro Kategorie ★★★
**Typ:** feature  
**Labels:** enhancement, advanced
**Voraussetzung:** Aufgabe 7

- [ ] Am Ende wird für jede Kategorie angezeigt, wie viele Fragen richtig waren, z. B. `Git: 3 von 4`.

Hinweis: Eine `HashMap<String, Integer>` eignet sich zum Zählen.

---

## 9. Mehrere Spielerinnen und Spieler ★★★
**Typ:** feature  
**Labels:** enhancement, advanced

- [ ] Vor dem Start wird gefragt, wie viele Personen spielen, und jede gibt ihren Namen ein.
- [ ] Alle spielen nacheinander dasselbe Quiz.
- [ ] Am Ende erscheint eine Rangliste, sortiert nach Punkten.

---

## 10. README ergänzen ★
**Typ:** docs  
**Labels:** documentation, good first issue

- [ ] In der `README.md` einen Abschnitt ergänzen, wie das Projekt in IntelliJ geöffnet und gestartet wird.

---

## 11. Fragensatz mit KI erstellen ★★
**Typ:** feature  
**Labels:** ai

- [ ] Mit einer KI (z. B. Copilot, Claude oder ChatGPT) fünf neue Fragen zu einem Thema aus dem Studium erzeugen lassen.
- [ ] Jede Frage und jede Antwort selbst prüfen: Stimmt die richtige Antwort wirklich? Sind die falschen Antworten eindeutig falsch?
- [ ] Die geprüften Fragen in `Main.createQuiz()` einbauen.
- [ ] In der Pull-Request-Beschreibung dokumentieren: verwendeter Prompt, was die KI geliefert hat, was nachgebessert werden musste.
