package com.android.biosafe.ui.map

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.android.biosafe.R
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.android.biosafe.ActionBarController
import com.android.biosafe.databinding.FragmentMapBinding
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment


class MapFragment : Fragment(), OnMapReadyCallback
{
    private var _binding: FragmentMapBinding? = null
    private val binding get() = _binding!!

    private lateinit var actionBarController: ActionBarController

    private lateinit var mapFragment: SupportMapFragment
    private var googleMap: GoogleMap? = null




    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?) : View {
        actionBarController = context as ActionBarController
        _binding = FragmentMapBinding.inflate(inflater, container, false)

        val root: View = binding.root
        return root
    }


    override fun onMapReady(map: GoogleMap) {
        googleMap = map

        map.uiSettings.isCompassEnabled = true
        map.uiSettings.isZoomControlsEnabled = true

    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?)
    {
        super.onViewCreated(view, savedInstanceState)
        actionBarController.showActionBar(false)

        mapFragment = childFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }


    override fun onDestroyView()
    {
        super.onDestroyView()
        _binding = null
    }
}