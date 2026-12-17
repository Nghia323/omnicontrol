package com.omnicontrol

import android.content.Context
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.fragment.app.FragmentActivity
import com.omnicontrol.ui.auth.HybridAuthScreen
import com.omnicontrol.ui.pairing.PinPairingScreen
import com.omnicontrol.ui.pairing.QrPairingScreen

enum class AppRoute {
    AUTH,
    QR_PAIRING,
    PIN_PAIRING,
    DASHBOARD
}

class MainActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("omnicontrol_prefs", Context.MODE_PRIVATE)

        setContent {
            MaterialTheme {
                var hasPairedDevice by remember {
                    mutableStateOf(prefs.getBoolean("has_paired_device", false))
                }
                var savedIp by remember {
                    mutableStateOf(prefs.getString("saved_pc_ip", "") ?: "")
                }
                var currentRoute by remember { mutableStateOf(AppRoute.AUTH) }

                when (currentRoute) {
                    AppRoute.AUTH -> {
                        HybridAuthScreen(
                            activity = this@MainActivity,
                            hasPairedDevice = hasPairedDevice,
                            onUnlockSuccess = {
                                currentRoute = AppRoute.DASHBOARD
                            },
                            onOpenQrPairing = {
                                currentRoute = AppRoute.QR_PAIRING
                            },
                            onOpenPinPairing = {
                                currentRoute = AppRoute.PIN_PAIRING
                            }
                        )
                    }

                    AppRoute.QR_PAIRING -> {
                        QrPairingScreen(
                            onQrScanned = { rawPayload ->
                                prefs.edit()
                                    .putBoolean("has_paired_device", true)
                                    .putString("last_qr_payload", rawPayload)
                                    .apply()
                                hasPairedDevice = true
                                currentRoute = AppRoute.DASHBOARD
                            },
                            onBack = { currentRoute = AppRoute.AUTH }
                        )
                    }

                    AppRoute.PIN_PAIRING -> {
                        PinPairingScreen(
                            onConnect = { ip, port, pin ->
                                prefs.edit()
                                    .putBoolean("has_paired_device", true)
                                    .putString("saved_pc_ip", ip)
                                    .putInt("saved_pc_port", port)
                                    .putString("saved_pc_pin", pin)
                                    .apply()
                                savedIp = ip
                                hasPairedDevice = true
                                currentRoute = AppRoute.DASHBOARD
                            },
                            onBack = { currentRoute = AppRoute.AUTH }
                        )
                    }

                    AppRoute.DASHBOARD -> {
                        DashboardPlaceholder(
                            pcIp = savedIp,
                            onDisconnectOrSwitch = {
                                currentRoute = AppRoute.AUTH
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DashboardPlaceholder(
    pcIp: String,
    onDisconnectOrSwitch: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Đã kết nối OmniControl",
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (pcIp.isNotBlank()) "PC: $pcIp" else "Đã ghép nối qua QR",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(24.dp))
            OutlinedButton(onClick = onDisconnectOrSwitch) {
                Text("Quay lại màn hình khóa / Ghép nối khác")
            }
        }
    }
}
