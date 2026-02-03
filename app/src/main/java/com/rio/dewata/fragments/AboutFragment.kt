package com.rio.dewata.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.rio.dewata.R

class AboutFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_about, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<TextView>(R.id.textAboutTitle).text = getString(R.string.about_title)
        view.findViewById<TextView>(R.id.textAboutDescription).text = getString(R.string.about_description)
        view.findViewById<TextView>(R.id.textVersion).text = getString(R.string.version)
        view.findViewById<TextView>(R.id.textDeveloper).text = getString(R.string.developer)
    }
}