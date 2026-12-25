# TEST-RESULTS

Rezultati sistemskog testiranja (testiranja prihvatljivosti) programa Calculator metodom crne kutije i jediničnog testa metode `Calculate`.

## Predmet i način testiranja

- **Predmet testiranja:** konzolni kalkulator (`Start.java`, `Calculator.java`). Korisnik unosi kompletan aritmetički izraz, a program ispisuje rezultat.
- **Očekivano ponašanje (zahtevi):** podržane su operacije `+`, `-`, `*` i `/` uz poštovanje prioriteta računskih operacija; neispravan unos ne sme da sruši program, već treba da bude prijavljen kao greška; unosom `exit` program se završava.
- **Metod:** black box. Test slučajevi su izvedeni iz zahteva, bez oslanjanja na izvorni kod, tehnikama klasa ekvivalencije, graničnih vrednosti i pogađanja grešaka.
- **Okruženje:** OpenJDK 21. Program je pokretan sa standardnim ulazom, a pojedinačni izrazi su prosleđivani i direktno javnoj metodi `Calculator.Run`.
- **Datum testiranja:** 25.12.2026.

## Sažetak

| | Broj |
|---|---|
| Izvršeno test slučajeva | 72 |
| Prošlo | 36 |
| Palo | 36 |
| Pronađeno defekata i nedostataka | 14 |

## Test slučajevi

Status: ✅ prošao, ❌ pao. Kolona „Defekt" upućuje na listu ispod.

### 1. Osnovne operacije i prioritet

| ID | Unos | Očekivani rezultat | Dobijeni rezultat | Status | Defekt |
|---|---|---|---|---|---|
| TC-01 | `4+5` | 9 | `9.0` | ✅ | |
| TC-02 | `10-3` | 7 | `7.0` | ✅ | |
| TC-03 | `2*3` | 6 | `6.0` | ✅ | |
| TC-04 | `8/2` | 4 | `4.0` | ✅ | |
| TC-05 | `10/4` | 2.5 | `2.5` | ✅ | |
| TC-06 | `10+5*4+3` | 33 | `33.0` | ✅ | |
| TC-07 | `2+3*4` | 14 | `14.0` | ✅ | |
| TC-08 | `2-3*4` | -10 | `-10.0` | ✅ | |
| TC-09 | `2*3+4*5` | 26 | `26.0` | ✅ | |
| TC-10 | `10-2-3` | 5 | `5.0` | ✅ | |
| TC-11 | `100/10/2` | 5 | `5.0` | ✅ | |
| TC-12 | `7/2*2` | 7 | `7.0` | ✅ | |
| TC-13 | `20/4*5` | 25 | `25.0` | ✅ | |
| TC-14 | `10-4+3` | 9 | `9.0` | ✅ | |
| TC-15 | `1+2+3+4+5+6+7+8+9+10` | 55 | `55.0` | ✅ | |
| TC-16 | `2*2*2*2*2*2*2*2*2*2` | 1024 | `1024.0` | ✅ | |
| TC-17 | `5` | 5 | `5.0` | ✅ | |
| TC-18 | `1.5*2` | 3 | `3.0` | ✅ | |
| TC-19 | `5 + 3` (sa razmacima) | 8 | `8.0` | ✅ | |

### 2. Predznak i negativni brojevi

| ID | Unos | Očekivani rezultat | Dobijeni rezultat | Status | Defekt |
|---|---|---|---|---|---|
| TC-20 | `-5+3` | -2 | `-2.0` | ✅ | |
| TC-21 | `+5` | 5 | `5.0` | ✅ | |
| TC-22 | `-2*3` | -6 | `-6.0` | ✅ | |
| TC-23 | `5*-3` | -15 | `ERROR` | ❌ | D-04 |
| TC-24 | `5+-3` | 2 | `ERROR` | ❌ | D-04 |
| TC-25 | `5--3` | 8 | `ERROR` | ❌ | D-04 |
| TC-26 | `5/-1` | -5 | `ERROR` | ❌ | D-04 |
| TC-27 | `0*-1` | 0 | `ERROR` | ❌ | D-04 |

### 3. Deljenje nulom

