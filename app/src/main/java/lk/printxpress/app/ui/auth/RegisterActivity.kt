package lk.printxpress.app.ui.auth

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import lk.printxpress.app.data.local.AppDatabase
import lk.printxpress.app.data.repository.Repository
import lk.printxpress.app.databinding.ActivityRegisterBinding
import lk.printxpress.app.ui.products.ProductsActivity
import lk.printxpress.app.util.Session
import lk.printxpress.app.util.Validators
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {
    private lateinit var b: ActivityRegisterBinding
    private lateinit var repo: Repository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(b.root)
        repo = Repository(AppDatabase.get(this))

        b.btnRegister.setOnClickListener {
            val name = b.etName.text.toString()
            val email = b.etEmail.text.toString()
            val phone = b.etPhone.text.toString()
            val pw = b.etPassword.text.toString()

            b.etName.error = null; b.etEmail.error = null
            b.etPhone.error = null; b.etPassword.error = null
            var ok = true
            if (!Validators.name(name)) { b.etName.error = "At least 3 characters"; ok = false }
            if (!Validators.email(email)) { b.etEmail.error = "Enter a valid email"; ok = false }
            if (!Validators.phone(phone)) { b.etPhone.error = "Valid SL phone e.g. 0771234567"; ok = false }
            if (!Validators.password(pw)) { b.etPassword.error = "Min 6 characters"; ok = false }
            if (!ok) return@setOnClickListener

            lifecycleScope.launch {
                repo.register(name, email, phone, pw)
                    .onSuccess {
                        Session.userId = it.id; Session.name = it.fullName
                        Session.email = it.email; Session.phone = it.phone
                        startActivity(Intent(this@RegisterActivity, ProductsActivity::class.java))
                        finishAffinity()
                    }
                    .onFailure { b.tvError.text = it.message }
            }
        }
    }
}
