package com.example.fragmenttesting

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class SecondFragment: Fragment(R.layout.fragment_second) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
       val textview=view.findViewById<TextView>(R.id.textView2)
        val data=arguments?.getString("data")
        textview.text="${textview.text}${data}"
        val editText=view.findViewById<EditText>(R.id.editText2)
        val button=view.findViewById<Button>(R.id.button2)
        button.setOnClickListener {
            val getData=editText.text.toString()
            val bundle=Bundle()
            bundle.putString("data",getData)
            val fragment=ThirdFragment()
            fragment.arguments=bundle
            parentFragmentManager.beginTransaction()
                .apply {
                    replace(R.id.frameLayout,fragment)
                    addToBackStack(null)
                    commit()
                }
        }
    }
}