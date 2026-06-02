package com.example.otuskmp

import kotlinx.browser.window

class CopyToClipboardManagerImpl : CopyToClipboardManager {
    override fun copyToClipboard(text: String) {
        window.navigator.clipboard.writeText(text)
    }
}
