package com.tecnasa.mytecnasaapp

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment

class RegisterFragment : Fragment(), View.OnClickListener {
    var etName: EditText? = null
    var etLastName: EditText? = null
    var etEmail: EditText? = null
    var etPassword: EditText? = null
    var etConfirmPassword: EditText? = null

    var btnRegister: Button? = null
    var btnGoToLogin: Button? = null

    var navigation: RegisterNavigation? = null

    interface RegisterNavigation {
        fun goBackToLogin()
        fun goToMain()
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        navigation = context as? RegisterNavigation
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        etName = view.findViewById(R.id.etName)
        etLastName = view.findViewById(R.id.etLastName)
        etEmail = view.findViewById(R.id.etEmail)
        etPassword = view.findViewById(R.id.etPassword)
        etConfirmPassword = view.findViewById(R.id.etConfirmPassword)

        btnRegister = view.findViewById(R.id.btnRegister)
        btnRegister?.setOnClickListener(this)

        btnGoToLogin = view.findViewById(R.id.btnGoToLogin)
        btnGoToLogin?.setOnClickListener(this)
    }

    override fun onDetach() {
        super.onDetach()
        navigation = null
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.btnRegister -> {
                when {
                    etName?.text.toString().trim().isEmpty() ->
                        etName?.error = getString(R.string.registeractivity_edttxt_text_name)
                    etLastName?.text.toString().trim().isEmpty() ->
                        etLastName?.error = getString(R.string.registeractivity_edttxt_text_lastname)
                    !etEmail?.text.toString().trim().isValidEmail() ->
                        etEmail?.error = getString(R.string.registeractivity_edttxt_text_email)
                    etPassword?.text.toString().trim().isEmpty() ->
                        etPassword?.error = getString(R.string.registeractivity_edttxt_text_password)
                    etConfirmPassword?.text.toString().trim() != etPassword?.text.toString().trim() ->
                        etConfirmPassword?.error = getString(R.string.registeractivity_edttxt_text_confirmpassword)
                    else -> {
                        navigation?.goToMain()
                    }
                }
            }
            R.id.btnGoToLogin -> {
                navigation?.goBackToLogin()
            }
        }
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @return A new instance of fragment RegisterFragment.
         */
        @JvmStatic
        fun newInstance() = RegisterFragment()
    }

}
