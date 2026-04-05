package ayu.pember.tugas3

import java.io.Serializable

data class MemberData(
    val nama: String,
    val noHp: String,
    val paket: String,
    val gender: String,
    val fasilitas: String
) : Serializable