package com.tecnasa.mytecnasaapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(DashboardActivity::class.java.simpleName, "[onCreate] - My Module 3 App")
        enableEdgeToEdge()

        setContentView(R.layout.activity_dashboard)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainDashboard)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        supportFragmentManager.beginTransaction().replace(R.id.fragmentContainerSecond,
            SecondFragment.newInstance(100))
            .commit()

        supportFragmentManager.beginTransaction().add(R.id.fragmentContainerDashboard,
            HomeFragment(), "HomeFragment")
            .commit()

        supportFragmentManager.beginTransaction().replace(R.id.fragmentContainerDashboard,
            BlankFragment.newInstance("param1", "param2"), "BlankFragment")
            .commit()
    }

    override fun onStart() {
        super.onStart()
        Log.i(DashboardActivity::class.java.simpleName, "[onStart] - My Module 3 App")
    }

    override fun onResume() {
        super.onResume()
        Log.i(DashboardActivity::class.java.simpleName, "[onResume] - My Module 3 App")
    }

    override fun onPause() {
        super.onPause()
        Log.i(DashboardActivity::class.java.simpleName, "[onPause] - My Module 3 App")
    }

    override fun onStop() {
        super.onStop()
        Log.i(DashboardActivity::class.java.simpleName, "[onStop] - My Module 3 App")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(DashboardActivity::class.java.simpleName, "[onDestroy] - My Module 3 App")
    }
}
