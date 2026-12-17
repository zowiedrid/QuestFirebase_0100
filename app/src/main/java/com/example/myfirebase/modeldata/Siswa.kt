package com.example.myfirebase.modeldata

data class Siswa(
    val id: Long = 0,
    val nama : String = "",
    val alamat : String = "",
    val telpon : String = ""
)


data class DetailSiswa(
    val id: Long = 0,
    val nama : String = "",
    val alamat : String = "",
    val telpon : String = ""
)

fun DetailSiswa.toDataSiswa(): Siswa {
    return Siswa(
        id = this.id,
        nama = this.nama,
        alamat = this.alamat,
        telpon = this.telpon
    )
}

fun Siswa.toDetailSiswa(): DetailSiswa {
    return DetailSiswa(
        id = this.id,
        nama = this.nama,
        alamat = this.alamat,
        telpon = this.telpon
    )
}

data class UIStateSiswa(
    val detailSiswa: DetailSiswa = DetailSiswa(),
    val isEntryValid: Boolean = false
)

fun Siswa.toUiStateSiswa(isEntryValid: Boolean = false): UIStateSiswa = UIStateSiswa(
    detailSiswa = this.toDetailSiswa(),
    isEntryValid = isEntryValid
    )
