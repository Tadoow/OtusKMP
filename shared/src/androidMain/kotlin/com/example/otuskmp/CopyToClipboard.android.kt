package com.example.otuskmp

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context

class CopyToClipboardManagerImpl(private val context: Context) : CopyToClipboardManager {
    override fun copyToClipboard(text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("", text))
    }
}
