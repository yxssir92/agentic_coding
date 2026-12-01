# Den Wordle-Code verstehen

Autor: Yassir (GitHub: yxssir92)

Das Programm besteht weiterhin aus einer einzigen Klasse `Wordle`. Es gibt
fünf Methoden: `main`, `chooseLanguage`, `playRound`, `isValidGuess` und
`showFeedback`. Die zusätzlichen Wörter und Texte benötigen mehr Zeilen,
aber die verwendeten Sprachmittel bleiben Arrays, Bedingungen und Schleifen.

## 1. Klasse, Imports und Methoden

`public class Wordle` ist der Rahmen des Programms und steht in `Wordle.java`.
Die Imports stellen drei Hilfsmittel aus der Standardbibliothek bereit:

- `Scanner` liest Konsoleneingaben.
- `Random` liefert eine zufällige Zahl für die Wortauswahl.
- `Locale.ROOT` macht die Umwandlung von Texten unabhängig von der Systemsprache.

Bei `public static void main(String[] args)` bedeutet `public`: von außen
aufrufbar. `static` erlaubt den Aufruf ohne eigenes Wordle-Objekt. `void`
bedeutet, dass kein Ergebniswert zurückgegeben wird. `args` enthält mögliche
Startargumente; dieses Spiel verwendet sie nicht.

Eine Methode erhält Informationen über ihre Parameter. Sie kann mit `return`
enden und dabei einen Wert zurückgeben, wenn ihr Rückgabetyp nicht `void` ist.

## 2. `main`: Wörter, Sprache und Spielwiederholung

`germanWords` und `englishWords` sind zwei `String[]`-Arrays mit jeweils
50 Wörtern. Ein Array ist eine feste Folge von Werten, ein `String` ein Text.
Die Arrays enthalten nur Wörter mit fünf Großbuchstaben von A bis Z.
So brauchen wir keine Datei und keinen Download für die Wortlisten.

Zuerst erstellt `main` den Eingabeleser und ruft `chooseLanguage(scanner)` auf.
Das Ergebnis wird als ganze Zahl in `language` gespeichert. `0` bedeutet,
dass die Eingabe geschlossen wurde. In diesem Fall endet `main` sofort.

```java
boolean english = language == 1;
```

Ein `boolean` ist entweder `true` oder `false`. Der Vergleich `language == 1`
ergibt `true`, wenn Englisch gewählt wurde, andernfalls `false`.

Mit `if (english)` entscheidet das Programm, welche Wortliste und Texte es nutzt:

```java
if (english) {
    words = englishWords;
    yesAnswer = "y";
} else {
    words = germanWords;
    yesAnswer = "j";
}
```

`words` verweist danach auf das passende Array; es wird keine weitere Wortliste
kopiert. `yesAnswer` speichert die Antwort, die eine neue Runde startet.
Das Spiel läuft, solange `playAgain.equals(yesAnswer)` wahr ist. Bei Strings
vergleicht `equals` den Inhalt; `==` ist dafür nicht geeignet.

`random.nextInt(words.length)` liefert einen gültigen Array-Index. Die Zählung
beginnt bei 0. Bei 50 Wörtern sind die Indizes 0 bis 49. `words[wordIndex]`
liest das gewählte Wort aus dem Array.

`playRound(scanner, secretWord, english)` bekommt nun auch die Sprachinformation.
Nach einer Runde wird die Antwort mit `trim()` und `toLowerCase(Locale.ROOT)`
vereinheitlicht: Aus `  Y  ` wird beispielsweise `y`. Die Sprache bleibt
für die ganze Spielschleife gleich.

`System.out.println` gibt eine Zeile aus, `System.out.print` bleibt in derselben
Zeile. `scanner.close()` schließt am Programmende den Eingabeleser.

## 3. `chooseLanguage`: Ein kleines Auswahlmenü

Die Methode liefert eine ganze Zahl zurück: 1 für Englisch oder 2 für Deutsch.
Sie liest eine Zeile als Text, damit auch Eingaben wie `abc` ohne Absturz
behandelt werden können. Eine Zahlenumwandlung ist nicht erforderlich.

`while (true)` wiederholt die Abfrage. Bei `1` oder `2` beendet `return` die
Methode und liefert die Auswahl zurück. Bei einer falschen Antwort geht es
mit einer Fehlermeldung wieder zum Anfang der Schleife.

`scanner.hasNextLine()` prüft, ob noch eine Zeile gelesen werden kann. Wenn
die Eingabe geschlossen ist, liefert die Methode 0 zurück. So entsteht
auch dann keine endlose Abfrage.

## 4. `playRound`: Bis zu sechs Versuche

Die Methode erhält den Eingabeleser, das Lösungswort und `english`. Die
`if`/`else`-Blöcke verwenden `english` ausschließlich für die Spieltexte.
Die Regeln sind in beiden Sprachen gleich.

`int attempt = 1` zählt die Versuche. `while (attempt <= 6)` begrenzt die Runde.
Eine Eingabe wird mit `nextLine()` eingelesen, mit `trim()` außen von Leerzeichen
befreit und mit `toUpperCase(Locale.ROOT)` vereinheitlicht. Ein klein geschriebener
Tipp wird also intern genauso bewertet wie ein groß geschriebener Tipp.

