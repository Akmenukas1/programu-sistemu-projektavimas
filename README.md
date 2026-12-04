# Pajamų ir išlaidų sekimo sistema
Kodo paleidimui reikia:
- Apache Maven 3.10.2 
- Oracle OpenJDK 27

## Projekto paleidimo komandos

| Komanda | Aprašymas |
|---|---|
| `git clone https://github.com/Akmenukas1/programu-sistemu-projektavimas.git` | Projekto atsisiuntimas |
| `mvn clean` | Ankstesnių kompiliavimo rezultatų pašalinimas |
| `mvn compile` | Projekto kompiliavimas |
| `mvn javafx:run` | JavaFX programos paleidimas |
| `mvn test` | Automatinių testų vykdymas |


## Programos veikimas

- Paleidus programą atsidaro pradinis langas. Jame galima pasirinkti prisijungti su vienu iš dviejų vartotojų.
- Pasirinkus naudotoją, programa parodo naudotojui priklausančius duomenis.
- Suteikiama galimybė pridėti, redaguoti ir ištrinti naudotojui priklausančius įrašus.

## Įrašų generavimas

Generuojant naujus įrašus privaloma įvesti:
1. Pavadinimą
2. Tipą
3. Periodiškumą
4. Jei pasirinktas kitoks nei Vienkartinis periodiškumas - Pabaigos datą
5. Sumą

Pavyzdiniai duomenys:
- Pavadinimas: Maistas
- Tipas: Išlaidos
- Periodiškumas: kartą per mėn.
- Pabaigos data: 2027-03-30
- Suma: 100
- Kategorija: *Nenurodyta*