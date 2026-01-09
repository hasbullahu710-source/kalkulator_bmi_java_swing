import javax.swing.*
import javax.swing.table.DefaultTableModel
import java.awt.*
import java.time.LocalDate

fun main() {
    SwingUtilities.invokeLater {
        val frame = JFrame("Kalkulator BMI")
        frame.defaultCloseOperation = JFrame.EXIT_ON_CLOSE
        frame.setSize(600, 400)
        frame.layout = BorderLayout(10, 10)
        frame.rootPane.border = BorderFactory.createEmptyBorder(10, 10, 10, 10)

        // Panel input dan tombol
        val inputPanel = JPanel(GridLayout(4, 2, 10, 10)) // 4 baris: berat, tinggi, tombol hitung, tombol reset
        inputPanel.add(JLabel("Berat (kg):"))
        val beratField = JTextField()
        inputPanel.add(beratField)

        inputPanel.add(JLabel("Tinggi (m / cm):"))
        val tinggiField = JTextField()
        inputPanel.add(tinggiField)

        val hitungButton = JButton("Hitung & Simpan")
        inputPanel.add(hitungButton)

        val resetButton = JButton("Reset")
        inputPanel.add(resetButton)

        val hasilLabel = JLabel("Hasil: ")
        hasilLabel.font = Font("Arial", Font.BOLD, 16)
        inputPanel.add(hasilLabel)

        frame.add(inputPanel, BorderLayout.NORTH)

        // Panel tabel
        val columnNames = arrayOf("ID", "Berat", "Tinggi", "BMI", "Kategori", "Tanggal")
        val tableModel = DefaultTableModel(columnNames, 0)
        val table = JTable(tableModel)
        val scrollPane = JScrollPane(table)
        frame.add(scrollPane, BorderLayout.CENTER)

        // Fungsi untuk load data dari database ke tabel
        fun loadData() {
            tableModel.setRowCount(0)
            val dataList = Database.getAllBmi()
            for (data in dataList) {
                tableModel.addRow(arrayOf(data.id, data.berat, data.tinggi, data.bmi, data.kategori, data.tanggal))
            }
        }

        // Load data pertama kali saat GUI muncul
        loadData()

        // Event tombol Hitung & Simpan
        hitungButton.addActionListener {
            val berat = beratField.text.toDoubleOrNull()
            val tinggiInput = tinggiField.text.toDoubleOrNull()

            if (berat == null || tinggiInput == null || berat <= 0 || tinggiInput <= 0) {
                JOptionPane.showMessageDialog(frame, "Masukkan berat & tinggi valid (>0)")
                return@addActionListener
            }

            // Konversi tinggi > 3 diasumsikan cm → m
            val tinggi = if (tinggiInput > 3) tinggiInput / 100 else tinggiInput
            val bmi = berat / (tinggi * tinggi)
            val kategori = when {
                bmi < 18.5 -> "Kurus"
                bmi < 25 -> "Normal"
                bmi < 30 -> "Gemuk"
                else -> "Obesitas"
            }

            // Tampilkan hasil
            hasilLabel.text = "Hasil: %.2f (%s)".format(bmi, kategori)

            // Simpan ke database + refresh tabel
            try {
                Database.insertBmi(berat, tinggi, bmi, kategori, LocalDate.now().toString())
                loadData()
                JOptionPane.showMessageDialog(frame, "Data berhasil disimpan!")
            } catch (e: Exception) {
                JOptionPane.showMessageDialog(frame, "Gagal menyimpan ke database:\n${e.message}")
                e.printStackTrace()
            }
        }

        // Event tombol Reset
        resetButton.addActionListener {
            beratField.text = ""
            tinggiField.text = ""
            hasilLabel.text = "Hasil: "
        }

        // Tampilkan GUI
        frame.isVisible = true
    }
}