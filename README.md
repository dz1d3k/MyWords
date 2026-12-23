# MeTalk

Prosta aplikacja do komunikacji wspomagającej (AAC) dla niemówiących dzieci.
Dziecko przewija listę dużych obrazków ze słowami – po dotknięciu telefon mówi słowo po polsku.

Działa w przeglądarce (iPhone – Safari, Android – Chrome), po dodaniu do ekranu
początkowego wygląda jak zwykła aplikacja i działa także bez internetu.

## Jak używać

- **Logowanie** – po uruchomieniu wybierz użytkownika z listy i dotknij **Zaloguj** (ostatni użytkownik jest już wybrany).
  Na dole listy jest **➕ Dodaj nowego użytkownika** – wpisz imię i **Zapisz**.
  Każdy użytkownik ma własne: ulubione, język, głos, tempo mowy i pasek zdania – zapisywane automatycznie.
  To profile na tym telefonie (bez haseł); nie przenoszą się na inne urządzenia.
  **⏻** (czerwony) w górnym pasku wylogowuje – aplikacja pokazuje liczbę 100–999 **zapisaną słownie**
  (np. „sześćset dwadzieścia jeden”), trzeba wpisać ją cyframi (621) i dotknąć **Wyloguj**
  (błędna liczba: „Błędna liczba.”). Duży **Cofnij** wraca do aplikacji.
- **✏️ Tryb edycji** (od 0.35) – na ekranie logowania wybierz użytkownika, dotknij **✏️ Tryb edycji** i przejdź ten sam
  test z liczbą słownie. Zmiany dotyczą tylko tego użytkownika na tym telefonie i **aktualizacje słownika ich nie kasują**.
  - przy każdym kafelku i kategorii jest **✏️**: zmiana tekstu (to mówi aplikacja), **📷 zdjęcie z telefonu**
    (galeria lub aparat; przycinane do kwadratu, ok. 10 KB), **↩️ Przywróć oryginał**, **✂️ Wytnij**, **📋 Kopiuj** (kafelki),
    **🗑️ Usuń** – kafelki i kategorie ze słownika są tylko ukrywane (w edycji wyszarzone 🚫, można **♻️ Przywróć**),
    własne są usuwane na stałe,
  - po Wytnij/Kopiuj na żółtym pasku u góry jest **Wklej tutaj** – wkleja do otwartej kategorii
    (kategorię można wkleić też na ekranie startowym),
  - na końcu listy: **➕ Dodaj kafelek** i **➕ Dodaj kategorię** (tekst, emoji, zdjęcie),
  - **Zakończ edycję** na pasku – powrót do zwykłego używania (dalej zalogowany).
- **Usuwanie użytkownika** – na ekranie logowania wybierz użytkownika i dotknij **Usuń użytkownika**.
  Trzeba przepisać dokładnie jego nazwę z dopisanym **12** na końcu (np. Jan → `Jan12`, wielkość liter ma znaczenie).
  Błędny wpis jest kasowany i pojawia się „Błędnie wpisana wartość.”; **Cofnij** wraca do logowania.
  Usunięcie kasuje wszystkie ustawienia tego użytkownika na tym telefonie.

- **Ekran startowy** – na górze kafelek **⭐ Ulubione**, pod nim kategorie (Potrzeby, Jedzenie…). Dotknięcie otwiera kategorię i mówi jej nazwę.
- **Słowo** – dotknięcie wypowiada słowo i dokłada jego obrazek na **pasek zdania** u góry (do 30 ostatnich).
- **Pasek zdania:**
  - dotknięcie obrazka na pasku – powtarza słowo i je podświetla; ponowne dotknięcie podświetlonego – powtarza i gasi podświetlenie,
  - **✖️** – usuwa podświetlony obrazek; gdy nic nie jest podświetlone – czyści cały pasek,
  - **▶️** – czyta wszystko; gdy coś jest podświetlone – od podświetlonego do końca,
  - **‹ ›** – przewijanie, gdy obrazków jest więcej niż miejsca,
  - powrót na ekran startowy gasi podświetlenie; kategorie nie trafiają na pasek.
- **⬅️** – poziom wyżej (np. z Zupy do Jedzenia; systemowy Wstecz na Androidzie działa tak samo). **🏠** – od razu ekran startowy.
- **☆ / ★** – dodaje / usuwa słowo lub kategorię z ulubionych (gwiazdka nie mówi). Ulubione są na górze każdej listy –
  kolejność zmienia się przy następnym otwarciu ekranu, nie od razu (żeby kafelek nie uciekał spod palca).
  **⭐** u góry albo kafelek „Ulubione” pokazuje wszystkie ulubione.
- **Kolejność w kategorii:** najpierw ulubione (podkategorie, słowa), potem reszta (podkategorie, słowa).
  „Inna …/Inne …” (emoji z `❓`) jest zawsze na końcu swojej grupy: ulubione „Inne” – na końcu ulubionych,
  pozostałe „Inne” – na samym końcu kategorii. Kolejność reszty można zmienić w trybie edycji (niżej).
