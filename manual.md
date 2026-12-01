# Wordle – Bedienungsanleitung

## Spiel starten

Du brauchst ein Java Development Kit (JDK), Version 8 oder neuer. Öffne ein
Terminal im Ordner mit `Wordle.java` und führe diese Befehle nacheinander aus:

```sh
javac -encoding UTF-8 Wordle.java
java Wordle
```

In IntelliJ IDEA kannst du stattdessen `Wordle.java` öffnen und das grüne
Dreieck neben `main` anklicken. Wähle **Run** und tippe unten in die Run-Konsole.

## Sprache auswählen

Am Anfang erscheint:

```text
Choose your language. Press 1 for English and 2 for German.
Sprache wählen: 1 = Englisch, 2 = Deutsch.
```

Gib `1` für Englisch oder `2` für Deutsch ein und drücke Enter. Andere Eingaben
führen zu einer erneuten Abfrage. Die Auswahl bestimmt die Sprache der
Lösungswörter und aller anschließenden Spieltexte. Jede Sprache enthält 50
Lösungswörter. Die Auswahl bleibt auch bei weiteren Runden erhalten. Um die
Sprache zu wechseln, beende das Spiel und starte es erneut.

## Ein Wort raten

1. Warte auf `Versuch 1/6 - Dein Wort:` oder `Attempt 1/6 - Your word:`.
2. Gib fünf Buchstaben von A bis Z ein und bestätige mit Enter. Kleinbuchstaben
   und äußere Leerzeichen sind erlaubt. Ungültige Eingaben wie `AB12C`
   verbrauchen keinen Versuch.
3. Lies die fünf Hinweise und gib deinen nächsten Tipp ein.

| Anzeige | Bedeutung / Meaning |
| --- | --- |
| Großbuchstabe, z. B. `A` | Richtige Stelle / Correct position |
| Kleinbuchstabe, z. B. `a` | Im Wort, andere Stelle / Present, wrong position |
| `-` | Kein passender freier Treffer / No remaining match |

Die Groß- oder Kleinschreibung deiner Eingabe beeinflusst die Bewertung nicht.
Die Ausgabe zeigt den Trefferstatus durch Groß- und Kleinbuchstaben an.

**Beispiel:** Lösung `LAMPE`, Tipp `LAGER`:

```text
L A - e -
```

L und A stehen richtig. E kommt an einer anderen Stelle vor. G und R sind
nicht im Lösungswort. Bei doppelten Buchstaben werden richtige Stellen zuerst
vergeben. Lösung `SONNE`, Tipp `NNNNN` ergibt `- - N N -`: Die Lösung enthält
nur zwei N, deshalb gibt es für die übrigen N keinen freien Treffer.

**English example:** Answer `APPLE`, guess `ALARM`: `A l - - -`.
The first A is correct; L belongs elsewhere; no match remains for the second A.

Ratewörter werden nicht mit einem Wörterbuch abgeglichen. Die Auswahl der
Sprache schränkt nur die Lösungswörter ein; beliebige fünf Buchstaben bleiben
als Tipp erlaubt. Verwende keine Umlaute oder Sonderzeichen.

## Weitere Runde oder Spielende

Bei einem Sieg wird die Zahl der Versuche angezeigt. Nach sechs falschen Tipps
verrät das Programm die Lösung. Im deutschen Modus startet `j` eine neue Runde,
im englischen Modus `y`. Großschreibung und äußere Leerzeichen sind dabei
erlaubt. Mit `n` oder jeder anderen Antwort beendest du das Spiel.
