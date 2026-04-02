package com.example.fragmenttesting

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ThirdFragment: Fragment(R.layout.fragment_third) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val textview=view.findViewById<TextView>(R.id.textView3)
        val button=view.findViewById<TextView>(R.id.button3)
        val data=arguments?.getString("data")
        textview.text="${textview.text}${data}"
        button.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

    }
}