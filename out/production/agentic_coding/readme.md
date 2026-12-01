# Wordle – Java-Konsolenspiel

## Autor

Yassir (GitHub: [yxssir92](https://github.com/yxssir92))

## Projektbeschreibung

Ein einfaches Wordle-Spiel als persönliches Semesterprojekt. Zu Beginn wählst
du Deutsch oder Englisch. Danach errätst du ein Wort mit fünf Buchstaben in
höchstens sechs Versuchen. Es gibt je 50 deutsche und englische Lösungswörter.
Auch die Spieltexte passen sich der gewählten Sprache an.

Das Projekt verwendet strukturierte Programmierung in einer einfachen Java-Klasse:
Arrays, Methoden, Bedingungen und Schleifen. Es verwendet keine Vererbung,
Interfaces, Collections, Streams, Lambdas oder Frameworks.

## Voraussetzungen und Start

Ein installiertes Java Development Kit (JDK), Version 8 oder neuer, genügt.
Im Projektordner im Terminal ausführen:

```sh
javac -encoding UTF-8 Wordle.java
java Wordle
```

Alternativ den Projektordner in IntelliJ IDEA öffnen, ein JDK auswählen und
die `main`-Methode in `Wordle.java` starten.

## Spielregeln

- Sprache wählen: `1` = Englisch, `2` = Deutsch.
- Ein Ratewort mit genau fünf Buchstaben von A bis Z eingeben.
- Groß- und Kleinschreibung sowie äußere Leerzeichen werden vereinheitlicht.
- Ungültige Eingaben verbrauchen keinen Versuch.
- In der Ausgabe bedeutet ein **Großbuchstabe**: richtige Position.
- Ein **Kleinbuchstabe** bedeutet: im Lösungswort, andere Position.
- Ein **Bindestrich** bedeutet: kein passender freier Treffer mehr vorhanden.
- Doppelte Buchstaben werden nur so oft zugeordnet, wie sie in der Lösung vorkommen.
- Nach sechs falschen Tipps wird die Lösung angezeigt.
- Neue Runde: Deutsch mit `j`, Englisch mit `y`. Jede andere Antwort beendet das Spiel.
- Die Sprache bleibt für weitere Runden erhalten.

Beispiel für Lösung `LAMPE` und Tipp `LAGER`:

```text
L A - e -
```

Alle Lösungswörter stehen direkt im Code. Zur Vereinfachung gibt es keine
Wörterbuchprüfung für Ratewörter, keinen Tagesmodus und keine gespeicherten Ergebnisse.

## Projektdateien

- `Wordle.java`: vollständiger Programmcode mit Kommentaren.
- `README.md`: Beschreibung, Autor und Startanleitung.
- [manual.md](manual.md): Bedienungsanleitung mit Beispielen in beiden Sprachen.
- [features.md](features.md): acht nummerierte Funktionen mit Häkchen und Prüfkriterien.
- `agents.md`: grundlegende Anweisungen für die Projektarbeit.
- [code-erklaerung.md](code-erklaerung.md): Erklärung des Codes für Einsteiger.
- `yassir_git_project.txt`: Repository-Link für die alternative Abgabe.

## Abgabe

Das Projekt kann als `wordle-yassir.zip` oder über die Textdatei
`yassir_git_project.txt` abgegeben werden. Für die Abgabe über den Git-Link
müssen die aktuellen Projektdateien im Repository auf GitHub liegen.
Für die Endabgabe ist zusätzlich ein etwa dreiminütiges Video erforderlich,
das die Bedienung und die umgesetzten Features zeigt.
