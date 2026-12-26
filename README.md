# Horton ABC – Android app

Ingyenes, reklámmentes betű- és számtanuló alkalmazás kisiskolásoknak és óvodásoknak.
Nincs reklám, nincs követés, minden adat a készüléken marad.

📣 **Hírek és új verziók a Facebookon:** [Horton 100 Gaming Tech](https://www.facebook.com/profile.php?id=61552259891042)

## Mappák
- `www/index.html` – maga az alkalmazás (ezt kell lecserélni, ha új verzió készül)
- `android/` – az Android-projekt (Capacitor 8)
- `docs/privacy.html` – adatvédelmi nyilatkozat (GitHub Pages-en publikálva)
- `.github/workflows/android.yml` – automatikus építés a GitHub szerverein

## 1. Teszt APK a telefonra
1. Minden feltöltés után a repó **Actions** fülén elindul az „Android app” folyamat (kb. 5–8 perc).
2. Ha zöld pipa lett, nyisd meg, és lent az **Artifacts** résznél töltsd le: `betukartyak-teszt-apk`.
3. A letöltött zipben lévő `app-debug.apk`-t nyisd meg a telefonon → engedélyezd az ismeretlen forrásból telepítést → Telepítés.

## 2. Google Play csomag (aláírt AAB)
1. **Settings → Secrets and variables → Actions → New repository secret** alatt vedd fel a négy titkot
   (`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) – a külön kapott kulcscsomag `GITHUB_TITKOK.txt` fájlja szerint.
2. Az **Actions → Android app → Run workflow** gombbal futtasd újra.
3. Az Artifacts között megjelenik a `betukartyak-play-aab` – ezt kell feltölteni a Play Console-ba.

A kulcsfájlt (`upload.jks`) soha ne töltsd fel a repóba!

## 3. Adatvédelmi nyilatkozat publikálása
**Settings → Pages → Source: Deploy from a branch → Branch: `main`, mappa: `/docs` → Save.**
A cím: `https://<felhasználónév>.github.io/<repó>/privacy.html` – ezt kell megadni a Play Console-ban.
Előtte a `docs/privacy.html`-ben írd át a `[FEJLESZTŐ NEVE]` és `[KAPCSOLATI E-MAIL]` helyeket.

## Csomagnév
`hu.horton100.abc` – az első Play-feltöltés után **nem változtatható**.

## Új verzió
Cseréld a `www/index.html`-t, és töltsd fel. A verziószám automatikusan nő (`VERSION_CODE` = az Actions futás száma).

## Hangfelvételek – minden jog fenntartva
A `www/index.html`-be ágyazott hangfelvételeket (Horton mesehangja és a természetes hang) Szilvási Dávid készítette, és az ő hangját rögzítik. A felvételek szerzői jogi és személyiségi jogi (Ptk. 2:48. §) védelem alatt állnak. **Kizárólag a Horton ABC alkalmazásban használhatók.** A szerző írásos engedélye nélkül tilos kimásolni, más alkalmazásban vagy műben felhasználni, terjeszteni, átdolgozni, valamint MI-modell tanítására, hangklónozásra vagy hangszintézisre használni. A forráskódra vonatkozó bármely licenc a hangfelvételekre nem terjed ki.

*Voice recordings: © Dávid Szilvási, all rights reserved. They may only be used within the Horton ABC app; extraction, reuse in other apps or works, redistribution, AI training and voice cloning are prohibited without written permission.*
