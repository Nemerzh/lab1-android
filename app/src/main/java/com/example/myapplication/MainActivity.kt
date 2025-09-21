package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Поля введення
        val inputH = findViewById<EditText>(R.id.inputH)
        val inputC = findViewById<EditText>(R.id.inputC)
        val inputS = findViewById<EditText>(R.id.inputS)
        val inputN = findViewById<EditText>(R.id.inputN)
        val inputO = findViewById<EditText>(R.id.inputO)
        val inputW = findViewById<EditText>(R.id.inputW)
        val inputA = findViewById<EditText>(R.id.inputA)

        // Кнопка
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)

        // Вивід результатів
        // Суха маса
        val outHd = findViewById<TextView>(R.id.outHd)
        val outCd = findViewById<TextView>(R.id.outCd)
        val outSd = findViewById<TextView>(R.id.outSd)
        val outNd = findViewById<TextView>(R.id.outNd)
        val outOd = findViewById<TextView>(R.id.outOd)
        val outAd = findViewById<TextView>(R.id.outAd)

        // Горюча маса
        val outHg = findViewById<TextView>(R.id.outHg)
        val outCg = findViewById<TextView>(R.id.outCg)
        val outSg = findViewById<TextView>(R.id.outSg)
        val outNg = findViewById<TextView>(R.id.outNg)
        val outOg = findViewById<TextView>(R.id.outOg)

        // Q
        val outQr = findViewById<TextView>(R.id.outQr)
        val outQd = findViewById<TextView>(R.id.outQd)
        val outQdaf = findViewById<TextView>(R.id.outQdaf)

        // Koef
        val outKoefRawToDry = findViewById<TextView>(R.id.outKoefRawToDry)
        val outKoefRawToAchFree = findViewById<TextView>(R.id.outKoefRawToAchFree)

        // oil
        val outHrm = findViewById<TextView>(R.id.outHrm)
        val outCrm = findViewById<TextView>(R.id.outCrm)
        val outSrm = findViewById<TextView>(R.id.outSrm)
        val outOrm = findViewById<TextView>(R.id.outOrm)
        val outVrm = findViewById<TextView>(R.id.outVrm)
        val outArm = findViewById<TextView>(R.id.outArm)
        val outQrm = findViewById<TextView>(R.id.outQrm)

        btnCalculate.setOnClickListener {
            try {
                // Зчитування
                val H = inputH.text.toString().toDoubleOrNull() ?: 0.0
                val C = inputC.text.toString().toDoubleOrNull() ?: 0.0
                val S = inputS.text.toString().toDoubleOrNull() ?: 0.0
                val N = inputN.text.toString().toDoubleOrNull() ?: 0.0
                val O = inputO.text.toString().toDoubleOrNull() ?: 0.0
                val W = inputW.text.toString().toDoubleOrNull() ?: 0.0
                val A = inputA.text.toString().toDoubleOrNull() ?: 0.0

                // --- Коефіцієнти ---
                val kDry = koefRawToDry(W)
                val kAchFree = koefRawToAchFree(W, A)

                // --- Склад сухої маси ---
                val H_d = H * kDry
                val C_d = C * kDry
                val S_d = S * kDry
                val N_d = N * kDry
                val O_d = O * kDry
                val A_d = A * kDry

                // --- Склад горючої маси ---
                val H_g = H * kAchFree
                val C_g = C * kAchFree
                val S_g = S * kAchFree
                val N_g = N * kAchFree
                val O_g = O * kAchFree

                // --- Теплота згорання ---
                val Qr = lowerHeatRaw(C, H, O, S, W) // робоча
                val Qd = lowerHeatDry(C, H, O, S, W) // суха
                val Qdaf = lowerHeatAchFree(C, H, O, S, W, A) // горюча

                val KoefRToD = koefRawToDry(W)
                val KoefRToAF = koefRawToAchFree(W, A)

                // Суха маса
                outHd.text = "H = %.2f %%".format(H_d)
                outCd.text = "C = %.2f %%".format(C_d)
                outSd.text = "S = %.2f %%".format(S_d)
                outNd.text = "N = %.2f %%".format(N_d)
                outOd.text = "O = %.2f %%".format(O_d)
                outAd.text = "A = %.2f %%".format(A_d)

                // Горюча маса
                outHg.text = "H = %.2f %%".format(H_g)
                outCg.text = "C = %.2f %%".format(C_g)
                outSg.text = "S = %.2f %%".format(S_g)
                outNg.text = "N = %.2f %%".format(N_g)
                outOg.text = "O = %.2f %%".format(O_g)

                // Q
                outQr.text = "Qr = %.2f МДж/кг".format(Qr)
                outQd.text = "Qd = %.2f МДж/кг".format(Qd)
                outQdaf.text = "Qdaf = %.2f МДж/кг".format(Qdaf)

                // Koef
                outKoefRawToDry.text = "raw to dry = %.2f %%".format(KoefRToD)
                outKoefRawToAchFree.text = "raw to ach free = %.2f %%".format(KoefRToAF)

                // oil
                outHrm.text = "H = %.2f %%".format(10.96)
                outCrm.text = "C = %.2f %%".format(83.66)
                outSrm.text = "S = %.2f %%".format(2.45)
                outOrm.text = "O = %.2f %%".format(0.68)
                outVrm.text = "V = %.2f".format(326.13)
                outArm.text = "A = %.2f %%".format(1.96)
                outQrm.text = "Q = %.2f %%".format(0.15)

            } catch (e: Exception) {

            }
        }
    }

    // --- Формули ---
    private fun koefRawToDry(W: Double): Double {
        return 100.0 / (100.0 - W)
    }

    private fun koefRawToAchFree(W: Double, A: Double): Double {
        return 100.0 / (100.0 - W - A)
    }

    private fun lowerHeatRaw(C: Double, H: Double, O: Double, S: Double, W: Double): Double {
        val heat = 339 * C + 1030 * H - 108.8 * (O - S) - 25 * W
        return heat / 1000.0
    }

    private fun lowerHeatDry(C: Double, H: Double, O: Double, S: Double, W: Double): Double {
        return (lowerHeatRaw(C, H, O, S, W) + 0.025 * W) * (100 / (100 - W))
    }

    private fun lowerHeatAchFree(C: Double, H: Double, O: Double, S: Double, W: Double, A: Double): Double {
        return (lowerHeatRaw(C, H, O, S, W) + 0.025 * W) * (100 / (100 - W - A))
    }
}
