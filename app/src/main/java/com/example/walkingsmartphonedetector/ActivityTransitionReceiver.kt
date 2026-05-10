package com.example.walkingsmartphonedetector

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.google.android.gms.location.ActivityTransition
import com.google.android.gms.location.ActivityTransitionResult
import com.google.android.gms.location.DetectedActivity

class ActivityTransitionReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        Log.d("AR_TEST", "onReceive called, action=${intent.action}")

        if (!ActivityTransitionResult.hasResult(intent)) {
            Log.d("AR_TEST", "hasResult=false, skipping")
            return
        }

        val result = ActivityTransitionResult.extractResult(intent) ?: return
        for (event in result.transitionEvents) {
            val activityType = event.activityType
            val transitionType = when (event.transitionType) {
                ActivityTransition.ACTIVITY_TRANSITION_ENTER -> "ENTER"
                ActivityTransition.ACTIVITY_TRANSITION_EXIT -> "EXIT"
                else -> "UNKNOWN"
            }
            // すべてのアクティビティタイプをログに出して確認する
            Log.d("AR_TEST", "activityType=$activityType $transitionType")

            if (activityType == DetectedActivity.WALKING) {
                Log.d("AR_TEST", "WALKING $transitionType")
            }
        }
    }
}
