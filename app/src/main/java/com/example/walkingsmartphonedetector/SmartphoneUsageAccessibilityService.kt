package com.example.walkingsmartphonedetector

import android.accessibilityservice.AccessibilityService
import android.util.Log
import android.view.accessibility.AccessibilityEvent

class SmartphoneUsageAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent) {
        val eventType = AccessibilityEvent.eventTypeToString(event.eventType)
        val packageName = event.packageName?.toString() ?: "unknown"
        val className = event.className?.toString() ?: "unknown"
        val eventTime = event.eventTime
        Log.d("AS_TEST", "type=$eventType pkg=$packageName class=$className time=$eventTime")
    }

    override fun onInterrupt() {
        Log.d("AS_TEST", "onInterrupt called")
    }
}
