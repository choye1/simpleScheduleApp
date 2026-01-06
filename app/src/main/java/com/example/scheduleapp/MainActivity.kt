package com.example.scheduleapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.scheduleapp.databinding.ActivityMainBinding
import com.example.scheduleapp.fragment.RootFragment

class MainActivity : AppCompatActivity() {

    private var binding: ActivityMainBinding? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding!!.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.rootContainer, RootFragment())
                .commit()
        }
    }
}
