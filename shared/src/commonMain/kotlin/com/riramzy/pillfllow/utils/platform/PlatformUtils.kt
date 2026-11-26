package com.riramzy.pillfllow.utils.platform

expect fun openPhoneDialer(phoneNumber: String)
expect fun copyToClipboard(text: String)
expect fun getDeviceCountryCode(): String
expect fun openUrl(url: String)
expect fun canScheduleExactAlarms(): Boolean
expect fun openExactAlarmSettings()