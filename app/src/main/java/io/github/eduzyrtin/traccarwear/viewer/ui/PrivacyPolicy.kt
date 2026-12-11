package io.github.eduzyrtin.traccarwear.viewer.ui

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.core.net.toUri
import androidx.wear.remote.interactions.RemoteActivityHelper
import io.github.eduzyrtin.traccarwear.viewer.R

const val PRIVACY_POLICY_URL = "https://eduzyrtin.github.io/privacy/traccarwearviewer"

// El reloj no suele tener navegador: la política se abre en el teléfono
fun openPrivacyPolicy(context: Context) {
    val intent = Intent(Intent.ACTION_VIEW, PRIVACY_POLICY_URL.toUri()).addCategory(Intent.CATEGORY_BROWSABLE)
    runCatching { RemoteActivityHelper(context).startRemoteActivity(intent) }
    Toast.makeText(context, R.string.opened_on_phone, Toast.LENGTH_SHORT).show()
}
