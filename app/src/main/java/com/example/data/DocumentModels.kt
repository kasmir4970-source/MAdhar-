package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.BusinessCenter
import androidx.compose.material.icons.outlined.Construction
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.FlightTakeoff
import androidx.compose.material.icons.outlined.FolderShared
import androidx.compose.material.icons.outlined.Grass
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.HomeWork
import androidx.compose.material.icons.outlined.HowToVote
import androidx.compose.material.icons.outlined.Landscape
import androidx.compose.material.icons.outlined.LocalHospital
import androidx.compose.material.icons.outlined.LocalPostOffice
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.PhoneAndroid
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.ui.theme.CatCertificates
import com.example.ui.theme.CatDigital
import com.example.ui.theme.CatHealth
import com.example.ui.theme.CatIdentity
import com.example.ui.theme.CatState
import com.example.ui.theme.CatTransport
import com.example.ui.theme.CatWork

enum class AppLanguage(val code: String, val badgeLabel: String) {
    BENGALI("bn", "বাংলা"),
    ENGLISH("en", "EN")
}

enum class AppThemeMode(val code: String) {
    SYSTEM("system"),
    LIGHT("light"),
    DARK("dark")
}

data class BilingualText(val bn: String, val en: String) {
    fun get(lang: AppLanguage): String = if (lang == AppLanguage.BENGALI) bn else en
}

enum class DocCategory(
    val id: String,
    val label: BilingualText,
    val accent: Color
) {
    ALL("all", BilingualText("সবগুলো", "All"), CatIdentity),
    IDENTITY("identity", BilingualText("পরিচয়পত্র", "Identity"), CatIdentity),
    STATE("state", BilingualText("রাজ্য সেবা (WB)", "State (WB)"), CatState),
    TRANSPORT("transport", BilingualText("যানবাহন ও ভ্রমণ", "Transport"), CatTransport),
    HEALTH("health", BilingualText("স্বাস্থ্য ও খাদ্য", "Health & Food"), CatHealth),
    CERTIFICATES("certificates", BilingualText("সার্টিফিকেট", "Certificates"), CatCertificates),
    WORK("work", BilingualText("কর্ম ও ব্যবসা", "Work & Business"), CatWork),
    DIGITAL("digital", BilingualText("শিক্ষা, কৃষি ও ডিজিটাল", "Edu, Agri & Digital"), CatDigital)
}

data class PortalLink(
    val label: BilingualText,
    val url: String,
    val domain: String,
    val note: BilingualText
) {
    val isOfficialGovDomain: Boolean
        get() = domain.endsWith(".gov.in") || domain.endsWith(".nic.in")
}

data class DocumentGuide(
    val id: String,
    val category: DocCategory,
    val iconKey: String,
    val title: BilingualText,
    val shortTitle: BilingualText,
    val authority: BilingualText,
    val summary: BilingualText,
    val whatYouCanDo: List<BilingualText>,
    val portalLinks: List<PortalLink>,
    val steps: List<BilingualText>,
    val requiredDocs: List<BilingualText>,
    val feeInfo: BilingualText,
    val processingTime: BilingualText,
    val tips: List<BilingualText>,
    val helpline: String? = null
)

data class HelplineInfo(
    val service: BilingualText,
    val number: String,
    val note: BilingualText
)

