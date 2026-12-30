# KOD AMAZON — DELIVERED AMAZON

Natywna aplikacja Android z iluzją dostawy przesyłki przez magiczne drzwi na dłoni widza.

## Funkcje
- Podgląd na żywo z tylnej kamery (CameraX).
- Dotknięcie ekranu ustawia punkt pokazu — tryb ręczny.
- Animacja magicznych drzwi, kota, paczki i finałowego napisu DELIVERED BY AMAZON.
- Pokaz działa lokalnie; bez logowania i bez internetu.

## Uruchomienie
Otwórz projekt w Android Studio i uruchom moduł app na Androidzie 8.0 (API 26) lub nowszym. Przy pierwszym uruchomieniu zaakceptuj dostęp do kamery.

## Sterowanie
Dotknij podglądu, aby ustawić miejsce iluzji. Naciśnij START, aby uruchomić pokaz.

## Status prototypu
To jest szkielet aplikacji z ręcznym pozycjonowaniem efektu. Automatyczne wykrywanie dłoni i śledzenie punktów dłoni nie jest jeszcze zaimplementowane. Nie deklarujemy testów na fizycznych urządzeniach ani gotowego APK.

## Budowanie
Workflow GitHub Actions buduje debug APK po pushu do main i udostępnia go jako artefakt.