| ID | Unos | Očekivani rezultat | Dobijeni rezultat | Status | Defekt |
|---|---|---|---|---|---|
| TC-28 | `5/0` | poruka o grešci | `Infinity` | ❌ | D-02 |
| TC-29 | `-5/0` | poruka o grešci | `-Infinity` | ❌ | D-02 |
| TC-30 | `0/0` | poruka o grešci | `NaN` | ❌ | D-02 |
| TC-31 | `5/0+1` | poruka o grešci | `Infinity` | ❌ | D-02 |
| TC-32 | `5/0-5/0` | poruka o grešci | `NaN` | ❌ | D-02 |

### 4. Nepotpuni izrazi

| ID | Unos | Očekivani rezultat | Dobijeni rezultat | Status | Defekt |
|---|---|---|---|---|---|
| TC-33 | prazan unos (samo Enter) | poruka o grešci | program se ruši: `StringIndexOutOfBoundsException` | ❌ | D-01 |
| TC-34 | `5+` | poruka o grešci | `5.0` | ❌ | D-03 |
| TC-35 | `5*` | poruka o grešci | `5.0` | ❌ | D-03 |
| TC-36 | `5/` | poruka o grešci | `5.0` | ❌ | D-03 |
| TC-37 | `2*3*` | poruka o grešci | `6.0` | ❌ | D-03 |
| TC-38 | `+` | poruka o grešci | `0.0` | ❌ | D-03 |
| TC-39 | `*` | poruka o grešci | `0.0` | ❌ | D-03 |
| TC-40 | `/` | poruka o grešci | `0.0` | ❌ | D-03 |
| TC-41 | `+-` | poruka o grešci | `0.0` | ❌ | D-03 |
| TC-42 | `*5` | poruka o grešci | `ERROR` | ✅ | |
| TC-43 | `5++3` | poruka o grešci | `ERROR` | ✅ | |
| TC-44 | `5**2` | poruka o grešci | `ERROR` | ✅ | |
| TC-45 | `5 5` | poruka o grešci | `ERROR` | ✅ | |
| TC-46 | samo razmak | poruka o grešci | `ERROR` | ✅ | |

### 5. Nedozvoljeni znakovi

| ID | Unos | Očekivani rezultat | Dobijeni rezultat | Status | Defekt |
|---|---|---|---|---|---|
| TC-47 | `abc` | poruka o grešci | `ERROR` | ✅ | |
| TC-48 | `a+b` | poruka o grešci | `ERROR` | ✅ | |
| TC-49 | `5x3` | poruka o grešci | `ERROR` | ✅ | |
| TC-50 | `2^3` | poruka o grešci | `ERROR` | ✅ | |
| TC-51 | `5%2` | poruka o grešci | `ERROR` | ✅ | |
| TC-52 | `5+3=` | poruka o grešci | `ERROR` | ✅ | |
| TC-53 | `1.2.3+1` | poruka o grešci | `ERROR` | ✅ | |
| TC-54 | `5d+2` | poruka o grešci | `7.0` | ❌ | D-05 |
| TC-55 | `5f*2` | poruka o grešci | `10.0` | ❌ | D-05 |
| TC-56 | `1e3+1` | poruka o grešci | `1001.0` | ❌ | D-05 |
| TC-57 | `NaN+1` | poruka o grešci | `NaN` | ❌ | D-05 |
| TC-58 | `Infinity+1` | poruka o grešci | `Infinity` | ❌ | D-05 |
| TC-59 | `(2+3)*4` | 20 | `ERROR` | ❌ | D-08 |
| TC-60 | `1,5+2` (decimalni zarez) | 3.5 | `ERROR` | ❌ | D-09 |

### 6. Tačnost i granične vrednosti

