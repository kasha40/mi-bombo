package com.rio.dewata.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.rio.dewata.R

class DestinationFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_destination, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupDestinationList(view)
    }

    private fun setupDestinationList(view: View) {
        view.findViewById<TextView>(R.id.textDestination1).text = getString(R.string.gwk_title)
        view.findViewById<TextView>(R.id.textDesc1).text = getString(R.string.gwk_desc)

        view.findViewById<TextView>(R.id.textDestination2).text = getString(R.string.kuta_title)
        view.findViewById<TextView>(R.id.textDesc2).text = getString(R.string.kuta_desc)

        view.findViewById<TextView>(R.id.textDestination3).text = getString(R.string.uluwatu_title)
        view.findViewById<TextView>(R.id.textDesc3).text = getString(R.string.uluwatu_desc)

        view.findViewById<TextView>(R.id.textDestination4).text = getString(R.string.tanahlot_title)
        view.findViewById<TextView>(R.id.textDesc4).text = getString(R.string.tanahlot_desc)
    }
}