`if (!isValidGuess(guess))` bedeutet: Wenn der Tipp nicht gültig ist. `!`
bedeutet „nicht“. `continue` springt dann zum nächsten Schleifendurchlauf.
Weil `attempt++` erst weiter unten steht, kostet das keinen Versuch.

Nach einem gültigen Tipp zeigt `showFeedback` die Hinweise an. `guess.equals(secretWord)`
prüft auf Sieg. Bei einem Sieg beendet `return` die Runde sofort.
Andernfalls erhöht `attempt++` die Versuchszahl um eins. Nach dem sechsten
falschen Tipp endet die Schleife mit einer Verlustmeldung und der Lösung.

## 5. `isValidGuess`: Fünf Buchstaben prüfen

Diese Methode liefert `true` oder `false`. Zuerst muss `guess.length()` gleich
5 sein. `!=` bedeutet „ungleich“.

```java
for (int i = 0; i < guess.length(); i++)
```

Die Schleife startet bei Position 0, prüft alle Zeichen und erhöht `i` nach
jedem Durchlauf um eins. `guess.charAt(i)` liest das Zeichen an Position `i`.
Ein einzelnes Zeichen heißt `char` und steht in einfachen Anführungszeichen,
zum Beispiel `'A'`. Ein Text steht in doppelten Anführungszeichen, etwa `"APPLE"`.

`letter < 'A' || letter > 'Z'` prüft, ob das Zeichen außerhalb von A bis Z liegt.
`||` bedeutet „oder“. Das Spiel prüft kein Wörterbuch: Die Sprache bestimmt
die Lösungswortliste, nicht die erlaubten Ratewörter.

## 6. `showFeedback`: Deine neue Buchstabenanzeige

```java
char[] hints = {'-', '-', '-', '-', '-'};
boolean[] used = new boolean[5];
```

`hints` speichert fünf sichtbare Hinweise. Ohne passenden Treffer bleibt ein
Bindestrich stehen. `used` merkt, welche Positionen der Lösung bereits
zugeordnet wurden. Ein neues `boolean`-Array enthält zunächst nur `false`.

**Erster Durchgang:** Gleiche Zeichen an derselben Position sind richtig.
Wir schreiben den Großbuchstaben aus `guess` direkt nach `hints[i]` und setzen
`used[i]` auf `true`. Die Eingabe wurde vorher in Großbuchstaben umgewandelt.

**Zweiter Durchgang:** Nur für Zeichen, die nicht an der richtigen Stelle
stehen, suchen wir nach freien passenden Buchstaben in der Lösung.
Die äußere Schleife mit `i` prüft den Tipp, die innere mit `j` die Lösung.

```java
if (!used[j] && guess.charAt(i) == secretWord.charAt(j))
```

Das bedeutet: Die Position ist noch frei **und** die Zeichen stimmen überein.
`&&` bedeutet „und“. Einzelne Zeichen dürfen mit `==` verglichen werden.
Bei einem Treffer schreibt diese Zeile den Kleinbuchstaben in die Ausgabe:

```java
hints[i] = Character.toLowerCase(guess.charAt(i));
```

`Character.toLowerCase` wandelt ein einzelnes Zeichen in einen Kleinbuchstaben
um. Danach markieren wir die Lösungsposition als verwendet. `break` beendet
nur die innere Suchschleife, damit ein Ratebuchstabe nicht mehrere Treffer erhält.
Die letzte Schleife gibt die fünf Hinweise mit Leerzeichen dazwischen aus.

### Warum zwei Durchgänge?

Lösung `SONNE`, Tipp `NNNNN`: Die Ausgabe ist `- - N N -`.
Nur die N an Position 3 und 4 stehen richtig. Diese Positionen werden zuerst
belegt. Für die übrigen N ist danach kein freier Treffer mehr übrig.

Lösung `LAMPE`, Tipp `LAGER`: `L A - e -`.
L und A stehen richtig, E gehört an eine andere Stelle, G und R sind nicht enthalten.

Lösung `APPLE`, Tipp `ALARM`: `A l - - -`.
Das erste A ist richtig, L ist enthalten. Für das zweite A bleibt kein Treffer.

## 7. Selbst ausprobieren

1. Wähle zunächst `3`: Das Programm muss erneut nach der Sprache fragen.
2. Wähle `1`: Die Spieltexte müssen Englisch sein.
3. Gib `abc` oder `ab12c` ein: Der Versuch darf nicht verbraucht werden.
4. Wähle nach einer verlorenen Runde `y`: Die neue Runde muss wieder bei 1 beginnen.
5. Starte das Programm neu und wähle `2`: Jetzt gelten deutsche Texte und `j` für eine weitere Runde.

Für einen gezielten Siegtest kannst du vorübergehend `englishWords` auf
`{"APPLE"}` reduzieren, neu kompilieren und nach Auswahl 1 `apple` eingeben.
Stelle danach die vollständige Wortliste wieder her und kompiliere erneut.
