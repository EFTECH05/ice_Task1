package com.example.ice_task1

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class JsonDisplayActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val textView = TextView(this)
        textView.setPadding(16,16,16,16)
        textView.textSize = 16f
        setContentView(textView)

        val jsonData = intent.getStringExtra("json_data")
        textView.text = jsonData ?: "No data received"
    }
}
