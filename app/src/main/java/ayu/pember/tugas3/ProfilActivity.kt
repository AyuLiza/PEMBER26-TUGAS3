package ayu.pember.tugas3

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class ProfilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        // Terima objek Serializable
        val member = intent.getSerializableExtra("MEMBER_DATA") as? MemberData

        findViewById<TextView>(R.id.tvNama).text   = member?.nama      ?: "-"
        findViewById<TextView>(R.id.tvNim).text    = member?.noHp      ?: "-"
        findViewById<TextView>(R.id.tvProdi).text  = member?.paket     ?: "-"
        findViewById<TextView>(R.id.tvGender).text = member?.gender    ?: "-"
        findViewById<TextView>(R.id.tvHobi).text   = member?.fasilitas ?: "-"

        findViewById<MaterialButton>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }
}