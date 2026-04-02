package com.example.fragmenttesting

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class SecondFragment: Fragment(R.layout.fragment_second) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
       val textview=view.findViewById<TextView>(R.id.textView2)
        val data=arguments?.getString("data")
        textview.text="${textview.text}${data}"
    }
}