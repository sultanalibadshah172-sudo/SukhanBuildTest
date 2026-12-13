package com.sukhanstudio.buildtest

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.sukhanstudio.buildtest.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnVerify.setOnClickListener {
            binding.tvSubtitle.text = getString(R.string.test_clicked)
        }
    }
}
