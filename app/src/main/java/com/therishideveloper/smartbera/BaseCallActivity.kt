package com.therishideveloper.smartbera

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

open class BaseCallActivity : AppCompatActivity() {

    private var pendingPhoneNumber: String = ""

    private val callPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted && pendingPhoneNumber.isNotEmpty()) {
                launchCallIntent(pendingPhoneNumber)
            }
        }

    protected fun callPhoneNumber(phoneNumber: String) {
        pendingPhoneNumber = phoneNumber
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CALL_PHONE
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            launchCallIntent(phoneNumber)
        } else {
            callPermissionLauncher.launch(Manifest.permission.CALL_PHONE)
        }
    }

    private fun launchCallIntent(phoneNumber: String) {
        try {
            val callIntent = Intent(Intent.ACTION_CALL).apply {
                data = Uri.parse("tel:$phoneNumber")
            }
            startActivity(callIntent)
        } catch (ex: Exception) {
            ex.printStackTrace()
        }
    }
}
