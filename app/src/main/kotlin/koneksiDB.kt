package org.example.app

import java.sql.Connection
import java.sql.DriverManager

object KoneksiDB {

    private const val URL =
        "jdbc:mysql://localhost:3306/kalkulator_bmi?useSSL=false&serverTimezone=UTC"
    private const val USER = "root"
    private const val PASS = ""

    fun getConnection(): Connection? {
        return try {
            DriverManager.getConnection(URL, USER, PASS)
        } catch (e: Exception) {
            println("Koneksi GAGAL: ${e.message}")
            null
        }
    }
}