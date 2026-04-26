# Qo'llanma App — Arab tili (A2)

B.Z.Daminov muallifligidagi **"Arab tili"** o'quv qo'llanmasi (60220100-Dinshunoslik talabalari uchun A2 darajasi, tinglab tushunish matnlari bo'yicha) asosida tayyorlangan Android ilova.

## 📱 Imkoniyatlar

- 9 ta mavzu, har biri alohida ekranda
- Har bir mavzu uchun:
  - **Nazariy qism** — qisqa tushuntirish
  - **Misollar/Lug'at** — arabcha so'z + o'zbekcha tarjima
  - **Audio mashqlar** — tinglash, takrorlash, tezlik nazorati (0.5x – 1.5x)
  - **Yozma mashqlar** — test, bo'sh joyni to'ldirish, tarjima qilish, yozish
- Javoblarni avtomatik tekshirish
- O'zbekcha interfeys
- Arab matnlari to'g'ri RTL yo'nalishida ko'rsatiladi

## 🛠 Texnologiyalar

- **Til**: Kotlin
- **UI**: Jetpack Compose + Material 3
- **Navigatsiya**: Navigation Compose
- **Ma'lumotlar**: JSON (assets/) + kotlinx.serialization
- **Audio**: Android `MediaPlayer`
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34

## 📁 Loyiha tuzilmasi

```
QollanmaApp/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/qollanma/
│       │   ├── MainActivity.kt
│       │   ├── data/
│       │   │   ├── Models.kt
│       │   │   └── DataRepository.kt
│       │   ├── audio/
│       │   │   └── AudioPlayer.kt
│       │   ├── navigation/
│       │   │   └── NavGraph.kt
│       │   └── ui/
│       │       ├── theme/  (Color, Type, Theme)
│       │       └── screens/ (Home, Topic, AudioExercise, TextExercise)
│       ├── assets/
│       │   ├── topics.json
│       │   ├── topic_1.json ... topic_9.json
│       │   └── audio/
│       │       ├── topic_1/ (word_1.mp3, ex_1.mp3, ...)
│       │       └── ...
│       └── res/
└── README.md
```

## 🚀 Ishga tushirish

1. **Android Studio'da oching**:
   - File → Open → `QollanmaApp` papkasini tanlang
   - Gradle sync tugashini kuting

2. **Audio fayllarni qo'shing**:
   - `app/src/main/assets/audio/topic_1/` ichiga `word_1.mp3`, `word_2.mp3`, ... `ex_1.mp3` fayllarini joylang
   - Har bir mavzu uchun shu kabi qiling
   - Fayl nomlari `topic_X.json` ichida ko'rsatilgan
   - Audio yo'q bo'lsa ham ilova ishlaydi (faqat eshitish ishlamaydi)

3. **Run** (Shift+F10) — emulator yoki real qurilmada ishga tushiring.

## 📝 Mazmunni kengaytirish

Yangi so'z yoki mashq qo'shish uchun mos `topic_X.json` faylni tahrirlang:

```json
{
  "examples": [
    { "text": "ARAB_SO'Z", "translation": "TARJIMA", "audio": "audio/topic_1/word_X.mp3" }
  ],
  "audioExercises": [
    { "id": 1, "text": "ARAB_MATN", "audio": "audio/topic_1/ex_X.mp3", "task": "Topshiriq" }
  ],
  "textExercises": [
    {
      "id": 1,
      "type": "multiple_choice",
      "question": "Savol matni",
      "answer": "To'g'ri javob",
      "options": ["A", "B", "C", "D"],
      "hint": "Maslahat (ixtiyoriy)"
    }
  ]
}
```

### Mashq turlari (`type` qiymati)

| Tur               | Tavsif                          |
|-------------------|---------------------------------|
| `multiple_choice` | Test (4 variantli)              |
| `fill_blank`      | Bo'sh joyni to'ldirish          |
| `translate`       | Tarjima qilish                  |
| `write`           | Yozma javob                     |

## 📚 9 ta mavzu

1. **Sinfda** — sinf, qalam, doska, talaba...
2. **Uy va xonalar** — yotoqxona, oshxona, mehmonxona...
3. **Oila va mehmonlar** — ota, ona, mehmon, qiz/o'g'il bola...
4. **Kasblar va qarindoshlar** — o'qituvchi, shifokor, amaki...
5. **Restoran va taom** — restoran, ofitsiant, nonushta, tushlik...
6. **Tabiat va hayvonlar** — dehqon, eshak, sher, dala...
7. **Kundalik hayot va namoz** — uyg'onmoq, tahorat, namoz, dars...
8. **Sayohat** — aeroport, samolyot, viza, ta'til...
9. **Sahobalar** — sahobalar, xalifa, mo'minlar amiri...

## ⚠️ Eslatma

- JSON ichidagi arab matnlari qo'llanmadagi mazmunga muvofiq tayyorlangan, ammo to'liq tekshirish va qo'shimchalar talab qilinadi.
- PDF'dagi har bir audio QR-kod yordamida olingan asl audio fayllar — ularni `assets/audio/topic_X/` ga joylashtiring.
- Ilovani Play Store'ga chiqarishdan oldin `applicationId` va litsenziya hujjatlarini muallif bilan kelishib oling.

## 👤 Asl muallif

**B.Z.Daminov**
O'zbekiston xalqaro islom akademiyasi
Arab tili va adabiyoti "al-Azhar" kafedrasi katta o'qituvchisi
© B.Daminov, 2025
