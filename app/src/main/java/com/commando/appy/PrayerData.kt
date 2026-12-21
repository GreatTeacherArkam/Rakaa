package com.commando.appy

import android.content.Context
import android.content.SharedPreferences

enum class SalatType(val totalRakaat: Int, val maxSajda: Int) {
    FAJR(2, 4),
    DHUHR(4, 8),
    ASR(4, 8),
    MAGHRIB(3, 6),
    ISHA(4, 8),
    FREE(0, Int.MAX_VALUE)
}

enum class PrayerStep {
    SUJOOD,
    STANDING,
    TASHAHHUD_AND_STAND,
    FINAL_TASHAHHUD
}

/**
 * Determines what the user should do next based on the current sajda count
 * and the selected prayer (salat).
 *
 * Pattern:
 * - 0, 1: Sujood (rainbow border + sajed icon)
 * - 2: Standing up to pray (qiyam)
 * - 3: Sujood (rainbow border + sajed icon)
 * - 4: If Fajr (2 rakaat) -> Final Tashahhud; else -> Middle Tashahhud (rakaa 2) + Standing
 * - 5: Sujood (rainbow border + sajed icon)
 * - 6: If Maghrib (3 rakaat) -> Final Tashahhud; else -> Standing for next rakaa
 * - 7: Sujood (rainbow border + sajed icon)
 * - 8: Final Tashahhud
 * - For FREE mode, repeats the 4-sajda cycle with tashahhud at every 4th sajda.
 */
fun getPrayerStep(sajda: Int, salat: SalatType): PrayerStep {
    if (sajda <= 0) return PrayerStep.SUJOOD
    if (salat != SalatType.FREE && sajda >= salat.maxSajda) {
        return PrayerStep.FINAL_TASHAHHUD
    }
    return when {
        sajda % 2 == 1 -> PrayerStep.SUJOOD
        sajda % 4 == 0 -> PrayerStep.TASHAHHUD_AND_STAND
        else -> PrayerStep.STANDING
    }
}

enum class AppLanguage(val code: String, val nativeName: String) {
    AR("ar", "العربية"),
    EN("en", "English"),
    ZH("zh", "中文"),
    HI("hi", "हिन्दी"),
    ES("es", "Español"),
    FR("fr", "Français"),
    BN("bn", "বাংলা"),
    PT("pt", "Português"),
    RU("ru", "Русский"),
    UR("ur", "اردو");

    val isRtl: Boolean
        get() = this == AR || this == UR
}

data class AppStrings(
    val rakaaCount: (Int) -> String,
    val addSajda: (Int) -> String,
    val clear: String,
    val settings: String,
    val chooseSalat: String,
    val language: String,
    val fontSize: String,
    val close: String,
    val showInstructions: String,
    val stepSujood: String,
    val stepStanding: String,
    val stepTashahhudAndStand: String,
    val stepFinalTashahhud: String,
    val salatName: (SalatType) -> String
)