| ID | Unos | Očekivani rezultat | Dobijeni rezultat | Status | Defekt |
|---|---|---|---|---|---|
| TC-61 | `0.1+0.2` | 0.3 | `0.3` | ✅ | |
| TC-62 | `1.1+2.2` | 3.3 | `3.3000002` | ❌ | D-06 |
| TC-63 | `100-99.9` | 0.1 | `0.099998474` | ❌ | D-06 |
| TC-64 | `16777216+1` | 16777217 | `1.6777216E7` | ❌ | D-06, D-07 |
| TC-65 | `123456789+1` | 123456790 | `1.2345679E8` | ❌ | D-06, D-07 |
| TC-66 | `1000000-0.01` | 999999.99 | `1000000.0` | ❌ | D-06 |
| TC-67 | `1000000*1000000` | 1000000000000 | `1.0E12` | ❌ | D-07 |
| TC-68 | broj od 41 cifre `*10` | tačan rezultat ili poruka o prekoračenju | `Infinity` | ❌ | D-10 |

### 7. Rad programa (pokretanje, izlaz, tok unosa)

| ID | Koraci | Očekivani rezultat | Dobijeni rezultat | Status | Defekt |
|---|---|---|---|---|---|
| TC-69 | Pokrenuti program, uneti `exit` | program se završava bez greške | program se završava bez greške | ✅ | |
| TC-70 | Pokrenuti program, uneti `Exit` | program se završava | ispisuje `ERROR` i nastavlja sa radom | ❌ | D-11 |
| TC-71 | Programu proslediti više redova odjednom (preusmeren ulaz): `4+5`, `10+5*4+3`, `exit` | ispisuje `9.0`, `33.0` i završava se | ispisuje samo `9.0`, zatim se ruši: `NoSuchElementException` | ❌ | D-12 |
| TC-72 | Pokrenuti program, uneti `4+5`, zatim zatvoriti ulaz (Ctrl+D) | program se uredno završava | ruši se: `NoSuchElementException` | ❌ | D-12 |

## Pronađeni defekti i nedostaci

Ozbiljnost: **visoka** (rušenje ili pogrešan rezultat), **srednja** (neispravno ponašanje koje korisnik može zaobići), **niska** (upotrebljivost i izgled).

| ID | Ozbiljnost | Opis | Koraci za ponavljanje | Očekivano | Dobijeno |
|---|---|---|---|---|---|
| D-01 | Visoka | Prazan unos ruši program. | Pokrenuti program i pritisnuti Enter bez unosa. | Poruka o grešci, program nastavlja sa radom. | `StringIndexOutOfBoundsException: Index 0 out of bounds for length 0`, program se gasi. |
| D-02 | Visoka | Deljenje nulom nije obrađeno. | Uneti `5/0`, `-5/0` ili `0/0`. | Poruka da deljenje nulom nije dozvoljeno. | `Infinity`, `-Infinity`, odnosno `NaN`. |
| D-03 | Visoka | Nepotpun izraz se prihvata kao ispravan. Operator na kraju izraza se ignoriše, a izraz koji sadrži samo operator daje nulu. | Uneti `5+`, `2*3*`, `+` ili `*`. | Poruka o grešci. | `5.0`, `6.0`, `0.0`, `0.0`. |
| D-04 | Visoka | Negativan broj posle operatora nije podržan. | Uneti `5*-3` ili `5+-3`. | `-15`, odnosno `2`. | `ERROR`. Negativan broj radi samo na početku izraza (`-5+3`). |
| D-05 | Srednja | Prihvataju se izrazi koji sadrže slova i posebne vrednosti. | Uneti `5d+2`, `5f*2`, `1e3+1`, `NaN+1` ili `Infinity+1`. | Poruka o grešci. | `7.0`, `10.0`, `1001.0`, `NaN`, `Infinity`. |
| D-06 | Visoka | Netačni rezultati zbog male preciznosti. Od približno 8 značajnih cifara rezultat je pogrešan. | Uneti `1.1+2.2`, `100-99.9`, `16777216+1` ili `1000000-0.01`. | `3.3`, `0.1`, `16777217`, `999999.99`. | `3.3000002`, `0.099998474`, `1.6777216E7`, `1000000.0`. |
| D-07 | Niska | Format ispisa rezultata. Celi brojevi se ispisuju sa `.0`, a veliki brojevi u naučnoj notaciji. | Uneti `4+5` ili `1000000*1000000`. | `9`, odnosno `1000000000000`. | `9.0`, odnosno `1.0E12`. |
| D-08 | Srednja | Zagrade nisu podržane. | Uneti `(2+3)*4`. | `20`. | `ERROR`. |
| D-09 | Niska | Decimalni zarez nije podržan, prihvata se samo tačka. | Uneti `1,5+2`. | `3.5` ili jasna poruka da se koristi tačka. | `ERROR`. |
| D-10 | Srednja | Prekoračenje opsega se ne prijavljuje. | Uneti broj od 41 cifre pomnožen sa 10. | Tačan rezultat ili poruka o prekoračenju. | `Infinity`. Veoma mali brojevi se bez upozorenja zaokružuju na `0.0`. |
| D-11 | Niska | Komanda za izlaz razlikuje velika i mala slova i ne toleriše razmake. | Uneti `Exit` ili `exit` sa razmakom na kraju. | Program se završava. | Ispisuje `ERROR` i nastavlja sa radom. |
| D-12 | Srednja | Program ne radi ispravno kada ulaz nije tastatura i ne obrađuje kraj ulaza. | Proslediti programu fajl sa više izraza ili zatvoriti ulaz sa Ctrl+D. | Obrađuje sve redove i uredno se završava. | Obradi samo prvi red, zatim `NoSuchElementException: No line found`. |
| D-13 | Niska | Poruka o grešci nije informativna. | Uneti bilo koji neispravan izraz, npr. `abc` ili `5++3`. | Poruka koja objašnjava šta nije u redu. | Uvek samo `ERROR`, bez objašnjenja. |
| D-14 | Niska | Uputstvo za korisnika je nepotpuno. | Pokrenuti program. | Poruka navodi podržane operacije i primer izraza, i ponavlja se pre svakog unosa. | Poruka `Enter expression here (type 'exit' to quit):` ispisuje se samo jednom, bez podataka o podržanim operacijama. |

