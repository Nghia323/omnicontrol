package com.omnicontrol.ui.pairing

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun PinPairingScreen(
    onConnect: (ipAddress: String, port: Int, pin: String) -> Unit,
    onBack: () -> Unit
) {
    var ipAddress by remember { mutableStateOf("192.168.1.") }
    var portText by remember { mutableStateOf("49152") }
    var pin by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Kết nối IP & PIN",
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Nhập địa chỉ IP nội bộ và mã PIN 6 số hiển thị trên máy tính",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = ipAddress,
                onValueChange = {
                    ipAddress = it.trim()
                    errorMessage = null
                },
                label = { Text("Địa chỉ IP PC (LAN)") },
                placeholder = { Text("192.168.1.100") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = portText,
                onValueChange = {
                    portText = it.filter { ch -> ch.isDigit() }
                    errorMessage = null
                },
                label = { Text("Cổng (Port)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = pin,
                onValueChange = {
                    if (it.length <= 6 && it.all { ch -> ch.isDigit() }) {
                        pin = it
                        errorMessage = null
                    }
                },
                label = { Text("Mã PIN 6 số") },
                placeholder = { Text("123456") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                modifier = Modifier.fillMaxWidth()
            )

            errorMessage?.let { msg ->
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = msg,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val port = portText.toIntOrNull()
                    when {
                        ipAddress.isBlank() || !ipAddress.contains(".") -> {
                            errorMessage = "Địa chỉ IP không hợp lệ."
                        }
                        port == null || port !in 1..65535 -> {
                            errorMessage = "Cổng kết nối phải nằm trong khoảng 1–65535."
                        }
                        pin.length != 6 -> {
                            errorMessage = "Vui lòng nhập đủ 6 chữ số mã PIN."
                        }
                        else -> onConnect(ipAddress, port, pin)
                    }
                },
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Text("Kết nối ngay")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("Quay lại")
            }
        }
    }
}