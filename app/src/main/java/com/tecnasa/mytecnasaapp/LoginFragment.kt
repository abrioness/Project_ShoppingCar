package com.tecnasa.mytecnasaapp

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

/**
 * A simple [Fragment] subclass.
 * Use the [LoginFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class LoginFragment : Fragment(), View.OnClickListener {
    var editTxtEmail: EditText? = null
    var editTxtPassword: EditText? = null
    var txtViewForgotPassword: TextView? = null

    private var navigation: LoginNavigation? = null

    interface LoginNavigation {
        fun goToForgotPassword()
        fun goToRegister()
        fun goToMain()
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        navigation = context as? LoginNavigation
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        editTxtEmail = view.findViewById(R.id.editTxtEmail)
        editTxtPassword = view.findViewById(R.id.editTxtPassword)
        txtViewForgotPassword = view.findViewById(R.id.txtViewForgotPassword)
        txtViewForgotPassword?.setOnClickListener(this)

        val btnInicioSesion = view.findViewById<Button>(R.id.btnInicioSesion)
        btnInicioSesion.setOnClickListener(this)

        val btnRegister = view.findViewById<Button>(R.id.btnRegister)
        btnRegister.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        when(v?.id) {
            R.id.txtViewForgotPassword -> {
                navigation?.goToForgotPassword()
            }
            R.id.btnInicioSesion -> {
                var goToMain = true

                if (!editTxtEmail?.text.toString().isValidEmail()) {
                    editTxtEmail?.error = getString(R.string.loginactivity_edttxt_text_email)
                    goToMain = false
                }

                if (editTxtPassword?.text.toString().isEmpty()) {
                    editTxtPassword?.error = getString(R.string.loginactivity_edttxt_text_password)
                    goToMain = false
                }

                if (goToMain) {
                    navigation?.goToMain()
                }
            }
            R.id.btnRegister -> {
                navigation?.goToRegister()
            }
        }
    }

    override fun onDetach() {
        super.onDetach()
        navigation = null
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @return A new instance of fragment LoginFragment.
         */
        @JvmStatic
        fun newInstance() = LoginFragment()
    }
}
