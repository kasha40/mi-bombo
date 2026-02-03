package com.rio.dewata.fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.rio.dewata.R

class PortalFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_portal, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<TextView>(R.id.textPortalTitle).text = getString(R.string.portal_title)

        setupSocialMediaButtons(view)
    }

    private fun setupSocialMediaButtons(view: View) {
        view.findViewById<MaterialButton>(R.id.buttonInstagram).text = getString(R.string.instagram)
        view.findViewById<MaterialButton>(R.id.buttonFacebook).text = getString(R.string.facebook)
        view.findViewById<MaterialButton>(R.id.buttonYoutube).text = getString(R.string.youtube)

        // Example: Open browser when clicked
        view.findViewById<MaterialButton>(R.id.buttonInstagram).setOnClickListener {
            openUrl("https://instagram.com")
        }

        view.findViewById<MaterialButton>(R.id.buttonFacebook).setOnClickListener {
            openUrl("https://facebook.com")
        }

        view.findViewById<MaterialButton>(R.id.buttonYoutube).setOnClickListener {
            openUrl("https://youtube.com")
        }
    }

    private fun openUrl(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }
}