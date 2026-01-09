package org.example.app

fun main() {
    val conn = KoneksiDB.getConnection()

    if (conn != null) {
        println("KONEKSI BERHASIL")
    } else {
        println("KONEKSI GAGAL")
    }
}