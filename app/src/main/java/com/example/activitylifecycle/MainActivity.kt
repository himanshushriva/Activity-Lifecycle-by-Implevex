package com.example.activitylifecycle

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    var count = 0
    val textView: TextView by lazy { findViewById(R.id.txtCounter) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        /*setContentView(R.layout.activity_main)

        Toast.makeText(this, "oncreate", Toast.LENGTH_SHORT).show()

        val button: Button = findViewById(R.id.btnIncrease) //this line can also be declared using by lazy keyword

        button.setOnClickListener {
            increase()
        }*/

        println("onCreate is called")

    }

    /*private fun increase() {
        count++
        textView.text = "Count: $count"
    }

    private fun toastFunction(message: String) {
        Toast.makeText(this, "$message", Toast.LENGTH_SHORT).show()
    }*/


    override fun onStart() {
        super.onStart()
        //toastFunction("onStart")
        println("onStart is called")
    }

    override fun onResume() {
        super.onResume()
        //toastFunction("OnResume")
        println("onResume is called")
    }

    override fun onPause() {
        super.onPause()
        //toastFunction("onPause")
        println("onPause is called")
    }

    override fun onStop() {
        super.onStop()
        //toastFunction("onStop")
        println("onStop is called")
    }

    override fun onRestart() {
        super.onRestart()
        //toastFunction("onRestart")
        println("onRestart is called")
    }

    override fun onDestroy() {
        super.onDestroy()
        //toastFunction("onDestroy")
        println("onDestroy is called")
    }

}