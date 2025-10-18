package id.ac.polbeng.supriyanto.androidkotlinapp

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import id.ac.polbeng.supriyanto.androidkotlinapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set nilai awal counter ke 0 agar lebih masuk akal
        binding.tvCounter.text = "0"
    }

    fun addNumber(v: View) {
        val currVal = binding.tvCounter.text.toString().toInt()
        binding.tvCounter.text = (currVal + 1).toString()
    }

    fun subtractNumber(v: View) {
        val currVal = binding.tvCounter.text.toString().toInt()
        val nextVal = currVal - 1

        // Cegah nilai minus (opsional)
        if (nextVal >= 0) {
            binding.tvCounter.text = nextVal.toString()
        }
    }

    fun resetNumber(v: View) {
        binding.tvCounter.text = "0"
    }
}
