package com.akiskontrolu.mobile

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class TapAccessibilityService : AccessibilityService() {
    companion object {
        private const val TARGET_PACKAGE = "com.projectslender"
    }

    private var clickedThisOffer = false
    private var lastPackage = ""

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return
        val pkg = event.packageName?.toString() ?: return
        if (pkg != TARGET_PACKAGE) {
            if (lastPackage == TARGET_PACKAGE) clickedThisOffer = false
            lastPackage = pkg
            return
        }

        lastPackage = pkg
        if (!getSharedPreferences("control", MODE_PRIVATE).getBoolean("enabled", false)) return

        val root = rootInActiveWindow ?: return
        // Never inspect or act on a window unless it belongs to BiTaksi Sürücü.
        if (root.packageName?.toString() != TARGET_PACKAGE) return

        val button = findAcceptButton(root) ?: run {
            clickedThisOffer = false
            return
        }

        if (!clickedThisOffer && button.isVisibleToUser && button.isEnabled) {
            // Set the guard before clicking so repeated accessibility events cannot double-tap.
            clickedThisOffer = true
            if (!button.performAction(AccessibilityNodeInfo.ACTION_CLICK)) {
                clickedThisOffer = false
            }
        }
    }

    private fun findAcceptButton(node: AccessibilityNodeInfo): AccessibilityNodeInfo? {
        val label = node.text?.toString()?.trim()
        val desc = node.contentDescription?.toString()?.trim()
        if ((label == "Kabul Et" || desc == "Kabul Et") &&
            node.isVisibleToUser && node.isEnabled && node.isClickable
        ) return node

        for (i in 0 until node.childCount) {
            val found = node.getChild(i)?.let { findAcceptButton(it) }
            if (found != null) return found
        }
        return null
    }

    override fun onInterrupt() {}
}
