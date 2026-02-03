package com.rio.dewata

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.rio.dewata.R
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

class DestinationDetailActivity : AppCompatActivity() {

    private lateinit var mapView: MapView
    private lateinit var textDestinationName: TextView
    private lateinit var textDestinationDescription: TextView
    private lateinit var textCoordinates: TextView
    private lateinit var fabShare: FloatingActionButton

    private var destinationName: String = ""
    private var destinationDescription: String = ""
    private var destinationLat: Double = 0.0
    private var destinationLng: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_destination_detail)

        // Get data from intent
        getIntentData()

        // Initialize views
        initViews()

        // Setup UI
        setupUI()

        // Initialize OSM map
        initializeMap()
    }

    private fun getIntentData() {
        destinationName = intent.getStringExtra("DESTINATION_NAME") ?: "Destinasi"
        destinationDescription = intent.getStringExtra("DESTINATION_DESC") ?: ""
        destinationLat = intent.getDoubleExtra("DESTINATION_LAT", -8.4095)
        destinationLng = intent.getDoubleExtra("DESTINATION_LNG", 115.1889)
    }

    private fun initViews() {
        textDestinationName = findViewById(R.id.textDestinationName)
        textDestinationDescription = findViewById(R.id.textDestinationDescription)
        textCoordinates = findViewById(R.id.textCoordinates)
        fabShare = findViewById(R.id.fabShare)
        mapView = findViewById(R.id.mapView)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
    }

    private fun setupUI() {
        supportActionBar?.title = destinationName
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        textDestinationName.text = destinationName
        textDestinationDescription.text = destinationDescription

        // Set coordinate text
        textCoordinates.text = "$destinationLat, $destinationLng"

        // Back button
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Share button
        fabShare.setOnClickListener {
            shareDestination()
        }
    }

    private fun initializeMap() {
        // Initialize OSM Configuration
        Configuration.getInstance().userAgentValue = packageName

        mapView.setTileSource(TileSourceFactory.MAPNIK)
        mapView.setMultiTouchControls(true)

        // Set destination location
        val destinationPoint = GeoPoint(destinationLat, destinationLng)

        // Add marker for the destination
        val marker = Marker(mapView)
        marker.position = destinationPoint
        marker.title = destinationName
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        mapView.overlays.add(marker)

        // Center and zoom map to destination
        mapView.controller.setZoom(15.0)
        mapView.controller.setCenter(destinationPoint)

        // Add zoom controls
        mapView.setBuiltInZoomControls(true)
        mapView.setMultiTouchControls(true)
    }

    private fun shareDestination() {
        val shareText = """
            $destinationName
            
            $destinationDescription
            
            Lokasi: $destinationLat, $destinationLng
            
        """.trimIndent()

        val shareIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, shareText)
            type = "text/plain"
        }

        startActivity(Intent.createChooser(shareIntent, "Bagikan destinasi"))
    }

    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}