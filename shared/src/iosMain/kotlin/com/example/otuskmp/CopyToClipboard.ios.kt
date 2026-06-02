package com.example.otuskmp

import platform.UIKit.UIPasteboard

class CopyToClipboardManagerImpl : CopyToClipboardManager {
    override fun copyToClipboard(text: String) {
        UIPasteboard.generalPasteboard.string = text
    }
}
