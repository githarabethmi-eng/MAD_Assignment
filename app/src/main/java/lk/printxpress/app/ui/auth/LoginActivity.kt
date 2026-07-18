package lk.printxpress.app.ui.auth

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import lk.printxpress.app.data.local.AppDatabase
import lk.printxpress.app.data.repository.Repository
import lk.printxpress.app.databinding.ActivityLoginBinding
import lk.printxpress.app.ui.products.ProductsActivity
import lk.printxpress.app.util.Session
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    private lateinit var b: ActivityLoginBinding
    private lateinit var repo: Repository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(b.root)
        repo = Repository(AppDatabase.get(this))

        lifecycleScope.launch { repo.seedIfEmpty() }

        b.btnGoRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        b.btnLogin.setOnClickListener {
            val id = b.etIdentifier.text.toString()
            val pw = b.etPassword.text.toString()
            b.tvError.text = ""
            if (id.isBlank() || pw.isBlank()) {
                b.tvError.text = "Enter email/phone and password"; return@setOnClickListener
            }
            lifecycleScope.launch {
                repo.login(id, pw)
                    .onSuccess {
                        Session.userId = it.id; Session.name = it.fullName
                        Session.email = it.email; Session.phone = it.phone
                        startActivity(Intent(this@LoginActivity, ProductsActivity::class.java))
                        finish()
                    }
                    .onFailure { b.tvError.text = it.message }
            }
        }
    }
}
