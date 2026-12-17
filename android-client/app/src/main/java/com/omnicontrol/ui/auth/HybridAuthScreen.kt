package com.omnicontrol.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.fragment.app.FragmentActivity
import com.omnicontrol.core.security.BiometricAuthManager

@Composable
fun HybridAuthScreen(
    activity: FragmentActivity,
    hasPairedDevice: Boolean,
    onUnlockSuccess: () -> Unit,
    onOpenQrPairing: () -> Unit,
    onOpenPinPairing: () -> Unit
) {
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(hasPairedDevice) {
        if (hasPairedDevice && BiometricAuthManager.canAuthenticate(activity)) {
            BiometricAuthManager.authenticate(
                activity = activity,
                onSuccess = onUnlockSuccess,
                onError = { errorMessage = it }
            )
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "OmniControl",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (hasPairedDevice) {
                    "Xác thực sinh trắc học để mở khóa phiên điều khiển"
                } else {
                    "Ghép nối trực tiếp với PC qua mã QR hoặc PIN bảo mật"
                },
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(32.dp))

            if (hasPairedDevice) {
                Button(
                    onClick = {
                        errorMessage = null
                        BiometricAuthManager.authenticate(
                            activity = activity,
                            onSuccess = onUnlockSuccess,
                            onError = { errorMessage = it }
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                ) {
                    Text("Mở khóa bằng Vân tay / FaceID")
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            Button(
                onClick = onOpenQrPairing,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text("Quét mã QR trên PC (LAN / P2P)")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onOpenPinPairing,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text("Nhập IP & mã PIN thủ công")
            }

            errorMessage?.let { msg ->
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = msg,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
