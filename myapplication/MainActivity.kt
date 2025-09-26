package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    lateinit var textView: TextView
    lateinit var editText1: EditText
    lateinit var editText2: EditText
    lateinit var button: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        textView = findViewById(R.id.textview1)
        editText1 = findViewById(R.id.edittext1)
        editText2 = findViewById(R.id.edittext2)
        button = findViewById(R.id.button1)
        button.setOnClickListener {
            var mytotal : Double = 0.0
            var purchaseAmount = editText1.text.toString().toDoubleOrNull() ?: 0.0
            var level = editText2.text.toString().toIntOrNull()
            if (level == 1) {
                var p1 = SilverCard()
                mytotal = p1.apply(purchaseAmount)
                textView.text = mytotal.toString()
            } else {
                if (level == 2) {
                    var p2 = GoldCard()
                    mytotal = p2.apply(purchaseAmount)
                    textView.text = mytotal.toString()
                } else {
                    if (level == 3) {
                        var p3 = PlatinumCard()
                        mytotal = p3.apply(purchaseAmount)
                        textView.text = mytotal.toString()
                    }
                }
            }
        }
    }
}