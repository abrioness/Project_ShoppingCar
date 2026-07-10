package com.tecnasa.mytecnasaapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class SignInAndSignUpActivity : AppCompatActivity(), LoginFragment.LoginNavigation,
    ForgotPasswordFragment.ForgotPasswordNavigation, RegisterFragment.RegisterNavigation {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signin_and_signup)
    }

    override fun goToForgotPassword() {
        manageTransaction(ForgotPasswordFragment.newInstance())
    }

    override fun goToRegister() {
        manageTransaction(RegisterFragment.newInstance())
    }

    override fun goToMain() {
        startActivity(
            Intent(this, MainActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        )
        finish()
    }

    override fun goBackToLogin() {
        supportFragmentManager.popBackStack()
    }

    private fun manageTransaction(fragment: Fragment, tag: String = fragment::class.java.simpleName) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainerViewLoginFlow, fragment, tag)
            .addToBackStack(null)
            .commit()
    }

}
