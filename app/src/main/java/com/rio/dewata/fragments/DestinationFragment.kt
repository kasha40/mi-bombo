package com.rio.dewata.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.rio.dewata.DestinationDetailActivity
import com.rio.dewata.adapter.DestinationAdapter
import com.rio.dewata.data.DestinationsData
import com.rio.dewata.R

class DestinationFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_destination, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recyclerViewDestinations)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val destinationAdapter = DestinationAdapter(DestinationsData.destinations) { destination ->
            openDestinationDetail(destination)
        }

        recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = destinationAdapter
            setHasFixedSize(true)
        }
    }

    private fun openDestinationDetail(destination: com.rio.dewata.model.Destination) {
        val intent = Intent(requireContext(), DestinationDetailActivity::class.java).apply {
            putExtra("DESTINATION_ID", destination.id)
            putExtra("DESTINATION_NAME", destination.name)
            putExtra("DESTINATION_DESC", destination.description)
            putExtra("DESTINATION_LAT", destination.latitude)
            putExtra("DESTINATION_LNG", destination.longitude)
        }
        startActivity(intent)
    }
}