fun stringsFor(lang: AppLanguage): AppStrings = when (lang) {
    AppLanguage.AR -> AppStrings(
        rakaaCount = { "عدد الركعات $it" },
        addSajda = { "أضف سجدة $it" },
        clear = "مسح",
        settings = "الإعدادات",
        chooseSalat = "اختر الصلاة",
        language = "اللغة",
        fontSize = "حجم الخط",
        close = "إغلاق",
        showInstructions = "إظهار التعليمات",
        stepSujood = "اسجد",
        stepStanding = "قم الآن",
        stepTashahhudAndStand = "تشهد وقم",
        stepFinalTashahhud = "التشهد الأخير",
        salatName = {
            when (it) {
                SalatType.FAJR -> "الفجر (٢)"
                SalatType.DHUHR -> "الظهر (٤)"
                SalatType.ASR -> "العصر (٤)"
                SalatType.MAGHRIB -> "المغرب (٣)"
                SalatType.ISHA -> "العشاء (٤)"
                SalatType.FREE -> "حر"
            }
        }
    )
    AppLanguage.EN -> AppStrings(
        rakaaCount = { "Rakaat: $it" },
        addSajda = { "Add Sajda $it" },
        clear = "Clear",
        settings = "Settings",
        chooseSalat = "Choose Prayer",
        language = "Language",
        fontSize = "Font Size",
        close = "Close",
        showInstructions = "Show Instructions",
        stepSujood = "Sujood",
        stepStanding = "Stand Up",
        stepTashahhudAndStand = "Tashahhud",
        stepFinalTashahhud = "Final Sit",
        salatName = {
            when (it) {
                SalatType.FAJR -> "Fajr (2)"
                SalatType.DHUHR -> "Dhuhr (4)"
                SalatType.ASR -> "Asr (4)"
                SalatType.MAGHRIB -> "Maghrib (3)"
                SalatType.ISHA -> "Isha (4)"
                SalatType.FREE -> "Free"
            }
        }
    )
    AppLanguage.ZH -> AppStrings(
        rakaaCount = { "拜数: $it" },
        addSajda = { "添加叩头 $it" },
        clear = "清除",
        settings = "设置",
        chooseSalat = "选择礼拜",
        language = "语言",
        fontSize = "字体大小",
        close = "关闭",
        showInstructions = "显示提示",
        stepSujood = "叩头",
        stepStanding = "起立",
        stepTashahhudAndStand = "中坐",
        stepFinalTashahhud = "末坐",
        salatName = {
            when (it) {
                SalatType.FAJR -> "晨礼 (2)"
                SalatType.DHUHR -> "晌礼 (4)"
                SalatType.ASR -> "晡礼 (4)"
                SalatType.MAGHRIB -> "昏礼 (3)"
                SalatType.ISHA -> "宵礼 (4)"
                SalatType.FREE -> "自由"
            }
        }
    )
    AppLanguage.HI -> AppStrings(
        rakaaCount = { "रकात: $it" },
        addSajda = { "सजदा जोड़ें $it" },
        clear = "साफ़ करें",
        settings = "सेटिंग्स",
        chooseSalat = "नमाज़ चुनें",
        language = "भाषा",
        fontSize = "फ़ॉन्ट आकार",
        close = "बंद करें",
        showInstructions = "निर्देश दिखाएं",
        stepSujood = "सजदा",
        stepStanding = "खड़े हों",
        stepTashahhudAndStand = "तशह्हुद",
        stepFinalTashahhud = "अंतिम बैठक",
        salatName = {
            when (it) {
                SalatType.FAJR -> "फ़ज्र (2)"
                SalatType.DHUHR -> "ज़ुहर (4)"
                SalatType.ASR -> "अस्र (4)"
                SalatType.MAGHRIB -> "मग़रिब (3)"
                SalatType.ISHA -> "इशा (4)"
                SalatType.FREE -> "मुक्त"
            }
        }
    )
    AppLanguage.ES -> AppStrings(
        rakaaCount = { "Rakaat: $it" },
        addSajda = { "Añadir Sajda $it" },
        clear = "Borrar",
        settings = "Ajustes",
        chooseSalat = "Elegir Oración",
        language = "Idioma",
        fontSize = "Tamaño de fuente",
        close = "Cerrar",
        showInstructions = "Mostrar guía",
        stepSujood = "Sajda",
        stepStanding = "De pie",
        stepTashahhudAndStand = "Tashahhud",
        stepFinalTashahhud = "Final",
        salatName = {
            when (it) {
                SalatType.FAJR -> "Fajr (2)"
                SalatType.DHUHR -> "Dhuhr (4)"
                SalatType.ASR -> "Asr (4)"
                SalatType.MAGHRIB -> "Maghrib (3)"
                SalatType.ISHA -> "Isha (4)"
                SalatType.FREE -> "Libre"
            }
        }
    )
    AppLanguage.FR -> AppStrings(
        rakaaCount = { "Rakaat : $it" },
        addSajda = { "Ajouter Sajda $it" },
        clear = "Effacer",
        settings = "Paramètres",
        chooseSalat = "Choisir la Prière",
        language = "Langue",
        fontSize = "Taille de police",
        close = "Fermer",
        showInstructions = "Afficher l'aide",
        stepSujood = "Sajda",
        stepStanding = "Debout",
        stepTashahhudAndStand = "Tashahhud",
        stepFinalTashahhud = "Final",
        salatName = {
            when (it) {
                SalatType.FAJR -> "Fajr (2)"
                SalatType.DHUHR -> "Dhuhr (4)"
                SalatType.ASR -> "Asr (4)"
                SalatType.MAGHRIB -> "Maghrib (3)"
                SalatType.ISHA -> "Isha (4)"
                SalatType.FREE -> "Libre"
            }
        }
    )
    AppLanguage.BN -> AppStrings(
        rakaaCount = { "রাকাত: $it" },
        addSajda = { "সিজদা যোগ করুন $it" },
        clear = "মুছুন",
        settings = "সেটিংস",
        chooseSalat = "নামাজ বাছুন",
        language = "ভাষা",
        fontSize = "ফন্টের আকার",
        close = "বন্ধ করুন",
        showInstructions = "নির্দেশ দেখান",
        stepSujood = "সিজদা",
        stepStanding = "দাঁড়ান",
        stepTashahhudAndStand = "তাশাহহুদ",
        stepFinalTashahhud = "শেষ বৈঠক",
        salatName = {
            when (it) {
                SalatType.FAJR -> "ফজর (২)"
                SalatType.DHUHR -> "যোহর (৪)"
                SalatType.ASR -> "আসর (৪)"
                SalatType.MAGHRIB -> "মাগরিব (৩)"
                SalatType.ISHA -> "এশা (৪)"
                SalatType.FREE -> "মুক্ত"
            }
        }
    )
    AppLanguage.PT -> AppStrings(
        rakaaCount = { "Rakaat: $it" },
        addSajda = { "Adicionar Sajda $it" },
        clear = "Limpar",
        settings = "Configurações",
        chooseSalat = "Escolher Oração",
        language = "Idioma",
        fontSize = "Tamanho da fonte",
        close = "Fechar",
        showInstructions = "Mostrar guia",
        stepSujood = "Sajda",
        stepStanding = "De pé",
        stepTashahhudAndStand = "Tashahhud",
        stepFinalTashahhud = "Final",
        salatName = {
            when (it) {
                SalatType.FAJR -> "Fajr (2)"
                SalatType.DHUHR -> "Dhuhr (4)"
                SalatType.ASR -> "Asr (4)"
                SalatType.MAGHRIB -> "Maghrib (3)"
                SalatType.ISHA -> "Isha (4)"
                SalatType.FREE -> "Livre"
            }
        }
    )
    AppLanguage.RU -> AppStrings(
        rakaaCount = { "Ракааты: $it" },
        addSajda = { "Добавить сажда $it" },
        clear = "Сброс",
        settings = "Настройки",
        chooseSalat = "Выбрать намаз",
        language = "Язык",
        fontSize = "Размер шрифта",
        close = "Закрыть",
        showInstructions = "Подсказки",
        stepSujood = "Сажда",
        stepStanding = "Встать",
        stepTashahhudAndStand = "Ташаххуд",
        stepFinalTashahhud = "Финал",
        salatName = {
            when (it) {
                SalatType.FAJR -> "Фаджр (2)"
                SalatType.DHUHR -> "Зухр (4)"
                SalatType.ASR -> "Аср (4)"
                SalatType.MAGHRIB -> "Магриб (3)"
                SalatType.ISHA -> "Иша (4)"
                SalatType.FREE -> "Свободно"
            }
        }
    )
    AppLanguage.UR -> AppStrings(
        rakaaCount = { "رکعات: $it" },
        addSajda = { "سجدہ شامل کریں $it" },
        clear = "صاف کریں",
        settings = "ترتیبات",
        chooseSalat = "نماز منتخب کریں",
        language = "زبان",
        fontSize = "فونٹ سائز",
        close = "بند کریں",
        showInstructions = "ہدایات دکھائیں",
        stepSujood = "سجدہ",
        stepStanding = "کھڑے ہوں",
        stepTashahhudAndStand = "تشہد",
        stepFinalTashahhud = "آخری تشہد",
        salatName = {
            when (it) {
                SalatType.FAJR -> "فجر (٢)"
                SalatType.DHUHR -> "ظہر (٤)"
                SalatType.ASR -> "عصر (٤)"
                SalatType.MAGHRIB -> "مغرب (٣)"
                SalatType.ISHA -> "عشاء (٤)"
                SalatType.FREE -> "آزاد"
            }
        }
    )
}