fun iconForDocument(key: String): ImageVector = when (key) {
    "aadhaar" -> Icons.Outlined.Badge
    "pan" -> Icons.Outlined.CreditCard
    "voter" -> Icons.Outlined.HowToVote
    "passport" -> Icons.Outlined.FlightTakeoff
    "driving" -> Icons.Outlined.DirectionsCar
    "vahan" -> Icons.Outlined.LocalShipping
    "ayushman" -> Icons.Outlined.HealthAndSafety
    "abha" -> Icons.Outlined.MedicalServices
    "ration" -> Icons.Outlined.ReceiptLong
    "udid" -> Icons.Outlined.LocalHospital
    "birth" -> Icons.Outlined.Description
    "serviceplus" -> Icons.Outlined.VerifiedUser
    "eshram" -> Icons.Outlined.WorkOutline
    "udyam" -> Icons.Outlined.Storefront
    "gst" -> Icons.Outlined.BusinessCenter
    "epfo" -> Icons.Outlined.AccountBalance
    "pmkisan" -> Icons.Outlined.Grass
    "scholarship" -> Icons.Outlined.School
    "digilocker" -> Icons.Outlined.FolderShared
    "umang" -> Icons.Outlined.PhoneAndroid
    "banglarbhumi" -> Icons.Outlined.Landscape
    "wbfood" -> Icons.Outlined.ReceiptLong
    "wbedistrict" -> Icons.Outlined.VerifiedUser
    "swasthyasathi" -> Icons.Outlined.HealthAndSafety
    "vishwakarma" -> Icons.Outlined.Construction
    "pmay" -> Icons.Outlined.HomeWork
    "abc" -> Icons.Outlined.MenuBook
    "indiapost" -> Icons.Outlined.LocalPostOffice
    else -> Icons.Outlined.Description
}

object DocumentCatalog {
    val allGuides: List<DocumentGuide> by lazy {
        documentGuidesPart1 + documentGuidesPart2 + documentGuidesPart3
    }

    val quickSearchSuggestions: List<BilingualText> = listOf(
        BilingualText("আধার", "Aadhaar"),
        BilingualText("প্যান", "PAN"),
        BilingualText("ভোটার", "Voter"),
        BilingualText("রেশন", "Ration"),
        BilingualText("বাংলারভূমি", "Banglarbhumi"),
        BilingualText("স্বাস্থ্যসাথী", "Swasthya Sathi"),
        BilingualText("পাসপোর্ট", "Passport"),
        BilingualText("স্কলারশিপ", "Scholarship")
    )

    val helplines: List<HelplineInfo> = listOf(
        HelplineInfo(
            service = BilingualText("আধার হেল্পলাইন (UIDAI)", "Aadhaar Helpline (UIDAI)"),
            number = "1947",
            note = BilingualText("টোল-ফ্রি · বাংলা ও অন্যান্য ভাষায়", "Toll-free · Multilingual support")
        ),
        HelplineInfo(
            service = BilingualText("ভোটার হেল্পলাইন (ECI)", "Voter Helpline (ECI)"),
            number = "1950",
            note = BilingualText("টোল-ফ্রি · নির্বাচন কমিশন", "Toll-free · Election Commission")
        ),
        HelplineInfo(
            service = BilingualText("আয়ুষ্মান ভারত (PM-JAY)", "Ayushman Bharat (PM-JAY)"),
            number = "14555",
            note = BilingualText("২৪×৭ স্বাস্থ্য কার্ড সহায়তা", "24x7 Health card assistance")
        ),
        HelplineInfo(
            service = BilingualText("স্বাস্থ্যসাথী হেল্পলাইন (WB)", "Swasthya Sathi Helpline (WB)"),
            number = "1800-345-5384",
            note = BilingualText("পশ্চিমবঙ্গ স্বাস্থ্য কার্ড সহায়তা", "West Bengal health card help")
        ),
        HelplineInfo(
            service = BilingualText("কিসান কল সেন্টার", "Kisan Call Centre"),
            number = "1800-180-1551",
            note = BilingualText("টোল-ফ্রি · কৃষি ও পিএম-কিসান", "Toll-free · Agriculture & PM-KISAN")
        ),
        HelplineInfo(
            service = BilingualText("পাসপোর্ট সেবা কল সেন্টার", "Passport Seva Helpline"),
            number = "1800-258-1800",
            note = BilingualText("পাসপোর্ট আবেদন ও স্ট্যাটাস", "Passport applications & status")
        ),
        HelplineInfo(
            service = BilingualText("সাইবার ক্রাইম হেল্পলাইন", "Cyber Crime Helpline"),
            number = "1930",
            note = BilingualText("অনলাইন জালিয়াতি হলে সাথে সাথে জানান", "Report online fraud immediately")
        )
    )
}
