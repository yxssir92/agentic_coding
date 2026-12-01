# Wordle – Funktionsbeschreibung

**Autor:** Yassir (GitHub: yxssir92)

**Stand:** 1. Dezember 2026

**Status:** ✅ markiert ein umgesetztes Feature.

## Projektziel

Der Spieler errät ein verborgenes deutsches oder englisches Wort mit fünf
Buchstaben in höchstens sechs Versuchen. Jedes Feature ist mit Verhalten,
Beispielen und Prüfkriterien beschrieben.

## 1. Zufälliges Lösungswort aus einer größeren Wortliste auswählen ✅

**Beschreibung:** Pro Sprache gibt es ein Array mit 50 Lösungswörtern. Jede
Runde wählt zufällig ein Wort aus der zur Sprache passenden Liste aus.
Die Lösung bleibt während der Runde gleich und wird vorher nicht angezeigt.

**Beispiele:** Deutsch: APFEL, BLUME, LAMPE, SONNE, INSEL.
Englisch: APPLE, CHAIR, CLOUD, HOUSE, STONE.

**Prüfkriterien:** Beide Arrays enthalten jeweils 50 unterschiedliche Wörter
mit fünf Buchstaben von A bis Z. Ein englisches Spiel wählt ausschließlich
aus dem englischen Array, ein deutsches aus dem deutschen Array.
Jede Runde wählt erneut aus; dasselbe Wort darf mehrfach vorkommen.

## 2. Ratewort einlesen und prüfen ✅

**Beschreibung:** Eine Eingabe wird mit Enter bestätigt. Das Programm entfernt
äußere Leerzeichen und wandelt die Eingabe in Großbuchstaben um. Danach muss
sie aus genau fünf Buchstaben von A bis Z bestehen. Ungültige Eingaben führen
zu einer Fehlermeldung in der gewählten Sprache und verbrauchen keinen Versuch.

**Beispiele:** `  apfel  ` wird als APFEL verarbeitet. `apple` wird als APPLE
verarbeitet. ABC, ABCDEF, AB12C, AB CD und leere Eingaben sind ungültig.

**Prüfkriterien:** Nach ungültigen Eingaben bleibt die Versuchszahl gleich.
Auch ZZZZZ wird akzeptiert: Die Ratewörter werden nicht mit einem Wörterbuch
oder einer Sprachliste abgeglichen.

## 3. Hinweise mit Großbuchstaben, Kleinbuchstaben und Bindestrichen anzeigen ✅

**Beschreibung:** Die Ausgabe enthält fünf durch Leerzeichen getrennte Hinweise.
Jeder Platz entspricht einer Position des Ratewortes.

| Anzeige | Bedeutung |
| --- | --- |
| Großbuchstabe | Richtiger Buchstabe an der richtigen Position. |
| Kleinbuchstabe | Der Buchstabe passt zu einer noch freien anderen Position. |
| Bindestrich `-` | Für diesen Buchstaben gibt es keinen freien Treffer mehr. |

**Beispiel:** Lösung LAMPE, Eingabe LAGER:

```text
L A - e -
```

**Prüfkriterien:** Ein richtiges Wort wird vollständig groß ausgegeben, ein
Tipp ohne Treffer als `- - - - -`. Die Schreibweise des Tipps beeinflusst
nur die Eingabe, nicht die Hinweisbewertung. Es erscheinen keine G/Y/X-Codes.

## 4. Mehrfach vorkommende Buchstaben korrekt bewerten ✅

**Beschreibung:** Jede Position der Lösung wird höchstens einmal zugeordnet.
Richtige Positionen werden zuerst vergeben, danach Treffer an anderen Stellen.

**Beispiele:** Lösung SONNE, Tipp NNNNN ergibt `- - N N -`.
Lösung LAMPE, Tipp ALARM ergibt `a l - - m`.
Lösung APPLE, Tipp ALARM ergibt `A l - - -`.

