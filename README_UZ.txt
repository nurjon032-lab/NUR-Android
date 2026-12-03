NUR — ANDROID SINOV LOYIHASI

BU NIMA?
Bu Android Studio loyihasi. Tayyor APK emas. GitHub Actions orqali bulutda
APK yig'ish uchun .github/workflows/android-apk.yml fayli qo'shilgan.

HOZIR ISHLAYDIGAN FUNKSIYALAR
- O'zbekcha ovozli buyruqni Android Speech Recognizer orqali matnga aylantirish.
- Telefonning TTS xizmati orqali javob berish (uz-UZ mavjud bo'lmasa, ru-RU zaxira).
- Kamera va video ilovasini ochish.
- Kontakt tanlab, qo'ng'iroq terish oynasini ochish.
- SMS yozish oynasini ochish.
- Fonarni yoqish/o'chirish.
- Budilnik, Wi-Fi, Bluetooth va umumiy sozlamalarni ochish.
- Telegram, YouTube, Chrome va galereyani ochish.
- Ruxsat berilganda ekranda suzuvchi NUR belgisi.

MUHIM CHEKLOVLAR — ILTIMOS O'QING
1. Bu versiya gapni taniydi, ammo gapiruvchining aynan siz ekaningizni
   biometrik tarzda aniqlamaydi. Android SpeechRecognizer odatda speaker
   identity bermaydi. Shu sabab hozircha "faqat mening ovozim" talabi
   bajarilgan deb hisoblamang.
2. Haqiqiy speaker verification uchun alohida speaker-embedding modeli,
   audio yozib olish/taqqoslash, shovqin sinovlari va spoofingga qarshi
   tekshiruv kerak. Oddiy ovoz balandligi yoki tembr o'xshashligi xavfsiz
   autentifikatsiya emas.
3. Bank/karta ma'lumotlariga ruxsat so'ralmaydi.
4. Kiruvchi SMS'larni avtomatik o'qish ushbu sinov versiyasiga kiritilmagan.
   Bu OTP va shaxsiy xabarlarni oshkor qilishi mumkin.
5. Qo'ng'iroq va SMS yuborish foydalanuvchi tasdig'i bilan tizim oynasida
   bajariladi.
6. "NUR" wake-word, ekran o'chiq holatda doimiy tinglash va to'liq offline
   nutqni tushunish hozircha mavjud emas. Android batareya/maxfiylik
   cheklovlari ham bor.
7. Loyihani ushbu muhitda Android SDK bilan yig'ib, haqiqiy telefonda
   sinash imkoni bo'lmadi. GitHub Actions build natijasi ham qurilmada
   tekshirilishi kerak.

TELEFONDAN APK YIG'ISH (KOMPYUTERSIZ)
1. GitHub akkaunt oching va brauzerda github.com saytiga kiring.
2. New repository orqali yangi repository yarating (masalan, NUR-Android).
3. ZIP ichidagi fayllarni ochib repository'ga yuklang. Yashirin .github
   papkasi ham yuklanganiga ishonch hosil qiling.
4. Repository ichida Actions bo'limiga o'ting.
5. "Build NUR APK" workflow'ini tanlab, Run workflow tugmasini bosing.
6. Yig'ish tugagach, workflow sahifasidagi Artifacts bo'limidan
   NUR-debug-APK faylini yuklab oling.
7. APK'ni oching. Android so'rasa, brauzer yoki fayl menejeriga
   "noma'lum ilovalarni o'rnatish" ruxsatini faqat shu o'rnatish uchun bering.
   Faqat o'zingiz yaratgan build'ni o'rnating.

ANDROID STUDIO ORQALI YIG'ISH
- Loyihani Android Studio'da oching.
- Gradle sync tugashini kuting.
- Build > Build Bundle(s) / APK(s) > Build APK(s) ni tanlang.
- APK: app/build/outputs/apk/debug/app-debug.apk

SINOV BUYRUQLARI
- "Telegramni och"
- "YouTube ni och"
- "Chrome ni och"
- "Fonarni yoq"
- "Fonarni o'chir"
- "Kamerani och" yoki "rasmga ol"
- "video yoz"
- "telefon qil"
- "SMS yoz"
- "budilnik qo'y"
- "Wi-Fi sozlamalari"
- "Bluetooth sozlamalari"

XAVFSIZLIK
APK faqat o'zingiz ishonadigan manbadan oling. Ilova so'ragan ruxsatlarni
ko'rib chiqing. Bank ilovalari, karta ma'lumotlari yoki OTP'larni NUR'ga
bermang.
