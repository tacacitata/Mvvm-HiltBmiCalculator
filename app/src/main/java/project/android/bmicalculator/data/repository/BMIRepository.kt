package project.android.bmicalculator.data.repository

import project.android.bmicalculator.data.model.BMIResult

class BMIRepository {

    fun calculateBmi(weightKg: Float, heightCm: Float): BMIResult {
        if (heightCm <= 0) {
            return BMIResult(0f, "Tinggi tidak valid")
        }
        val heightM = heightCm / 100
        val bmiValue = weightKg / (heightM * heightM)
        val category = getBmiCategory(bmiValue)
        return BMIResult(value = bmiValue, category = category)
    }

    private fun getBmiCategory(bmi: Float): String {
        return when {
            bmi < 18.5 -> "Kurus"
            bmi < 25 -> "Normal"
            bmi < 30 -> "Gemuk"
            else -> "Obesitas"
        }
    }
}