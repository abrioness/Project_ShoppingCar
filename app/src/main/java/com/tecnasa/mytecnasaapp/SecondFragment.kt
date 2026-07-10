package com.tecnasa.mytecnasaapp

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

/**
 * A simple [Fragment] subclass.
 */
class SecondFragment : Fragment() {
    private var userId: Int? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Log.i(SecondFragment::class.java.simpleName, "[onAttach] - Second Fragment")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(SecondFragment::class.java.simpleName, "[onCreate] - Second Fragment")
        arguments?.let {
            userId = it.getInt("USER_ID")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.i(SecondFragment::class.java.simpleName, "[onCreateView] - Second Fragment")
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_second, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.i(SecondFragment::class.java.simpleName, "[onViewCreated] - Second Fragment")
        userId?.let {
            Log.i(SecondFragment::class.java.simpleName, "[onViewCreated] - User ID: $it")
        }
    }

    override fun onStart() {
        super.onStart()
        Log.i(SecondFragment::class.java.simpleName, "[onStart] - Second Fragment")
    }

    override fun onResume() {
        super.onResume()
        Log.i(SecondFragment::class.java.simpleName, "[onResume] - Second Fragment")
    }

    override fun onPause() {
        super.onPause()
        Log.i(SecondFragment::class.java.simpleName, "[onPause] - Second Fragment")
    }

    override fun onStop() {
        super.onStop()
        Log.i(SecondFragment::class.java.simpleName, "[onStop] - Second Fragment")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.i(SecondFragment::class.java.simpleName, "[onDestroyView] - Second Fragment")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(SecondFragment::class.java.simpleName, "[onDestroy] - Second Fragment")
    }

    override fun onDetach() {
        super.onDetach()
        Log.i(SecondFragment::class.java.simpleName, "[onDetach] - Second Fragment")
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param userId Id de Usuario.
         * @return A new instance of fragment BlankFragment.
         */
        @JvmStatic fun newInstance(userId: Int?) =
            SecondFragment().apply {
                userId?.let {
                    arguments = Bundle().apply {
                        putInt("USER_ID", it)
                    }
                }
            }
    }

}
