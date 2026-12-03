package com.deepudinesh.tusmindspace.data

import android.content.Context

object ProfilePrefs {
    private const val PREFS = "profile_prefs"

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun isSignedIn(context: Context) = prefs(context).getBoolean("signed_in", false)
    fun setSignedIn(context: Context) {
        prefs(context).edit().putBoolean("signed_in", true).apply()
    }

    fun tutorialSeen(context: Context) = prefs(context).getBoolean("tutorial_seen", false)

    fun setTutorialSeen(context: Context) {
        prefs(context).edit().putBoolean("tutorial_seen", true).apply()
    }

    fun journalIntroSeen(context: Context) = prefs(context).getBoolean("journal_intro_seen", false)

    fun setJournalIntroSeen(context: Context) {
        prefs(context).edit().putBoolean("journal_intro_seen", true).apply()
    }
}