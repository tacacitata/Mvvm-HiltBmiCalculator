package project.android.bmicalculator.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import dagger.hilt.android.AndroidEntryPoint
import project.android.bmicalculator.R
import project.android.bmicalculator.databinding.ActivityMainBinding
import project.android.bmicalculator.viewmodel.BmiViewModel
import android.view.View
import android.widget.Toast

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    // Dapatkan instance ViewModel menggunakan delegasi KTX
    private val viewModel: BmiViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        setupObservers()
    }

    private fun setupListeners() {
        binding.buttonHitung.setOnClickListener {
            val weight = binding.etBeratBadan.text.toString()
            val height = binding.etTinggiBadan.text.toString()
            viewModel.calculate(weight, height)
        }
        binding.buttonInfoPengembang.setOnClickListener {
            showInfoBottomSheet()
        }
    }

    private fun setupObservers() {
        // Observasi perubahan pada bmiResult
        viewModel.bmiResult.observe(this) { result ->

            binding.layoutInput.visibility = View.GONE
            binding.layoutResult.visibility = View.VISIBLE

            binding.tvResultNilai.text = String.format("Nilai BMI Anda: %.2f", result.value)
            binding.tvResultKategori.text = "Kategori BMI: ${result.category}"
        }

        // Observasi pesan error
        viewModel.error.observe(this) { errorMessage ->
            Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show()
        }
    }

    // Fungsi untuk kembali ke halaman input
    fun resetCalculator(view: View) {
        binding.layoutInput.visibility = View.VISIBLE
        binding.layoutResult.visibility = View.GONE
        binding.etBeratBadan.text.clear()
        binding.etTinggiBadan.text.clear()
    }

    private fun showInfoBottomSheet() {
        val infoSheet = InfoBottomSheetFragment()
        infoSheet.show(supportFragmentManager, "InfoBottomSheetFragment")
    }
}

//Nama: Rucita
//NIM: 10122199
//Kelas: PA3