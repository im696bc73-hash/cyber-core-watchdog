
package com.cybercore.watchdog

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.EditText
import android.widget.Button

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(32, 48, 32, 32)
        layout.setBackgroundColor(Color.rgb(12, 16, 25))

        val title = TextView(this)
        title.text = "CYBER CORE"
        title.textSize = 30f
        title.setTextColor(Color.rgb(0, 220, 255))
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "EDITORIAL WATCHDOG"
        subtitle.textSize = 14f
        subtitle.setTextColor(Color.WHITE)
        subtitle.gravity = Gravity.CENTER
        layout.addView(subtitle)

        val input = EditText(this)
        input.hint = "Введите тему для исследования..."
        input.setTextColor(Color.WHITE)
        input.setHintTextColor(Color.GRAY)
        layout.addView(input)

        val button = Button(this)
        button.text = "ЗАПУСТИТЬ CYBER CORE"
        layout.addView(button)

        val status = TextView(this)
        status.text = "STATUS: IDLE\n\nОжидание запуска редакционного процесса."
        status.textSize = 15f
        status.setTextColor(Color.rgb(0, 220, 180))
        status.setPadding(0, 32, 0, 0)
        layout.addView(status)

        button.setOnClickListener {
            val topic = input.text.toString().trim()

            if (topic.isNotEmpty()) {
                status.text = "STATUS: READY\n\nТема принята:\n$topic\n\nСледующий этап: подключение AI Engine."
            } else {
                status.text = "Введите тему исследования."
            }
        }

        setContentView(layout)
    }
}
