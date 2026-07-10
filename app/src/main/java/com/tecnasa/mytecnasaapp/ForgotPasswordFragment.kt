package com.tecnasa.mytecnasaapp

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment

/**
 * A simple [Fragment] subclass.
 * Use the [ForgotPasswordFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ForgotPasswordFragment : Fragment(), View.OnClickListener {
    var editTxtEmail: EditText? = null

    interface ForgotPasswordNavigation {
        fun goBackToLogin()
        fun goToMain()
    }

    private var navigation: ForgotPasswordNavigation? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        navigation = context as? ForgotPasswordNavigation
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_forgot_password, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        editTxtEmail = view.findViewById(R.id.editTxtEmail)

        val btnRecoveryPass = view.findViewById<Button>(R.id.btnRecoveryPass)
        btnRecoveryPass.setOnClickListener(this)
    }

    override fun onDetach() {
        super.onDetach()
        navigation = null
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.btnRecoveryPass -> {
                if (editTxtEmail?.text.toString().isValidEmail()) {
                    navigation?.goBackToLogin()
                } else {
                    editTxtEmail?.error = getString(R.string.loginactivity_edttxt_text_email)
                }
            }
        }
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @return A new instance of fragment ForgotPasswordFragment.
         */
        @JvmStatic
        fun newInstance() = ForgotPasswordFragment()
    }
}