- **Kolejność ulubionych:** nowo dodane ulubione jest zawsze na górze. Gdy włączone (domyślnie) „⭐ Ulubione:
  najczęściej wybierane na górze”, ulubione słowa układają się same wg tego, jak często są wybierane – nowe
  ulubione startuje na górze i zjeżdża niżej dopiero, gdy inne są wybierane częściej. Wyłączone – zostaje
  kolejność dodawania (najnowsze na górze), którą można zmienić przeciąganiem w trybie edycji na ekranie Ulubione.
- **Tryb edycji – przesuwanie:** przytrzymaj kafelek (ok. pół sekundy), aż się „uniesie”, i przeciągnij w nowe
  miejsce; przy górnej/dolnej krawędzi lista sama się przewija. Działa na ekranie startowym, w kategoriach
  i w Ulubionych. W trybie edycji widać samą kolejność (bez ulubionych na górze); kolejność zapisuje się dla
  każdego użytkownika osobno.
- **⚙️ Ustawienia** (tylko na ekranie logowania, dla wybranego użytkownika): **głos żeński albo męski** (aplikacja sama bierze
  najlepszy głos tej płci, który działa bez internetu), język, tempo, głośność, wysokość głosu, test.
  **👨 Głos męski** jest zawsze do wyboru. Gdy telefon nie ma męskiego głosu w danym języku, aplikacja obniża
  ten głos, który jest (dopisek „(obniżony)”) – brzmi sztuczniej niż prawdziwy męski głos. Prawdziwy męski głos
  na Androidzie: Ustawienia telefonu → Zamiana tekstu na mowę → silnik Google → Zainstaluj dane głosowe → Polski
  (tam można odsłuchać głosy – część z nich jest męska). Aplikacja rozpoznaje głosy Google, Samsung, Apple i Microsoft.

## Instalacja na iPhonie

1. Otwórz adres aplikacji w **Safari** (nie w Chrome – na iPhonie tylko Safari dodaje aplikacje poprawnie).
2. Dotknij **Udostępnij** (kwadrat ze strzałką w górę).
3. Wybierz **Do ekranu początkowego** → **Dodaj**.
4. Uruchom „MeTalk” z ikony. Przy pierwszym uruchomieniu musi być internet – potem działa offline.
5. Sprawdź, czy przełącznik wyciszenia (z boku telefonu) nie jest włączony – wyciszony iPhone może nie mówić.

**Lepszy głos:** Ustawienia → Dostępność → Treść mówiona → Głosy → Polski → pobierz głos
„Premium” lub „Rozszerzony”. Aplikacja sama go użyje dla wybranej płci głosu.

## Instalacja na Androidzie

1. Otwórz adres aplikacji w **Chrome**.
2. Menu **⋮** → **Dodaj do ekranu głównego** (lub **Zainstaluj aplikację**).
3. Uruchom z ikony. Pierwsze uruchomienie z internetem, potem działa offline.

**Głos polski:** Ustawienia → Zamiana tekstu na mowę (zwykle w: Ułatwienia dostępu) →
silnik Google → zainstaluj dane głosowe dla języka polskiego.

## Języki

Język zmienia się w **⚙️ Ustawieniach** (ekran logowania → wybierz użytkownika → Ustawienia → **🌐 Język**):
🇵🇱 Polski albo 🇺🇸 English. Zmienia słowa, napisy i głos tego użytkownika; napisy i lista głosów zmieniają się od razu,
słowa – po zalogowaniu. Na ekranie startowym nie ma wyboru języka, żeby dziecko nie przełączyło go przypadkiem.
Wybór jest zapamiętywany. Głos w Ustawieniach wybiera się osobno dla każdego języka.

Słowa angielskie są w `dictionary/vocabulary.en.json` (ten sam format, `"language": "en-US"`, te same `id` kategorii i obrazki).
Dodając słowo po polsku, dodaj je też w pliku angielskim, w tym samym miejscu.

## Jak zmieniać słowa

**Słownik jest oddzielony od aplikacji** – wszystko, co dotyczy słów, jest w folderze [`dictionary/`](dictionary):

- [`dictionary/vocabulary.json`](dictionary/vocabulary.json) – słowa po polsku,
- [`dictionary/vocabulary.en.json`](dictionary/vocabulary.en.json) – słowa po angielsku,
- `dictionary/images/` – obrazki do słów i kategorii.

Format pliku słów:

```json
{
  "version": 1,
  "dictionaryVersion": "1.04",
  "language": "pl-PL",
  "categories": [
    {
      "id": "jedzenie",
      "emoji": "🍽️",
      "name": "Jedzenie",
      "color": "#FFE0B2",
      "words": [
        { "id": "chleb", "emoji": "🍞", "text": "Chleb" }
      ]
    }
  ]
}
```

- Nowe słowo: dopisz `{ "id": "…", "emoji": "…", "text": "…" }` do listy `words` w wybranej kategorii –
  w pliku polskim i angielskim, w tym samym miejscu i z **tym samym `id`**.
- `id` słowa: nowe, niepowtarzalne w całym słowniku (małe litery, cyfry i myślniki, np. `pociag-zabawka`).
  Po nim są zapamiętywane ulubione, więc **`id` raz nadanego słowa nigdy się nie zmienia** – zmieniaj spokojnie
  `text`, `emoji` czy obrazek. Dwa słowa mogą mieć ten sam napis, ale nigdy to samo `id`.
