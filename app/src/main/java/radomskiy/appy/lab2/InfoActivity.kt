package radomskiy.appy.lab2

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import radomskiy.appy.lab2.databinding.ActivityFormBinding
import radomskiy.appy.lab2.databinding.ActivityInfoBinding

class InfoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityInfoBinding
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityInfoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("Name")
        val gender = intent.getStringExtra("Gender")
        val darkMode = intent.getStringExtra("DarkMode")

        binding.editMultiLine.setText("Name: $name\nGender: $gender\nDark Mode: $darkMode")
    }
}