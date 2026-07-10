package com.tecnasa.mytecnasaapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.tecnasa.mytecnasaapp.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        Log.i(MainActivity::class.java.simpleName, "[onCreate] - My Module 3 App")

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnIrAlogin = findViewById<Button>(R.id.btnIrAlogin)
        btnIrAlogin.setOnClickListener {
            // Intent explicito
            val intent = Intent(this, SignInAndSignUpActivity::class.java)
            intent.putExtra("USER_ID", 15)
            startActivity(intent)
        }

        val btnIrAwebsite = findViewById<Button>(R.id.btnIrAwebsite)
        btnIrAwebsite.setOnClickListener {
            // Intent implicito
            val uri = "https://fcbarcelona.com".toUri()
            val intent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(intent)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.i(MainActivity::class.java.simpleName, "[onStart] - My Module 3 App")
    }

    override fun onResume() {
        super.onResume()
        Log.i(MainActivity::class.java.simpleName, "[onResume] - My Module 3 App")
    }

    override fun onPause() {
        super.onPause()
        Log.i(MainActivity::class.java.simpleName, "[onPause] - My Module 3 App")
    }

    override fun onStop() {
        super.onStop()
        Log.i(MainActivity::class.java.simpleName, "[onStop] - My Module 3 App")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(MainActivity::class.java.simpleName, "[onDestroy] - My Module 3 App")
    }

}