- `"formerly": ["napis"]` – ulubione zapisane jeszcze po napisie (wersje aplikacji do 0.29) przechodzą na to słowo,
  a nie na inne słowo o tym samym napisie. Dopisz je, gdy zmieniasz napis słowa (w każdym języku jego dawny napis)
  albo gdy dodajesz nowe słowo o napisie, który już był: np. pociąg w Zabawkach ma `"formerly": ["Pociąg"]`,
  więc stara gwiazdka „Pociąg” zostaje przy zabawce, a nie przechodzi na nowy „Pociąg” w Miejscach.
- Nowa kategoria: dodaj obiekt do `categories` z unikalnym `id` (małe litery, bez polskich znaków i spacji).
- Podkategorie: kategoria może mieć własne pole `"categories": [ … ]` z kategoriami w tym samym formacie
  (tak jest zrobione Jedzenie → Obiad, Zupa, Przekąski, Owoce i warzywa). Pole `words` musi być zawsze (może być `[]`).
- „Inny …”: ostatnie słowo w kategorii ma emoji kategorii z `❓` na końcu, np. `{ "emoji": "🍲❓", "text": "Inna zupa" }` –
  aplikacja pokazuje wtedy emoji z małym znakiem zapytania.
- Kolor: jasny kolor w zapisie `#RRGGBB` (tekst na kafelku jest czarny).
- Obrazek zamiast emoji (opcjonalnie): wrzuć plik do `dictionary/images/` i dodaj do słowa (albo kategorii) pole
  `"image": "images/nazwa.svg"` – ścieżka jest **względem pliku słów** (może być też `.png`/`.jpg`, najlepiej kwadratowy).
  Pole `emoji` zostaw – jest używane, gdy obrazka brak. Nic więcej nie trzeba: obrazek sam trafi do pamięci offline.
- Pilnuj przecinków i cudzysłowów – błąd w pliku = aplikacja nie wczyta słów.
- Sprawdzenie: `npm run check:dict` – poprawny JSON, każde słowo ma unikalne `id`, PL i EN mają ten sam układ,
  obrazki istnieją. `npm run build:web` (i build Androida) robi to samo i przerywa się przy błędzie.

**Są dwie niezależne wersje:**

- **Wersja słownika** – pole `"dictionaryVersion"` w obu plikach słów (np. `"1.04"` → `"1.05"`).
  Zmieniasz **tylko słowa lub obrazki** → podbijasz tylko tę wersję. Wersji aplikacji nie ruszasz.
  Pole `"version": 1` to numer *formatu* pliku – nie zmieniaj go.
- **Wersja aplikacji** – `version.js` (np. `'0.19'` → `'0.20'`). Podbijasz ją **tylko** przy zmianie kodu
  lub wyglądu aplikacji (pliki poza folderem `dictionary/`).

Obie wersje widać na dole ekranu logowania – tak sprawdzisz, czy telefon ma już nowość.

- Nowy **słownik** (słowa, obrazki) pojawia się przy **najbliższym** otwarciu aplikacji z internetem.
  Bez internetu aplikacja używa ostatnio pobranego słownika.
- Nowa **wersja aplikacji** pojawia się przy **drugim** otwarciu (pierwsze pobiera ją w tle).
- **Aplikacja Android** ma słownik w paczce APK, ale sama sprawdza słownik na stronie
  (`https://dz1d3k.github.io/MyWords/dictionary/…`): przy starcie i potem co 6 godzin, gdy jest internet.
  Gdy `dictionaryVersion` tam jest wyższa, pobiera **oba** języki i **wszystkie** obrazki, zapisuje w telefonie
  i pokazuje nowe słowa po powrocie na ekran startowy (żeby kafelek nie zmienił się dziecku pod palcem).
  Dalej działa bez internetu. Starszy słownik, słownik bez `id` słów albo błąd pobierania – zostaje obecny.
  Czyli: nowe słowa trafiają na telefony, gdy zmiana słownika jest na gałęzi `main` na GitHubie
  (GitHub Pages odświeża się do ~10 minut). Nowy APK potrzebny jest tylko przy zmianie kodu aplikacji.

Aplikacja Flutter ma wczytywać ten sam plik `dictionary/vocabulary.json` (obrazki: ścieżka z pola `image`
względem tego pliku) – nie zmieniaj jego struktury.

## Pliki

| Plik | Co to jest |
|---|---|
| `index.html`, `style.css`, `app.js` | aplikacja |
| `version.js` | wersja aplikacji |
| `dictionary/` | **słownik**: pliki słów (PL, EN) i obrazki – niezależny od aplikacji |
| `manifest.webmanifest` | opis aplikacji dla telefonu (nazwa, ikona) |
| `sw.js` | tryb offline (service worker) |
| `icons/` | ikona SVG i wygenerowane z niej PNG 180/192/512 |

Uruchomienie lokalne: `python3 -m http.server` w katalogu repo i otwórz http://localhost:8000.
