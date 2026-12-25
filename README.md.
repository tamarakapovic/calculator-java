# calculator-java

Jednostavan kalkulator napisan u Javi; podržava sabiranje, oduzimanje, množenje i deljenje.

Ovaj fajl sadrži softverske metrike i izveštaj neformalnog pregleda koda i statičke analize (kod nije pokretan).

## Metrike: LOC

Linije su brojane ručno, po fajlovima sa izvornim kodom (`.java`). Linija komentara je linija koja sadrži samo komentar.

| Fajl | Ukupno linija (LOC) | Prazne linije | Linije komentara | Linije koda (SLOC) |
|---|---|---|---|---|
| Calculator.java | 188 | 54 | 5 | 129 |
| Start.java | 26 | 7 | 0 | 19 |
| **Ukupno** | **214** | **61** | **5** | **148** |

- **LOC za kompletan projekat: 214** (fizičke linije u svim fajlovima sa kodom)
- Od toga je 148 linija izvršnog koda, 5 linija komentara i 61 prazna linija.
- Gustina komentara: 5 / 214 ≈ 2,3 %.

## Izveštaj pregleda koda i statičke analize

Format: fajl – broj linije koda – zapažanje

### Calculator.java

- Calculator.java – 1 – Klase nisu smeštene u paket (koristi se podrazumevani paket), što otežava ponovnu upotrebu i organizaciju koda.
- Calculator.java – 4 – Klasa sadrži samo statičke članove, a nema privatni konstruktor, pa se može bespotrebno instancirati. Nema ni dokumentacionih (Javadoc) komentara.
- Calculator.java – 6 – Statičko promenljivo polje `finalResult` služi kao globalno stanje za vraćanje rezultata iz metode `Calculate`. Nije bezbedno pri istovremenom korišćenju iz više niti, a vidljivost nije ograničena na `private`.
- Calculator.java – 6 – Tip `float` ima malu preciznost (oko 7 značajnih cifara), pa rezultati mogu biti netačni (npr. `0.1+0.2`). Primereniji je `double` ili `BigDecimal`.
- Calculator.java – 10–13 – Konstante nemaju modifikator pristupa (package-private), dok je metoda iste klase `public`; nedosledna vidljivost.
- Calculator.java – 18 – Naziv metode `ToString` krši Java konvenciju (camelCase) i lako se meša sa `Object.toString()`.
- Calculator.java – 19 – Spajanje znakova pomoću `"" + ...`. Redosled znakova je bitan jer se rezultat koristi u regularnom izrazu na liniji 37: da znak `-` nije poslednji, bio bi protumačen kao opseg. Ta zavisnost nije dokumentovana.
- Calculator.java – 24 – Naziv metode `Run` krši konvenciju imenovanja. Metoda samo prosleđuje poziv metodi `evaluateExpression`, pa je suvišan sloj.
- Calculator.java – 28 – Nema provere ulaza: `null` izaziva `NullPointerException`.
- Calculator.java – 32 – `expression.charAt(0)` nad praznim stringom baca `StringIndexOutOfBoundsException`. Program se ruši ako korisnik samo pritisne Enter.
- Calculator.java – 34 – Menja se vrednost ulaznog parametra `expression`. Izraz `0 + expression` oslanja se na implicitno spajanje celog broja i stringa; čitljivije je `"0" + expression`.
- Calculator.java – 37 – Deljenjem izraza po operatorima ne mogu se obraditi negativni operandi: izraz `5*-3` vraća `ERROR`. Zagrade i razmaci unutar izraza takođe nisu podržani.
- Calculator.java – 41 – Uslov petlje `i < expression.length() - 1` preskače poslednji znak. Zbog toga se operator na kraju izraza ignoriše, pa neispravan izraz `5+` vraća `5.0` umesto greške.
- Calculator.java – 42–45 – Ista četiri poređenja ponavljaju se umesto jedne provere (npr. `Operations.ToString().indexOf(c)`); sličan uslov postoji i na linijama 32–33.
- Calculator.java – 46 – Operacije se čuvaju kao `String`, iako su pojedinačni znakovi; prikladniji je `Character` ili `enum`.
- Calculator.java – 53 – Petlja sa indeksom može se zameniti for-each petljom.
- Calculator.java – 55–56 – Nedostižan (mrtav) kod: pošto je izraz podeljen po znaku `-`, nijedan element ne može biti `-Infinity`.
- Calculator.java – 62 – `Float.parseFloat` prihvata i vrednosti koje korisnik kalkulatora ne očekuje, npr. `NaN`, `1e5`, `5f` ili `5d`, pa prolaze izrazi koji sadrže slova.
- Calculator.java – 63 – Hvata se opšti `Exception` umesto `NumberFormatException`, a izuzetak se ne beleži niti prosleđuje.
- Calculator.java – 64 – Greška se vraća kao „magični" string `ERROR`, bez opisa uzroka; pozivalac ne može razlikovati rezultat od greške osim poređenjem teksta.
- Calculator.java – 69 – Rezultat se prenosi preko statičkog polja umesto povratnom vrednošću metode. Ne proverava se da li broj operanada odgovara broju operacija.
- Calculator.java – 70–71 – Suvišna lokalna promenljiva `textResult`; vrednost se može vratiti direktno.
- Calculator.java – 74 – Naziv metode `Calculate` krši konvenciju imenovanja. Metoda je preduga (113 linija), ima visoku ciklomatsku složenost i menja liste koje dobija kao argumente (sporedni efekat).
- Calculator.java – 81 – Promenljiva `result` se inicijalizuje na 0, a zatim se svuda koristi `result +=`; dovoljna je obična dodela.
- Calculator.java – 86–132 – Dupliran kod: isti blok (izračunaj, upiši rezultat, ukloni operand i operaciju, rekurzivni poziv) ponavlja se četiri puta za množenje i deljenje (linije 88–96, 98–106, 111–119, 123–131).
- Calculator.java – 95 – Rekurzija se koristi tamo gde bi bila dovoljna petlja; svaki poziv ponovo pretražuje celu listu operacija.
- Calculator.java – 97 – Suvišna `else` grana posle `return`.
- Calculator.java – 98 – Deljenje nulom nije obrađeno: `5/0` vraća `Infinity`, a `0/0` vraća `NaN`, bez poruke o grešci. Isto važi za liniju 123.
- Calculator.java – 137–184 – Dupliran kod: isti blok ponavlja se još četiri puta za sabiranje i oduzimanje (linije 139–147, 149–157, 163–171, 175–183).
- Calculator.java – 148 – Suvišna `else` grana posle `return`.
- Calculator.java – 159 – Nedosledno formatiranje: prazna linija ispred zatvorene zagrade (isto na linijama 21, 185 i 187).