## Jedinični test

Jedinični test se nalazi u fajlu [CalculatorTest.java](CalculatorTest.java) (JUnit 5) i proverava metodu `Calculate`.

Metoda `Calculate` je privatna i rezultat ne vraća, već ga upisuje u statičko polje `finalResult`. Zato je test poziva preko refleksije, a zatim čita vrednost tog polja.

| Test | Ulaz (brojevi / operacije) | Odgovara izrazu | Očekivano | Dobijeno | Status |
|---|---|---|---|---|---|
| `calculateRespectsOperatorPriority` | 10, 5, 4, 3 / `+`, `*`, `+` | `10+5*4+3` | 33 | 33.0 | ✅ |
| `calculateAddsTwoNumbers` | 4, 5 / `+` | `4+5` | 9 | 9.0 | ✅ |
| `calculateDividesTwoNumbers` | 10, 4 / `/` | `10/4` | 2.5 | 2.5 | ✅ |
| `calculateCombinesAllFourOperations` | 20, 4, 5, 2 / `-`, `*`, `/` | `20-4*5/2` | 10 | 10.0 | ✅ |
| `calculateReturnsSingleNumberUnchanged` | 7 / bez operacija | `7` | 7 | 7.0 | ✅ |

Dobijene vrednosti su proverene pozivanjem metode `Calculate` sa istim ulazima na OpenJDK 21.

## Zapažanja

- Osnovna funkcionalnost radi ispravno: sve četiri operacije i prioritet množenja i deljenja nad sabiranjem i oduzimanjem daju tačne rezultate za uobičajene izraze, a operacije istog prioriteta se izvršavaju sleva nadesno.
- Razmaci oko brojeva i operatora se tolerišu (`5 + 3` daje `8.0`).
- Greške su grupisane u obradi ulaza: prazan unos, nepotpuni izrazi, negativni operandi i deljenje nulom. To je u skladu sa principom da se defekti grupišu u klastere.
- Metodu `Calculate` je teško jedinično testirati jer je privatna, ne vraća vrednost i koristi zajedničko statičko polje. Posle neispravnog izraza u tom polju ostaje rezultat prethodnog računanja.
- Program nema automatske testove; `CalculatorTest.java` je prvi.
- Preporuka za popravku po prioritetu: D-01, D-02, D-03, D-04 i D-06.