object PrayerPreferences {
    private const val PREFS_NAME = "salat_tracker_prefs"
    private const val KEY_SAJDA = "last_sajda"
    private const val KEY_SALAT = "selected_salat"
    private const val KEY_LANGUAGE = "language_code"
    private const val KEY_FONT_SCALE = "font_scale"
    private const val KEY_SHOW_INSTRUCTIONS = "show_instructions"

    private fun prefs(context: Context): SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadSajda(context: Context): Int =
        prefs(context).getInt(KEY_SAJDA, 0)

    fun saveSajda(context: Context, value: Int) {
        prefs(context).edit().putInt(KEY_SAJDA, value).apply()
    }

    fun loadSalat(context: Context): SalatType {
        val name = prefs(context).getString(KEY_SALAT, SalatType.DHUHR.name)
        return SalatType.entries.find { it.name == name } ?: SalatType.DHUHR
    }

    fun saveSalat(context: Context, value: SalatType) {
        prefs(context).edit().putString(KEY_SALAT, value.name).apply()
    }

    fun loadLanguage(context: Context): AppLanguage {
        val code = prefs(context).getString(KEY_LANGUAGE, AppLanguage.AR.code)
        return AppLanguage.entries.find { it.code == code } ?: AppLanguage.AR
    }

    fun saveLanguage(context: Context, value: AppLanguage) {
        prefs(context).edit().putString(KEY_LANGUAGE, value.code).apply()
    }

    fun loadFontScale(context: Context): Float =
        prefs(context).getFloat(KEY_FONT_SCALE, 1.25f).coerceIn(0.85f, 1.8f)

    fun saveFontScale(context: Context, value: Float) {
        prefs(context).edit().putFloat(KEY_FONT_SCALE, value).apply()
    }

    fun loadShowInstructions(context: Context): Boolean =
        prefs(context).getBoolean(KEY_SHOW_INSTRUCTIONS, true)

    fun saveShowInstructions(context: Context, value: Boolean) {
        prefs(context).edit().putBoolean(KEY_SHOW_INSTRUCTIONS, value).apply()
    }
}
