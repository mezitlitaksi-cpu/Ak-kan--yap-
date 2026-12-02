package com.akiskontrolu.mobile

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(32, 48, 32, 32) }
        layout.addView(TextView(this).apply { text = "Akış Kontrolü"; textSize = 26f })
        layout.addView(TextView(this).apply { text = "Yalnızca BiTaksi Sürücü uygulamasında görünen Kabul Et düğmesini, açtığınızda bir kez tıklar. Kapalıyken hiçbir işlem yapmaz."; textSize = 16f; setPadding(0, 20, 0, 24) })
        layout.addView(Button(this).apply { text = "Erişilebilirlik iznini aç"; setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) } })
        layout.addView(Button(this).apply { text = "Diğer uygulamaların üzerinde göster"; setOnClickListener { startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName"))) } })
        layout.addView(Button(this).apply { text = "Yüzen kontrolü başlat"; setOnClickListener {
            if (Settings.canDrawOverlays(this@MainActivity)) startForegroundService(Intent(this@MainActivity, FloatingControlService::class.java))
            else startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
        } })
        setContentView(layout)
    }
}
