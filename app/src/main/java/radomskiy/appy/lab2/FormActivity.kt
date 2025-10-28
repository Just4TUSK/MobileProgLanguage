package radomskiy.appy.lab2

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import radomskiy.appy.lab2.databinding.ActivityFormBinding
import radomskiy.appy.lab2.databinding.ActivityMainBinding

class FormActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFormBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.submitButton.setOnClickListener {
            val name = binding.nameTxt.text.toString()
            val gender = binding.spinner.selectedItem.toString()
            val darkMode = if(binding.switch1.isChecked){
                "On"
            }
            else{
                "Off"
            }
            Toast.makeText(this, "Name: $name, Gender: $gender, Dark Mode: $darkMode", Toast.LENGTH_LONG).show()
            val intent = Intent(this, InfoActivity::class.java).apply {
                putExtra("Name", name)
                putExtra("Gender", gender)
                putExtra("DarkMode", darkMode)
            }
            startActivity(intent)
        }

    }
}