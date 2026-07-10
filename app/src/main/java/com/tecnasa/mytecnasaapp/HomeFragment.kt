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
class HomeFragment : Fragment() {

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Log.i(HomeFragment::class.java.simpleName, "[onAttach] - Second Fragment")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(HomeFragment::class.java.simpleName, "[onCreate] - Second Fragment")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.i(HomeFragment::class.java.simpleName, "[onCreateView] - Second Fragment")
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.i(HomeFragment::class.java.simpleName, "[onViewCreated] - Second Fragment")
    }

    override fun onStart() {
        super.onStart()
        Log.i(HomeFragment::class.java.simpleName, "[onStart] - Second Fragment")
    }

    override fun onResume() {
        super.onResume()
        Log.i(HomeFragment::class.java.simpleName, "[onResume] - Second Fragment")
    }

    override fun onPause() {
        super.onPause()
        Log.i(HomeFragment::class.java.simpleName, "[onPause] - Second Fragment")
    }

    override fun onStop() {
        super.onStop()
        Log.i(HomeFragment::class.java.simpleName, "[onStop] - Second Fragment")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.i(HomeFragment::class.java.simpleName, "[onDestroyView] - Second Fragment")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(HomeFragment::class.java.simpleName, "[onDestroy] - Second Fragment")
    }

    override fun onDetach() {
        super.onDetach()
        Log.i(HomeFragment::class.java.simpleName, "[onDetach] - Second Fragment")
    }

}