**Prüfkriterien:** Nur so viele Ratebuchstaben erhalten Groß- oder
Kleinbuchstaben, wie passende Buchstaben in der Lösung verfügbar sind.
Ein zusätzlicher doppelter Buchstabe wird zum Bindestrich.

## 5. Versuche anzeigen und auf sechs begrenzen ✅

**Beschreibung:** Vor jedem Tipp wird die Versuchszahl angezeigt. Nur ein
gültiger falscher Tipp erhöht sie. Jede Runde hat höchstens sechs Versuche.

**Beispiele:** Deutsch: `Versuch 2/6 - Dein Wort:`.
Englisch: `Attempt 2/6 - Your word:`.

**Prüfkriterien:** Neue Runden beginnen bei 1. Ungültige Tipps erhöhen die Zahl
nicht. Es gibt keinen siebten Versuch. Ein Sieg ist auch im sechsten Versuch möglich.

## 6. Sieg oder Niederlage erkennen ✅

**Beschreibung:** Ein richtiger Tipp beendet die Runde sofort. Das Programm
zeigt eine Gewinnmeldung mit der Zahl der Versuche an. Nach sechs falschen
Tipps zeigt es die Niederlage und die richtige Lösung. Die Texte passen zur Sprache.

**Beispiele:** Deutsch: `Gewonnen! Du hast 1 Versuch(e) gebraucht.`.
Englisch: `You won in 1 attempt(s)!`.
Bei einer englischen Niederlage mit Lösung APPLE: `You lost. The word was: APPLE`.

**Prüfkriterien:** Nach einem Sieg wird kein weiterer Tipp angefordert.
Nach sechs falschen Tipps wird die Lösung verraten. Eine Runde endet entweder
mit Sieg oder Niederlage, nicht mit beidem.

## 7. Weitere Runde starten oder Spiel beenden ✅

**Beschreibung:** Nach der Runde kann der Spieler erneut spielen. Deutsch
verwendet `j`, Englisch `y`. Jede andere Antwort beendet das Programm.

**Beispiele:** Deutsch: `Noch einmal spielen? (j/n)`.
Englisch: `Play again? (y/n)`.

**Prüfkriterien:** Großschreibung und äußere Leerzeichen sind bei der Antwort
erlaubt. Eine neue Runde beginnt bei Versuch 1 mit erneut ausgewähltem Wort
aus derselben Sprache. `n` beendet das Spiel. Geschlossene Eingaben führen
nicht zu einer Ausnahme durch den Eingabeleser.

## 8. Sprache zu Beginn auswählen ✅

**Beschreibung:** Vor dem Spiel wird die Sprache abgefragt:

```text
Choose your language. Press 1 for English and 2 for German.
Sprache wählen: 1 = Englisch, 2 = Deutsch.
```

**Beispiel:** `1` wählt englische Wörter und Texte, `2` deutsche Wörter und Texte.

**Prüfkriterien:** Andere Eingaben wie `3`, Buchstaben oder leere Zeilen führen
zu einer erneuten Abfrage. Äußere Leerzeichen sind erlaubt. Die Auswahl gilt
für alle Runden bis zum Programmende. Zum Wechseln wird das Programm neu gestartet.

## Umfang und Überprüfung

Die Umsetzung bleibt eine Java-Klasse mit Methoden, Arrays, Bedingungen und
Schleifen. Es gibt keine Wörterbuchprüfung für Ratewörter, keinen Tagesmodus
und keine gespeicherten Ergebnisse. Eine Schritt-für-Schritt-Anleitung steht
in [manual.md](manual.md).

Für einen gezielten Test kann das gewünschte Spracharray in `main`
vorübergehend auf eine bekannte Lösung reduziert werden, zum Beispiel
`String[] englishWords = {"APPLE"};`. Danach neu kompilieren, Englisch auswählen
und die Tipps ausprobieren. Vor der Abgabe die ursprüngliche Wortliste
wiederherstellen und erneut kompilieren.
