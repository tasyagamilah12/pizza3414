package com.example.pizza_3414

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment

class HomeActivity : AppCompatActivity() {
    private fun replaceFragment(fragment: Fragment){
        val fragmmentManager = supportFragmentManager
        val fragmentTrx =fragmmentManager.beginTransaction()
        fragmentTrx.replace(R.id.FragmentContainerView, fragment)
        fragmentTrx

    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //instance
        val txtAccount : TextView = findViewById(R.id.textViewMenuAccount)
        val textMenu = findViewById<TextView>(R.id.textViewMenu)
        val textReport = findViewById<TextView>(R.id.textViewReport)
        val textTransaction = findViewById<TextView>(R.id.textViewTransaction)

        txtAccount.setOnClickListener {
            replaceFragment(AccountFragment())
        }
        textMenu.setOnClickListener {
            replaceFragment(MenuFragment())
        }
        textReport.setOnClickListener {
            replaceFragment(TransactionFragment())
        }
        txtAccount.setOnClickListener {
            replaceFragment(AccountFragment())
        }




    }
}