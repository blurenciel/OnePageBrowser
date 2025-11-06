package com.pumases.onepagebrowser

import android.content.Context
import android.content.SharedPreferences

object Prefs {
    private const val PREF_NAME = "tv_signage_prefs"
    private const val KEY_URL = "url"
    private const val KEY_INTERVAL = "interval"
    private const val KEY_AUTOBOOT = "autoboot"

    private fun prefs(context: Context): SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun getUrl(context: Context): String =
        prefs(context).getString(KEY_URL, "https://1stpumases.is-great.net/dakwat") ?: "https://1stpumases.is-great.net/dakwat"

    fun setUrl(context: Context, url: String) {
        prefs(context).edit().putString(KEY_URL, url).apply()
    }

    fun getInterval(context: Context): Long =
        prefs(context).getLong(KEY_INTERVAL, 5)

    fun setInterval(context: Context, minutes: Long) {
        prefs(context).edit().putLong(KEY_INTERVAL, minutes).apply()
    }

    fun isAutoBootEnabled(context: Context): Boolean =
        prefs(context).getBoolean(KEY_AUTOBOOT, true)

    fun setAutoBootEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_AUTOBOOT, enabled).apply()
    }
}

