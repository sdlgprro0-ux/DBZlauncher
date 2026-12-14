
package com.dbz.launcher

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.GridLayout

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)
        val mainLayout = LinearLayout(this)
        mainLayout.orientation = LinearLayout.VERTICAL
        mainLayout.setBackgroundColor(Color.parseColor("#1A1A2E"))
        mainLayout.setPadding(24, 40, 24, 24)

        val titulo = TextView(this)
        titulo.text = "⚡ DBZ LAUNCHER ⚡"
        titulo.textSize = 28f
        titulo.setTextColor(Color.parseColor("#FF6D00"))
        titulo.gravity = Gravity.CENTER
        titulo.setPadding(0, 0, 0, 30)
        mainLayout.addView(titulo)

        val grid = GridLayout(this)
        grid.columnCount = 4
        grid.useDefaultMargins = true

        // Buscar todas las apps instaladas
        val intentApps = Intent(Intent.ACTION_MAIN, null)
        intentApps.addCategory(Intent.CATEGORY_LAUNCHER)
        val apps = packageManager.queryIntentActivities(intentApps, 0)
        apps.sortBy { it.loadLabel(packageManager).toString().lowercase() }

        for (app in apps) {
            val item = LinearLayout(this)
            item.orientation = LinearLayout.VERTICAL
            item.gravity = Gravity.CENTER
            item.setPadding(12, 12, 12, 24)

            val icono = ImageView(this)
            icono.setImageDrawable(app.loadIcon(packageManager))
            val paramsIcono = LinearLayout.LayoutParams(140, 140)
            icono.layoutParams = paramsIcono

            val nombre = TextView(this)
            nombre.text = app.loadLabel(packageManager).toString()
            nombre.setTextColor(Color.WHITE)
            nombre.textSize = 12f
            nombre.gravity = Gravity.CENTER
            nombre.maxLines = 2

            item.addView(icono)
            item.addView(nombre)

            item.setOnClickListener {
                try {
                    val launch = packageManager.getLaunchIntentForPackage(app.activityInfo.packageName)
                    startActivity(launch)
                } catch (e: Exception) {
                    Toast.makeText(this, "No se pudo abrir", Toast.LENGTH_SHORT).show()
                }
            }

            val params = GridLayout.LayoutParams()
            params.width = 0
            params.height = GridLayout.LayoutParams.WRAP_CONTENT
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
            item.layoutParams = params

            grid.addView(item)
        }

        mainLayout.addView(grid)
        scroll.addView(mainLayout)
        setContentView(scroll)
    }
}
