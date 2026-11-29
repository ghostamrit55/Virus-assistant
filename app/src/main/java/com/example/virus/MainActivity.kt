package com.example.virus

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.popup_virus)
        showPopup()
    }

    private fun showPopup() {
        val view = LayoutInflater.from(this).inflate(R.layout.popup_virus, null)
        val dialog = AlertDialog.Builder(this)
            .setView(view)
            .create()

        val btnOk = view.findViewById<Button>(R.id.btnPopupOk)
        btnOk.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }
}
