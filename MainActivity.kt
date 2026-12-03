package uz.nur.assistant

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.hardware.camera2.CameraManager
import android.net.Uri
import android.os.Bundle
import android.provider.AlarmClock
import android.provider.ContactsContract
import android.provider.Settings
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private lateinit var tts: TextToSpeech
    private lateinit var status: TextView
    private var torchOn = false
    private val speechRequest = 41
    private val contactRequest = 42
    private val permissionRequest = 43
    private var pendingCommand = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 40, 28, 28)
        }
        val heading = TextView(this).apply {
            text = "NUR"
            textSize = 34f
            setTextColor(0xFF1769D2.toInt())
        }
        status = TextView(this).apply {
            text = "Assalomu alaykum! Men NURman. Mikrofon tugmasini bosing.\n\nEslatma: hozirgi sinov versiyasi gapni matnga aylantiradi, lekin gapiruvchining aynan siz ekaningizni biometrik tekshirmaydi."
            textSize = 18f
            setPadding(0, 18, 0, 18)
        }
        val listen = Button(this).apply {
            text = "🎙 NUR bilan gaplashish"
            setOnClickListener { startListening() }
        }
        val bubble = Button(this).apply {
            text = "Ekrandagi NUR belgisini yoqish"
            setOnClickListener { enableBubble() }
        }
        val help = Button(this).apply {
            text = "Buyruqlar ro‘yxati"
            setOnClickListener {
                say("Masalan: rasmga ol, video yoz, telefon qil, SMS yoz, fonarni yoq, Telegramni och, budilnik qo‘y. Eslatma: bu versiyada faqat sizning ovozingizni ajratib tanish hali yo‘q.")
            }
        }
        root.addView(heading); root.addView(status); root.addView(listen); root.addView(bubble); root.addView(help)
        setContentView(root)
    }

    override fun onInit(code: Int) {
        if (code == TextToSpeech.SUCCESS) {
            val result = tts.setLanguage(Locale("uz", "UZ"))
            tts.setSpeechRate(0.92f)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts.language = Locale("ru", "RU")
            }
        }
    }

    private fun say(message: String) {
        status.text = message
        if (::tts.isInitialized) tts.speak(message, TextToSpeech.QUEUE_FLUSH, null, "nur_speech")
    }

    private fun startListening() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.RECORD_AUDIO), permissionRequest)
            return
        }
        val i = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "uz-UZ")
            putExtra(RecognizerIntent.EXTRA_PROMPT, "NUR sizni tinglayapti")
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
        }
        try { startActivityForResult(i, speechRequest) }
        catch (_: Exception) { say("Ovoz tanish xizmati topilmadi. Telefon sozlamalarini tekshiring.") }
    }

    @Deprecated("Compatibility callback")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != RESULT_OK) return
        when (requestCode) {
            speechRequest -> {
                val phrase = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull().orEmpty()
                runCommand(phrase.lowercase(Locale.ROOT))
            }
            contactRequest -> {
                val uri = data?.data ?: return
                val cursor = contentResolver.query(uri, arrayOf(ContactsContract.CommonDataKinds.Phone.NUMBER), null, null, null)
                cursor?.use {
                    if (it.moveToFirst()) {
                        val number = it.getString(0)
                        say("Telefon terish oynasini ochyapman.")
                        startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number")))
                    } else say("Bu kontaktda telefon raqami yo‘q.")
                }
            }
        }
    }

    private fun runCommand(c: String) {
        when {
            c.contains("rasmga ol") || c.contains("kamera") || c.contains("suratga ol") -> {
                say("Kamerani ochyapman.")
                open(Intent("android.media.action.IMAGE_CAPTURE"))
            }
            c.contains("video qil") || c.contains("video ol") || c.contains("video yoz") -> {
                say("Video yozish kamerasini ochyapman.")
                open(Intent("android.media.action.VIDEO_CAPTURE"))
            }
            c.contains("telefon qil") || c.contains("qo'ng'iroq qil") || c.contains("qongiroq qil") -> {
                say("Kontaktni tanlang.")
                open(Intent(Intent.ACTION_PICK, ContactsContract.CommonDataKinds.Phone.CONTENT_URI), contactRequest)
            }
            c.contains("sms yoz") || c.contains("xabar yoz") || c.contains("sms yubor") -> {
                say("SMS oynasini ochyapman. Qabul qiluvchi va xabarni tekshirib yuboring.")
                open(Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:")))
            }
            c.contains("fonar") || c.contains("chiroq") -> toggleTorch()
            c.contains("budilnik") || c.contains("signal") -> {
                say("Budilnikni sozlash oynasini ochyapman.")
                open(Intent(AlarmClock.ACTION_SET_ALARM))
            }
            c.contains("wi-fi") || c.contains("wifi") -> {
                say("Wi-Fi sozlamalarini ochyapman.")
                open(Intent(Settings.ACTION_WIFI_SETTINGS))
            }
            c.contains("bluetooth") -> {
                say("Bluetooth sozlamalarini ochyapman.")
                open(Intent(Settings.ACTION_BLUETOOTH_SETTINGS))
            }
            c.contains("sozlama") -> {
                say("Telefon sozlamalarini ochyapman.")
                open(Intent(Settings.ACTION_SETTINGS))
            }
            c.contains("telegram") -> launchPackage("org.telegram.messenger", "Telegram o‘rnatilmagan.")
            c.contains("youtube") -> launchPackage("com.google.android.youtube", "YouTube o‘rnatilmagan.")
            c.contains("chrome") || c.contains("brauzer") -> launchPackage("com.android.chrome", "Chrome o‘rnatilmagan.")
            c.contains("galereya") || c.contains("rasmlar") -> open(Intent(Intent.ACTION_VIEW, android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI))
            else -> say("Bu buyruq hali mavjud emas. Buyruqlar ro‘yxatini ochishingiz mumkin.")
        }
    }

    private fun toggleTorch() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            pendingCommand = "torch"
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), permissionRequest)
            return
        }
        try {
            val manager = getSystemService(CAMERA_SERVICE) as CameraManager
            val cameraId = manager.cameraIdList.firstOrNull { manager.getCameraCharacteristics(it).get(android.hardware.camera2.CameraCharacteristics.FLASH_INFO_AVAILABLE) == true }
            if (cameraId == null) { say("Telefoningizda fonar topilmadi."); return }
            torchOn = !torchOn
            manager.setTorchMode(cameraId, torchOn)
            say(if (torchOn) "Fonar yoqildi." else "Fonar o‘chirildi.")
        } catch (_: Exception) { say("Fonarni boshqarib bo‘lmadi.") }
    }

    private fun launchPackage(pkg: String, error: String) {
        val i = packageManager.getLaunchIntentForPackage(pkg)
        if (i == null) say(error) else open(i)
    }

    private fun open(i: Intent, request: Int? = null) {
        try {
            if (request == null) startActivity(i) else startActivityForResult(i, request)
        } catch (_: Exception) { say("Bu amalni bajarib bo‘lmadi.") }
    }

    private fun enableBubble() {
        if (!Settings.canDrawOverlays(this)) {
            startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
        } else {
            startService(Intent(this, BubbleService::class.java))
            say("NUR belgisi yoqildi.")
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, results: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, results)
        if (requestCode == permissionRequest && results.isNotEmpty() && results[0] == PackageManager.PERMISSION_GRANTED) {
            if (pendingCommand == "torch") { pendingCommand = ""; toggleTorch() } else startListening()
        } else if (requestCode == permissionRequest) say("Ruxsat berilmadi.")
    }

    override fun onDestroy() {
        if (::tts.isInitialized) tts.shutdown()
        super.onDestroy()
    }
}
