package com.example.myfirstappbp2

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class TabAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
    private val tabTitles = arrayOf("Berita", "Pengumuman")
    private val fragments = listOf(BeritaFragment(), PengumumanFragment())
    override fun getItemCount(): Int = fragments.size
    override fun createFragment(position: Int): Fragment {
        return fragments[position]
    }

    fun getTabTitle(position: Int): String {
        return tabTitles[position]
    }
}