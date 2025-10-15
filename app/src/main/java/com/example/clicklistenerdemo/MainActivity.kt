package com.example.clicklistenerdemo

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.clicklistenerdemo.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityMainBinding
    private var clickCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Method 1: Traditional OnClickListener (implementing interface)
        binding.btnTraditional.setOnClickListener(this)

        // Method 2: View Binding with anonymous object
        binding.btnViewBinding.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                handleButtonClick("View Binding Method")
                showToast("View Binding click detected!")
            }
        })

        // Method 3: Lambda Expression (Recommended - Modern approach)
        binding.btnLambda.setOnClickListener {
            handleButtonClick("Lambda Method")
            animateButton(it as Button)
        }

        // Method 4: Method Reference
        binding.btnTraditional.setOnLongClickListener(::onLongClick)
    }

    // Method 1: Traditional onClick implementation
    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.btnTraditional -> {
                handleButtonClick("Traditional Method")
                showToast("Traditional onClick called!")
            }
        }
    }

    // Method 4: Method reference for long click
    private fun onLongClick(v: View?): Boolean {
        when (v?.id) {
            R.id.btnTraditional -> {
                showToast("Long press detected!")
                resetCounter()
                return true
            }
        }
        return false
    }

    private fun handleButtonClick(methodName: String) {
        clickCount++
        val resultText = """
            Method: $methodName
            Total Clicks: $clickCount
            Time: ${System.currentTimeMillis()}
        """.trimIndent()

        binding.tvResult.text = resultText
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun animateButton(button: Button) {
        button.animate()
            .scaleX(0.9f)
            .scaleY(0.9f)
            .setDuration(100)
            .withEndAction {
                button.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(100)
                    .start()
            }
            .start()
    }

    private fun resetCounter() {
        clickCount = 0
        binding.tvResult.text = "Counter reset! Click any button to start."
        showToast("Counter has been reset!")
    }
}