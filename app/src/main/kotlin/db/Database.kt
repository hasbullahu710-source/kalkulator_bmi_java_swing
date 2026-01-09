import java.sql.Connection
import java.sql.DriverManager
import java.sql.PreparedStatement
import java.sql.ResultSet

// Object Database → Singleton untuk semua operasi MySQL
object Database {
    // Sesuaikan dengan database MySQL lu
    private const val url = "jdbc:mysql://localhost:3306/kalkulator_bmi?useSSL=false&serverTimezone=UTC"
    private const val user = "root"
    private const val pass = "" // kalau root pakai password, ganti sesuai

    init {
        try {
            // Load driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver")
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // Fungsi untuk mendapatkan koneksi
    fun getConnection(): Connection {
        return DriverManager.getConnection(url, user, pass)
    }

    // Fungsi untuk insert data BMI
    fun insertBmi(berat: Double, tinggi: Double, bmi: Double, kategori: String, tanggal: String) {
        val sql = "INSERT INTO bmi_data (berat, tinggi, bmi, kategori, tanggal) VALUES (?, ?, ?, ?, ?)"
        getConnection().use { conn ->
            conn.prepareStatement(sql).use { stmt ->
                stmt.setDouble(1, berat)
                stmt.setDouble(2, tinggi)
                stmt.setDouble(3, bmi)
                stmt.setString(4, kategori)
                stmt.setString(5, tanggal)
                stmt.executeUpdate()
            }
        }
    }

    // Fungsi untuk mengambil semua data BMI (untuk GUI tabel)
    fun getAllBmi(): List<BmiData> {
        val list = mutableListOf<BmiData>()
        val sql = "SELECT * FROM bmi_data"
        getConnection().use { conn ->
            conn.prepareStatement(sql).use { stmt ->
                val rs: ResultSet = stmt.executeQuery()
                while (rs.next()) {
                    val data = BmiData(
                        id = rs.getInt("id"),
                        berat = rs.getDouble("berat"),
                        tinggi = rs.getDouble("tinggi"),
                        bmi = rs.getDouble("bmi"),
                        kategori = rs.getString("kategori"),
                        tanggal = rs.getString("tanggal")
                    )
                    list.add(data)
                }
            }
        }
        return list
    }
}

// Data class untuk menyimpan hasil query (opsional tapi berguna untuk GUI)
data class BmiData(
    val id: Int,
    val berat: Double,
    val tinggi: Double,
    val bmi: Double,
    val kategori: String,
    val tanggal: String
)