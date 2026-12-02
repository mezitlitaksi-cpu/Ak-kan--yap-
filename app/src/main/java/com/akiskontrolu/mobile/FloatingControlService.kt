package com.akiskontrolu.mobile

import android.app.*
import android.content.Context
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button

class FloatingControlService : Service() {
    private var windowManager: WindowManager? = null
    private var control: Button? = null
    private val prefs by lazy { getSharedPreferences("control", Context.MODE_PRIVATE) }

    override fun onCreate() {
        super.onCreate()
        val channel = "akis_control"
        if (Build.VERSION.SDK_INT >= 26) {
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(NotificationChannel(channel, "Akış Kontrolü", NotificationManager.IMPORTANCE_LOW))
        }
        val notification = if (Build.VERSION.SDK_INT >= 26)
            Notification.Builder(this, channel).setContentTitle("Akış Kontrolü").setContentText("Yüzen kontrol hazır").setSmallIcon(android.R.drawable.ic_media_play).build()
        else Notification.Builder(this).setContentTitle("Akış Kontrolü").setContentText("Yüzen kontrol hazır").setSmallIcon(android.R.drawable.ic_media_play).build()
        startForeground(7, notification)
        showControl()
    }

    private fun showControl() {
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        control = Button(this).apply {
            textSize = 12f
            updateLabel()
            setOnClickListener {
                val enabled = !prefs.getBoolean("enabled", false)
                prefs.edit().putBoolean("enabled", enabled).apply()
                updateLabel()
            }
            setOnLongClickListener { stopSelf(); true }
        }
        val type = if (Build.VERSION.SDK_INT >= 26) WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY else WindowManager.LayoutParams.TYPE_PHONE
        val params = WindowManager.LayoutParams(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT, type, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, PixelFormat.TRANSLUCENT).apply {
            gravity = Gravity.TOP or Gravity.END; x = 16; y = 180
        }
        windowManager?.addView(control, params)
    }

    private fun Button.updateLabel() {
        text = if (prefs.getBoolean("enabled", false)) "AKIŞ: AÇIK" else "AKIŞ: KAPALI"
    }

    override fun onDestroy() {
        control?.let { windowManager?.removeView(it) }
        control = null
        super.onDestroy()
    }
    override fun onBind(intent: Intent?): IBinder? = null
}
