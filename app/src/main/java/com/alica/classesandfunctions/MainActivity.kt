package com.alica.classesandfunctions

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var myTextView: TextView
    private lateinit var myButton: Button

    private lateinit var myNameText: EditText
    private lateinit var myAgeText: EditText
    private lateinit var myJobText: EditText


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        myTextView = findViewById(R.id.textView)
        myButton = findViewById(R.id.button)
        myNameText = findViewById(R.id.nameText)
        myAgeText = findViewById(R.id.ageText)
        myJobText = findViewById(R.id.jobText)



        /*
        myButton.setOnClickListener {
            myTextView.text = "Button Clicked 2"
        }
         */

        // 1) code block,reusable 2) input 3) output - return
        test()
        mySum(10,15)
        val result = myMultiply(10,20)
        println(result)

        //Class
        val homer = Simpson("Homer",50,"Nuclear")
        homer.name = "Homer Simpson"
        homer.height = 190

        //Nullability
        var myString : String? = null
        myString = "test"
        println(myString)

        var myAge : Int? = null
        //myAge = 50
        //myAge? olarak kullanirsak null da olsa işlemi yap demek
        //myAge!! olarak kullanırsak yüzde yüz null değil olarak algilaniyor
        //println(myAge!! * 10)
        //safe call
        //println(myAge?.minus(10))
        //Son yontem ve en mantikli olan if kontrolu

        if (myAge != null){
            println(myAge * 10)
        }else {
            println("myAge is null!")
        }

        //elvis operator  ?: sembolleriyle eğer soldaki islem yapilirsa karismaz ancak null donerse sagda belirttigimiz degeri dondurur
        println(myAge?.minus(10) ?: -10)

        //let if bloguna benzer null degilse calistirir null ise calistirmaz

        myAge?.let {
            println(it * 10)
        }



    }

    fun test() {
        println("test function")
    }

    fun mySum(a:Int,b:Int){
        val myTextView = findViewById<TextView>(R.id.textView)
        myTextView.text = "Result: ${a+b}"
    }

    fun myMultiply(a:Int,b: Int) : Int {
        return a * b
    }

    fun buttonClicked(view : View){
        //Scope
        val name = myNameText.text.toString()
        val age = myAgeText.text.toString().toIntOrNull()
        val job = myJobText.text.toString()

        if (age != null){
            val simpson = Simpson(name,age,job)

            myTextView.text = "Name: ${simpson.name} Age: ${simpson.age} Job: ${simpson.job}"

        }else{
            myTextView.text = "Enter your age right format!"
        }


    }

}