package com.tecnasa.mytecnasaapp

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [BlankFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class BlankFragment : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Log.i(BlankFragment::class.java.simpleName, "[onAttach] - Second Fragment")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(BlankFragment::class.java.simpleName, "[onCreate] - Second Fragment")
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        Log.i(BlankFragment::class.java.simpleName, "[onCreateView] - Second Fragment")
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_blank, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.i(BlankFragment::class.java.simpleName, "[onViewCreated] - Second Fragment")
    }

    override fun onStart() {
        super.onStart()
        Log.i(BlankFragment::class.java.simpleName, "[onStart] - Second Fragment")
    }

    override fun onResume() {
        super.onResume()
        Log.i(BlankFragment::class.java.simpleName, "[onResume] - Second Fragment")
    }

    override fun onPause() {
        super.onPause()
        Log.i(BlankFragment::class.java.simpleName, "[onPause] - Second Fragment")
    }

    override fun onStop() {
        super.onStop()
        Log.i(BlankFragment::class.java.simpleName, "[onStop] - Second Fragment")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.i(BlankFragment::class.java.simpleName, "[onDestroyView] - Second Fragment")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(BlankFragment::class.java.simpleName, "[onDestroy] - Second Fragment")
    }

    override fun onDetach() {
        super.onDetach()
        Log.i(BlankFragment::class.java.simpleName, "[onDetach] - Second Fragment")
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment BlankFragment.
         */
        @JvmStatic fun newInstance(param1: String, param2: String) =
                BlankFragment().apply {
                    arguments = Bundle().apply {
                        putString(ARG_PARAM1, param1)
                        putString(ARG_PARAM2, param2)
                    }
                }
    }
}