package com.android.biosafe.ui.sos

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.android.biosafe.ActionBarController
import com.android.biosafe.databinding.FragmentSosBinding
import androidx.core.net.toUri

class SosFragment : Fragment()
{
    private var _binding: FragmentSosBinding? = null
    private val binding get() = _binding!!

    private lateinit var actionBarController: ActionBarController

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?) : View
    {

        _binding = FragmentSosBinding.inflate(inflater, container, false)
        val root: View = binding.root



        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.sosButton.setOnClickListener {
            val callIntent = Intent(Intent.ACTION_CALL, "tel:+79088538465".toUri());
            startActivity(callIntent);
        }

    }

    override fun onResume() {
        super.onResume()
        actionBarController = context as ActionBarController
        actionBarController.showActionBar(true)
        actionBarController.setActionBarTitle("SOS")
        actionBarController.showBackButton(false)
        actionBarController.showSearchButton(false)
        actionBarController.showMoreButton(false)
    }

    override fun onDestroyView()
    {
        super.onDestroyView()
        _binding = null
    }
}