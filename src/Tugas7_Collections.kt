data class NilaiMahasiswa(
    val nim: String,
    val nama: String,
    val mataKuliah: String,
    val nilai: Int
)  //Kode tersebut menjelaskan mengenai pengisian data 10 mahasiswa dimana terdapat inisiasi identitas seperti nama,
// nim, mata kuliah

fun main() {
    // 3. Buat list berisi 10 data mahasiswa
    val listMhs = listOf(
        NilaiMahasiswa("F1D02310001", "Muhammad Syahrun Nizam", "Pemrograman", 85),
        NilaiMahasiswa("F1D02310002", "Julia Ariyani", "Pemrograman", 92),
        NilaiMahasiswa("F1D02310003", "Robi'atul Izzati", "Pemrograman", 68),
        NilaiMahasiswa("F1D02310004", "Nur Adinda Juniarti", "Pemrograman", 45),
        NilaiMahasiswa("F1D02310005", "Nurmiftah Azis", "Pemrograman", 75),
        NilaiMahasiswa("F1D02310006", "Bq Wilandri", "Pemrograman", 80),
        NilaiMahasiswa("F1D02310007", "Erika Sulistiawati", "Pemrograman", 55),
        NilaiMahasiswa("F1D02310008", "Ahmad Bintang", "Pemrograman", 70),
        NilaiMahasiswa("F1D02310009", "Dandy Harsa Fathoni", "Pemrograman", 88),
        NilaiMahasiswa("F1D02310010", "Dwi Afriza", "Pemrograman", 62)
    )
// Kode diatas menunjukkan list semua nama mahasiswa yang hendak digunakan, list of berfungsi untuk membuat daftar yang bersifat read-only, yang berarti setelah daftar ini dibuat, kita tidak dapat menambah atau menghapus elemen di dalamnya secara langsung, sehingga data tetap aman selama proses operasi berlangsung

    // 1. Tampilkan semua data mahasiswa
    println("===== DATA NILAI MAHASISWA =====")
    println("\nNo  NIM          Nama                     MataKuliah      Nilai")
    listMhs.forEachIndexed { i, mhs ->
        println("${(i + 1).toString().padEnd(3)} ${mhs.nim.padEnd(12)} ${mhs.nama.padEnd(24)} ${mhs.mataKuliah.padEnd(15)} ${mhs.nilai}")
    }
// Kode tersebut digunakan untuk menampilkan data mahasiswa secara urut, terdapat fungsi forEachIndexed, yang memungkinkan program untuk mengiterasi setiap objek mahasiswa di dalam listMhs sambil tetap melacak indeksnya (variabel i) untuk digunakan sebagai nomor urut

    // 4. Hitung rata-rata nilai keseluruhan
    val rataRata = listMhs.map { it.nilai }.average()
    //Kode tersebut adalah fungsi yang digunakan untuk menghitung rata-rata nilai mahasiswa.
    // 5. Cari mahasiswa dengan nilai tertinggi
    val tertinggi = listMhs.maxByOrNull { it.nilai }
    //Kode ini menggunakan fungsi maxByOrNull untuk mencari objek mahasiswa dengan nilai tertinggi di dalam list. Fungsi ini secara efisien membandingkan properti nilai dari setiap objek dan mengembalikan satu objek mahasiswa yang memiliki nilai paling besar.
    // 6. Cari mahasiswa dengan nilai terendah
    val terendah = listMhs.minByOrNull { it.nilai }
//Kode ini berfungsi mencari satu objek mahasiswa dengan nilai terendah dari seluruh daftar menggunakan fungsi minByOrNull. Program akan membandingkan properti nilai pada setiap objek dan langsung mengembalikan objek yang memiliki nilai paling kecil.
    println("\n===== STATISTIK =====")
    println("Total Mahasiswa : ${listMhs.size}")
    println("Rata-rata Nilai : $rataRata")
    println("Nilai Tertinggi : ${tertinggi?.nilai} (${tertinggi?.nama})")
    println("Nilai Terendah  : ${terendah?.nilai} (${terendah?.nama})")

    // 2. Filter mahasiswa yang lulus (nilai >= 70)
    println("\n===== MAHASISWA LULUS =====")
    val lulus = listMhs.filter { it.nilai >= 70 }
    lulus.forEachIndexed { i, mhs ->
        println("${i + 1}. ${mhs.nama} - ${mhs.nilai} (${getGrade(mhs.nilai)})")
    }
//Potongan kode ini bertujuan menyaring data mahasiswa yang lulus dengan kriteria nilai 70 ke atas menggunakan fungsi filter, kemudian menampilkan hasilnya secara terstruktur dengan forEachIndexed yang menyertakan nomor urut dan konversi nilai angka ke huruf melalui fungsi getGrade.
    // 3. Filter mahasiswa yang tidak lulus (nilai < 70)
    println("\n===== MAHASISWA TIDAK LULUS =====")
    val tidakLulus = listMhs.filter { it.nilai < 70 }
    tidakLulus.forEach { println("- ${it.nama} (Nilai: ${it.nilai})") }
//kode ini berfungsi untuk menyaring dan menampilkan daftar mahasiswa yang belum mencapai standar kelulusan (nilai di bawah 70) dengan menggunakan fungsi filter untuk menyeleksi data, kemudian mencetaknya ke konsol melalui iterasi forEach.
    // 7. Urutkan berdasarkan nilai (ascending dan descending)
    println("\n===== URUTAN DESCENDING (TERTINGGI) =====")
    listMhs.sortedByDescending { it.nilai }.forEach { println("${it.nilai} - ${it.nama}") }
//Kode ini berfungsi untuk mengurutkan daftar mahasiswa berdasarkan nilai dari yang terbesar ke terkecil menggunakan sortedByDescending, kemudian mencetak hasilnya satu per satu dengan format nilai diikuti nama.
    println("\n===== URUTAN ASCENDING (TERENDAH) =====")
    listMhs.sortedBy { it.nilai }.forEach { println("${it.nilai} - ${it.nama}") }
//Kode ini berfungsi untuk mengurutkan daftar mahasiswa berdasarkan nilai dari yang terkecil ke terbesar menggunakan sortedBy, kemudian mencetak hasilnya satu per satu dengan format nilai diikuti nama.
    // 8. Kelompokkan mahasiswa berdasarkan grade (A/B/C/D/E)
    val groupGrade = listMhs.groupBy { getGrade(it.nilai) }
    // 9. Hitung jumlah mahasiswa per grade
    println("\n===== JUMLAH PER GRADE =====")
    listOf("A", "B", "C", "D", "E").forEach { g ->
        val jumlah = groupGrade[g]?.size ?: 0
        println("Grade $g: $jumlah mahasiswa")
    }

    // 10. Cari mahasiswa berdasarkan nama (contains)
    val keyword = "Nur"
    val hasilCari = listMhs.filter { it.nama.contains(keyword, ignoreCase = true) }
    println("\n===== HASIL PENCARIAN NAMA '$keyword' =====")
    hasilCari.forEach { println("NIM: ${it.nim} | Nama: ${it.nama}") }
}
//Bagian kode ini menjalankan dua operasi terakhir: pengelompokan berdasarkan grade dan pencarian data. Pertama, fungsi groupBy digunakan untuk mengelompokkan objek mahasiswa ke dalam sebuah map berdasarkan nilai grade, kemudian program melakukan perulangan untuk menghitung serta menampilkan jumlah mahasiswa di setiap kategori grade (A hingga E) . Selanjutnya, program menjalankan fitur pencarian dengan fungsi filter dan contains untuk menyaring daftar mahasiswa yang namanya mengandung kata kunci "Nur", lalu mencetak hasilnya ke layar .
// Fungsi pembantu untuk menentukan grade sesuai instruksi
fun getGrade(nilai: Int): String {
    return when {
        nilai >= 85 -> "A"
        nilai >= 75 -> "B"
        nilai >= 65 -> "C"
        nilai >= 50 -> "D"
        else -> "E"
    }
}

//Fungsi getGrade ini menggunakan struktur kendali when untuk mengonversi nilai angka mahasiswa menjadi klasifikasi huruf (grade) secara dinamis berdasarkan ambang batas yang ditentukan. Logika di dalamnya mengevaluasi nilai input dari yang tertinggi ke terendah, di mana nilai 85 ke atas mendapatkan predikat "A", diikuti oleh "B" untuk 75 ke atas, "C" untuk 65 ke atas, "D" untuk 50 ke atas, dan sisanya otomatis dikategorikan sebagai "E".