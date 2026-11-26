package com.riramzy.pillfllow.utils.platform

import android.app.AlarmManager
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.Settings
import androidx.core.net.toUri
import org.koin.mp.KoinPlatformTools
import java.util.Locale

actual fun openPhoneDialer(phoneNumber: String) {
    val sanitized = phoneNumber.filter { it.isDigit() || it == '+' }
    if (sanitized.isBlank()) return

    val context = KoinPlatformTools.defaultContext().get().get<Context>()

    val intent = Intent(
        Intent.ACTION_DIAL,
        "tel:$sanitized".toUri()
    ).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    runCatching {
        context.startActivity(intent)
    }.onFailure {
        copyToClipboard(sanitized)
    }
}

actual fun copyToClipboard(text: String) {
    val context = KoinPlatformTools.defaultContext().get().get<Context>()
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    val clip = ClipData.newPlainText("Pairing Code", text)
    clipboard.setPrimaryClip(clip)
}

actual fun getDeviceCountryCode(): String =
    Locale.getDefault().country.ifBlank { "US" }

actual fun openUrl(url: String) {
    val context = KoinPlatformTools.defaultContext().get().get<Context>()

    val intent = Intent(
        Intent.ACTION_VIEW,
        url.toUri(),
    ).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    runCatching {
        context.startActivity(intent)
    }
}

actual fun canScheduleExactAlarms(): Boolean {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return true

    val context = KoinPlatformTools.defaultContext().get().get<Context>()

    return (context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager)
        ?.canScheduleExactAlarms() == true
}

actual fun openExactAlarmSettings() {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return

    val context = KoinPlatformTools.defaultContext().get().get<Context>()

    val intent = Intent(
        Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM,
        "package:${context.packageName}".toUri()
    ).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    runCatching {
        context.startActivity(intent)
    }
}