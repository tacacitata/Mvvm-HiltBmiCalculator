package project.android.bmicalculator.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import project.android.bmicalculator.data.model.BMIResult
import project.android.bmicalculator.data.repository.BMIRepository
import javax.inject.Inject

@HiltViewModel
class BmiViewModel @Inject constructor(
    private val repository: BMIRepository // Repository di-inject oleh Hilt
) : ViewModel() {

    // LiveData untuk menampung hasil BMI yang akan diobservasi oleh View
    private val _bmiResult = MutableLiveData<BMIResult>()
    val bmiResult: LiveData<BMIResult> = _bmiResult

    // LiveData untuk menampilkan pesan error
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun calculate(weightStr: String, heightStr: String) {
        val weight = weightStr.toFloatOrNull()
        val height = heightStr.toFloatOrNull()

        if (weight == null || height == null || weight <= 0 || height <= 0) {
            _error.value = "Input tidak valid. Harap masukkan angka yang benar."
            return
        }

        // Memanggil fungsi dari repository untuk melakukan kalkulasi
        val result = repository.calculateBmi(weight, height)
        _bmiResult.value = result
    }
}