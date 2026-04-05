package ayu.pember.tugas3

import android.content.Intent
import android.os.Bundle
import android.widget.AutoCompleteTextView
import android.widget.ArrayAdapter
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.checkbox.MaterialCheckBox
import com.google.android.material.radiobutton.MaterialRadioButton
import com.google.android.material.textfield.TextInputEditText

class RegistrasiActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registrasi)

        val paketList = listOf("Silver – 1 Bulan", "Gold – 3 Bulan", "Platinum – 6 Bulan", "Diamond – 1 Tahun")
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, paketList)
        val spinnerPaket = findViewById<AutoCompleteTextView>(R.id.spinnerPaket)
        spinnerPaket.setAdapter(adapter)

        findViewById<MaterialButton>(R.id.btnRegister).setOnClickListener {

            val nama       = findViewById<TextInputEditText>(R.id.etNama).text.toString().trim()
            val noHp       = findViewById<TextInputEditText>(R.id.etNomorHp).text.toString().trim()
            val paket      = spinnerPaket.text.toString().trim()
            val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
            val selectedId = radioGroup.checkedRadioButtonId

            if (nama.isEmpty()) {
                Toast.makeText(this, "Nama tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (noHp.isEmpty()) {
                Toast.makeText(this, "Nomor telepon tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (paket.isEmpty()) {
                Toast.makeText(this, "Pilih paket membership!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (selectedId == -1) {
                Toast.makeText(this, "Pilih jenis kelamin!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val gender = findViewById<MaterialRadioButton>(selectedId).text.toString()

            val fasilitasList = mutableListOf<String>()
            if (findViewById<MaterialCheckBox>(R.id.cbPool).isChecked)            fasilitasList.add("Kolam Renang")
            if (findViewById<MaterialCheckBox>(R.id.cbSauna).isChecked)           fasilitasList.add("Sauna")
            if (findViewById<MaterialCheckBox>(R.id.cbYoga).isChecked)            fasilitasList.add("Kelas Yoga")
            if (findViewById<MaterialCheckBox>(R.id.cbPersonalTrainer).isChecked) fasilitasList.add("Personal Trainer")
            if (findViewById<MaterialCheckBox>(R.id.cbZumba).isChecked)           fasilitasList.add("Zumba")
            if (findViewById<MaterialCheckBox>(R.id.cbCrossfit).isChecked)        fasilitasList.add("Crossfit")

            val fasilitas = if (fasilitasList.isEmpty()) "Tidak ada" else fasilitasList.joinToString(", ")

            // Bungkus semua data jadi 1 objek Serializable
            val member = MemberData(nama, noHp, paket, gender, fasilitas)

            val intent = Intent(this, ProfilActivity::class.java).apply {
                putExtra("MEMBER_DATA", member)
            }
            startActivity(intent)
        }
    }
}