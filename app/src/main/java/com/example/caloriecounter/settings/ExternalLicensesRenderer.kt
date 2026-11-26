package com.example.caloriecounter.settings

import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.caloriecounter.R
import com.example.caloriecounter.ui.openExternalLink
import com.google.android.material.button.MaterialButton

class ExternalLicensesRenderer(
    private val activity: AppCompatActivity,
    private val pageText: (String, Float, Boolean) -> TextView,
    private val styledButton: (String, Boolean) -> MaterialButton
) {
    fun render(container: LinearLayout, onBack: () -> Unit) {
        container.addView(styledButton(activity.getString(R.string.settings_back), false).apply {
            setIconResource(R.drawable.ic_arrow_back_24)
            iconGravity = MaterialButton.ICON_GRAVITY_TEXT_START
            iconPadding = 8.dp()
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                40.dp()
            ).apply { bottomMargin = 8.dp() }
            setOnClickListener { onBack() }
        })

        val content = LinearLayout(activity).apply {
            orientation = LinearLayout.VERTICAL
        }
        val scrollView = ScrollView(activity).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
            addView(content)
        }
        container.addView(scrollView)

        content.addView(pageText(
            activity.getString(R.string.external_licenses_scope),
            14f,
            false
        ).apply { setPadding(0, 0, 0, 12.dp()) })

        addLicense(
            content,
            activity.getString(R.string.external_licenses_apache_components),
            "https://www.apache.org/licenses/LICENSE-2.0"
        )
        addLicense(
            content,
            activity.getString(R.string.external_licenses_epl_components),
            "https://www.eclipse.org/legal/epl-v10.html"
        )
        addLicense(
            content,
            activity.getString(R.string.external_licenses_json_component),
            "https://github.com/stleary/JSON-java/blob/master/LICENSE"
        )
        addLicense(
            content,
            activity.getString(R.string.external_licenses_osm_component),
            "https://www.openstreetmap.org/copyright"
        )
    }

    private fun addLicense(content: LinearLayout, description: String, url: String) {
        content.addView(pageText(description, 15f, true).apply {
            setPadding(0, 8.dp(), 0, 4.dp())
        })
        content.addView(styledButton(activity.getString(R.string.external_licenses_open_link), false).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                40.dp()
            ).apply { bottomMargin = 4.dp() }
            setOnClickListener { openExternalLink(activity, url) }
        })
    }

    private fun Int.dp(): Int = (this * activity.resources.displayMetrics.density).toInt()
}