### Start.java

- Start.java – 5–24 – Uvlačenje je urađeno tabulatorima, dok `Calculator.java` koristi razmake; nedosledan stil formatiranja.
- Start.java – 6 – Naziv promenljive `Expression` počinje velikim slovom, suprotno Java konvenciji. Promenljiva je deklarisana daleko od mesta upotrebe.
- Start.java – 7 – Kontrolna promenljiva `active` nije neophodna; petlja se može prekinuti naredbom `break`.
- Start.java – 12 – U svakoj iteraciji petlje pravi se novi `Scanner` nad `System.in`. Treba ga napraviti jednom, pre petlje, i zatvoriti pomoću try-with-resources.
- Start.java – 13 – `nextLine()` baca `NoSuchElementException` kada se ulaz završi (npr. Ctrl+D); izuzetak nije obrađen.
- Start.java – 15 – „Magični" string `exit`; poređenje razlikuje velika i mala slova i ne uklanja razmake, pa `Exit` ili `exit ` ne prekidaju program već ispisuju `ERROR`.
- Start.java – 16 – `Scanner` se zatvara samo u grani za izlaz; ako dođe do izuzetka, resurs ostaje otvoren.
- Start.java – 19 – Prazan unos se prosleđuje kalkulatoru bez provere, što ruši program (videti Calculator.java – 32).

## Zaključak

Kod je kratak i čitljiv, ali ima nekoliko stvarnih grešaka (rušenje na prazan unos, neobrađeno deljenje nulom, ignorisanje operatora na kraju izraza, nepodržani negativni operandi) i izražene mirise koda: dupliran kod u metodi `Calculate`, globalno statičko stanje, nedosledno imenovanje i formatiranje, mrtav kod i preširoko hvatanje izuzetaka. U projektu ne postoje automatski testovi.
