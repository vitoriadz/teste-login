package com.example.tfirebase.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.example.tfirebase.MainActivity
import com.example.tfirebase.R

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login) // Certifique-se de que o nome aqui é o mesmo do seu XML de login

        // Inicializa o Firebase Auth
        auth = FirebaseAuth.getInstance()

        // Mapeia os componentes do XML
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etSenha = findViewById<EditText>(R.id.etSenha)
        val btnEntrar = findViewById<Button>(R.id.btnEntrar)
        val tvRecuperarSenha = findViewById<TextView>(R.id.tvRecuperarSenha)

        // Botão de Entrar
        btnEntrar.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val senha = etSenha.text.toString().trim()

            if (email.isNotEmpty() && senha.isNotEmpty()) {
                auth.signInWithEmailAndPassword(email, senha)
                    .addOnCompleteListener(this) { task ->
                        if (task.isSuccessful) {
                            // Login deu certo, vai para a MainActivity (Home)
                            irParaHome()
                        } else {
                            Toast.makeText(this, "Erro: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                        }
                    }
            } else {
                Toast.makeText(this, "Por favor, preencha o e-mail e a senha", Toast.LENGTH_SHORT).show()
            }
        }

        // Texto de recuperar senha
        tvRecuperarSenha.setOnClickListener {
            val email = etEmail.text.toString().trim()

            if (email.isNotEmpty()) {
                auth.sendPasswordResetEmail(email)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(this, "E-mail de recuperação enviado!", Toast.LENGTH_LONG).show()
                        } else {
                            Toast.makeText(this, "Erro: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                        }
                    }
            } else {
                Toast.makeText(this, "Digite seu e-mail no campo acima para recuperar a senha", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun irParaHome() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish() // Fecha a tela de login para não voltar nela ao apertar o botão "voltar" do celular
    }
}