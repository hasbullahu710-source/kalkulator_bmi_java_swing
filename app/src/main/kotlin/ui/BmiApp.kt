package org.example.app.ui

import javax.swing.*
import java.awt.*

fun main() {
    SwingUtilities.invokeLater {
        BmiApp()
    }
}

class BmiApp : JFrame("Kalkulator BMI") {

    private val beratField = JTextField()
    private val tinggiField = JTextField()
    private val hasilLabel = JLabel("Masukkan data lalu klik Hitung")

    init {
        // Set dasar window
        defaultCloseOperation = EXIT_ON_CLOSE
        setSize(400, 250)
        setLocationRelativeTo(null)
        layout = GridLayout(6, 2, 5, 5) // tambah satu baris untuk reset button

        // Input berat
        add(JLabel("Berat badan (kg):"))
        add(beratField)

        // Input tinggi
        add(JLabel("Tinggi badan (cm):"))
        add(tinggiField)

        // Tombol hitung
        val hitungButton = JButton("Hitung BMI")
        add(hitungButton)
        add(JLabel("")) // spacer

        // Tombol reset
        val resetButton = JButton("Reset")
        add(resetButton)
        add(JLabel("")) // spacer

        // Label hasil
        add(JLabel("Hasil:"))
        add(hasilLabel)

        // Aksi tombol hitung
        hitungButton.addActionListener {
            hitungBmi()
        }

        // Aksi tombol reset
        resetButton.addActionListener {
            beratField.text = ""
            tinggiField.text = ""
            hasilLabel.text = "Masukkan data lalu klik Hitung"
        }

        isVisible = true
    }

    private fun hitungBmi() {
        val berat = beratField.text.toDoubleOrNull()
        val tinggiCm = tinggiField.text.toDoubleOrNull()

        // Validasi input dengan pesan lebih jelas
        if (beratField.text.isBlank()) {
            hasilLabel.text = "Berat badan belum diisi!"
            return
        }
        if (tinggiField.text.isBlank()) {
            hasilLabel.text = "Tinggi badan belum diisi!"
            return
        }
        if (berat == null || berat <= 0) {
            hasilLabel.text = "Berat badan tidak valid!"
            return
        }
        if (tinggiCm == null || tinggiCm <= 0) {
            hasilLabel.text = "Tinggi badan tidak valid!"
            return
        }

        val tinggiM = tinggiCm / 100
        val bmi = berat / (tinggiM * tinggiM)

        val kategori = when {
            bmi < 18.5 -> "Kurus"
            bmi < 25 -> "Normal"
            bmi < 30 -> "Gemuk"
            else -> "Obesitas"
        }

        // Output hasil dengan format rapi
        hasilLabel.text = "BMI: %.2f (%s)".format(bmi, kategori)
    }
}