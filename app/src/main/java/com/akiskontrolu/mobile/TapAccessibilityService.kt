package com.akiskontrolu.mobile

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class TapAccessibilityService : AccessibilityService() {
    private var clickedThisOffer = false
    private var lastPackage = ""

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return
        val pkg = event.packageName?.toString() ?: return
        if (pkg != "com.projectslender") {
            if (lastPackage == "com.projectslender") clickedThisOffer = false
            lastPackage = pkg
            return
        }
        lastPackage = pkg
        if (!getSharedPreferences("control", MODE_PRIVATE).getBoolean("enabled", false)) return
        val root = rootInActiveWindow ?: return
        val button = findAcceptButton(root)
        if (button == null) {
            clickedThisOffer = false
            return
        }
        if (!clickedThisOffer && button.isVisibleToUser && button.isEnabled) {
            clickedThisOffer = true
            if (!button.performAction(AccessibilityNodeInfo.ACTION_CLICK)) {
                clickedThisOffer = false
            }
        }
    }

    private fun findAcceptButton(node: AccessibilityNodeInfo): AccessibilityNodeInfo? {
        val label = node.text?.toString()?.trim()
        val desc = node.contentDescription?.toString()?.trim()
        if ((label == "Kabul Et" || desc == "Kabul Et") && node.isVisibleToUser && node.isEnabled && node.isClickable) return node
        for (i in 0 until node.childCount) {
            val found = node.getChild(i)?.let { findAcceptButton(it) }
            if (found != null) return found
        }
        return null
    }

    override fun onInterrupt() {}
}
