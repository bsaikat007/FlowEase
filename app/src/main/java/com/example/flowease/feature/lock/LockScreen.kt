package com.example.flowease.feature.lock

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.fragment.app.FragmentActivity

@Composable
fun LockScreen(
    onUnlockSuccess: () -> Unit
) {
    val context = LocalContext.current
    var errorMsg by remember { mutableStateOf<String?>(null) }

    fun triggerAuth() {
        if (context is FragmentActivity) {
            val helper = BiometricHelper(context)
            helper.authenticate(
                onSuccess = onUnlockSuccess,
                onError = { errorMsg = it }
            )
        }
    }

    // Trigger on mount
    LaunchedEffect(Unit) {
        triggerAuth()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.Lock,
            contentDescription = "Locked",
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text("FlowEase is Locked", style = MaterialTheme.typography.titleLarge)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(onClick = { triggerAuth() }) {
            Text("Unlock")
        }

        errorMsg?.let {
            Spacer(modifier = Modifier.height(16.dp))
            Text(it, color = MaterialTheme.colorScheme.error)
        }
    }
}
