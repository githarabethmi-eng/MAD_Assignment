package lk.printxpress.app.ui.account

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import lk.printxpress.app.databinding.ActivityAccountBinding
import lk.printxpress.app.ui.auth.LoginActivity
import lk.printxpress.app.util.Session

class AccountActivity : AppCompatActivity() {
    private lateinit var b: ActivityAccountBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityAccountBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.tvName.text = "Name: ${Session.name}"
        b.tvEmail.text = "Email: ${Session.email}"
        b.tvPhone.text = "Phone: ${Session.phone}"

        b.btnLogout.setOnClickListener {
            Session.clear()
            val i = Intent(this, LoginActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(i)
        }
    }
}
