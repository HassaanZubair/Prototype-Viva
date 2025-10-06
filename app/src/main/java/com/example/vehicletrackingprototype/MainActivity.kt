package com.example.vehicletrackingprototype

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MainActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap
    private lateinit var txtLocation: TextView
    private lateinit var btnOpenForm: Button
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    private val LOCATION_PERMISSION_REQUEST_CODE = 1
    private val karachiLocation = LatLng(24.9126792, 67.1380593)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtLocation = findViewById(R.id.txtLocation)
        btnOpenForm = findViewById(R.id.btnOpenForm)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        val mapFragment = supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        btnOpenForm.setOnClickListener {
            val i = Intent(this, StudentFormActivity::class.java)
            startActivity(i)
        }
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                LOCATION_PERMISSION_REQUEST_CODE
            )
        } else {
            showLocation()
        }
    }


/*    private fun showLocation() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                LOCATION_PERMISSION_REQUEST_CODE
            )
            return
        }

        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            val pos = if (location != null) {
                LatLng(location.latitude, location.longitude)
            } else {
                karachiLocation
            }

            mMap.clear()
            mMap.addMarker(MarkerOptions().position(pos).title("You are here"))
            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(pos, 15f))
            txtLocation.text = "Lat: ${pos.latitude}, Lng: ${pos.longitude}"
        }.addOnFailureListener {
            mMap.clear()
            mMap.addMarker(MarkerOptions().position(karachiLocation).title("Fallback: Karachi"))
            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(karachiLocation, 15f))
            txtLocation.text = "Lat: ${karachiLocation.latitude}, Lng: ${karachiLocation.longitude}"
            Toast.makeText(this, "Failed to get GPS. Showing Karachi", Toast.LENGTH_SHORT).show()
        }
    }*/


    private fun showLocation() {
        val pos = karachiLocation

        mMap.addMarker(MarkerOptions().position(pos).title("Karachi"))
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(pos, 15f))
        txtLocation.text = "Lat: ${pos.latitude}, Lng: ${pos.longitude}"
    }






    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                showLocation()
            } else {

                mMap.addMarker(MarkerOptions().position(karachiLocation).title("Fallback: Karachi"))
                mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(karachiLocation, 15f))
                txtLocation.text = "Lat: ${karachiLocation.latitude}, Lng: ${karachiLocation.longitude}"
                Toast.makeText(this, "Permission denied. Showing Karachi", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
