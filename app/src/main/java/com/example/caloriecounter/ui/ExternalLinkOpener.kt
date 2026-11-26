package com.example.caloriecounter.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.caloriecounter.R

fun openExternalLink(activity: AppCompatActivity, url: String) {
    try {
        activity.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(activity, R.string.external_link_unavailable, Toast.LENGTH_LONG).show()
    }
}
