package com.pab.batik_nusantara.ui.profile

import android.content.Intent
import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import com.google.android.material.card.MaterialCardView
import com.pab.batik_nusantara.ChangePass
import com.pab.batik_nusantara.Login
import com.pab.batik_nusantara.R
import com.pab.batik_nusantara.auth.SessionManager
import java.io.File

class ProfileFragment : Fragment() {

    private lateinit var sessionManager: SessionManager
    private lateinit var tvFullnameProfile: TextView
    private lateinit var tvEmailProfile: TextView
    private lateinit var ivProfilePicture: ImageView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sessionManager = SessionManager(requireContext())
        tvFullnameProfile = view.findViewById(R.id.tvFullnameProfile)
        tvEmailProfile = view.findViewById(R.id.tvEmailProfile)
        ivProfilePicture = view.findViewById(R.id.ivProfilePicture)

        val editProfile = view.findViewById<MaterialCardView>(R.id.editProfile)
        val changePass = view.findViewById<MaterialCardView>(R.id.changePass)
        val logoutCard = view.findViewById<MaterialCardView>(R.id.logout)

        updateUI()

        editProfile.setOnClickListener {
            startActivity(Intent(requireContext(), EditProfile::class.java))
        }

        changePass.setOnClickListener {
            startActivity(Intent(requireContext(), ChangePass::class.java))
        }

        logoutCard.setOnClickListener {
            sessionManager.logout()
            val intent = Intent(requireContext(), Login::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        updateUI()
    }

    private fun updateUI() {
        tvFullnameProfile.text = sessionManager.getUserName() ?: "User Name"
        tvEmailProfile.text = sessionManager.getUserEmail() ?: "email@example.com"

        val imagePath = sessionManager.getProfileImage()
        if (!imagePath.isNullOrEmpty()) {
            val imgFile = File(imagePath)
            if (imgFile.exists()) {
                val bitmap = BitmapFactory.decodeFile(imgFile.absolutePath)
                ivProfilePicture.setImageBitmap(bitmap)
            } else {
                ivProfilePicture.setImageResource(R.drawable.img_profile)
            }
        } else {
            ivProfilePicture.setImageResource(R.drawable.img_profile)
        }
    }

    companion object {
        @JvmStatic
        fun newInstance() = ProfileFragment()
    }
}