package com.dorixona.dorixona

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentContainerView
import com.dorixona.dorixona.ui.Main
import com.dorixona.dorixona.ui.Profile
import com.dorixona.dorixona.ui.Savat
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val bottomNavigationView: BottomNavigationView = findViewById(R.id.bottomNavigationView)

        // Defining the fragments
        val mainFragment = Main()
        val cartFragment = Savat()
        val profileFragment = Profile()

        // FragmentContainerView ichiga boshlang'ich fragmentni qo'shish
        if (savedInstanceState == null) {
            val initialFragment = Main()
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainerView, initialFragment)
                .commit()
        }
        // Setting the default fragment
        supportFragmentManager.beginTransaction().replace(R.id.fragmentContainerView, mainFragment).commit()

        bottomNavigationView.setOnNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_home -> {
                    openFragment(mainFragment)
                    true
                }
                R.id.menu_cart -> {
                    openFragment(cartFragment)
                    true
                }
                R.id.menu_profile -> {
                    openFragment(profileFragment)
                    true
                }
                else -> false
            }
        }
    }

    private fun openFragment(fragment: Fragment) {
        // Replace current fragment with the selected one
        supportFragmentManager.beginTransaction().replace(R.id.fragmentContainerView, fragment).commit()
    }
}