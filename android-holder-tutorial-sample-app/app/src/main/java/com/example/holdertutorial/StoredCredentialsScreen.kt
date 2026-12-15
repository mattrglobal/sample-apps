package com.example.holdertutorial

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import global.mattr.mobilecredential.holder.MobileCredentialHolder
import global.mattr.mobilecredential.holder.dto.MobileCredential
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// Lists every credential stored by the SDK, with the identifiers and validity used by the
// Credential Update tutorials on MATTR Learn.
@Composable
fun StoredCredentialsScreen() {
    val coroutineScope = rememberCoroutineScope()
    var credentials by remember { mutableStateOf(emptyList<MobileCredential>()) }
    var updateCheckMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) { credentials = loadStoredCredentials() }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Stored Credentials", style = MaterialTheme.typography.titleLarge)
        Button(
            onClick = {
                coroutineScope.launch {
                    updateCheckMessage = checkForUpdates()
                    credentials = loadStoredCredentials()
                }
            },
            Modifier.fillMaxWidth()
        ) { Text("Check for updates") }

        if (credentials.isEmpty()) Text("No credentials stored")

        LazyColumn(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(credentials, key = { it.id }) { credential ->
                Card(Modifier.fillMaxWidth()) {
                    Document(
                        credential.docType,
                        credential.claims.mapValues { (_, claims) ->
                            claims.map { (name, value) -> "$name: ${value.toUiString()}" }.toSet()
                        }
                    )
                    CredentialDetails(credential)
                    OutlinedButton(
                        onClick = {
                            coroutineScope.launch {
                                deleteStoredCredential(credential.id)
                                credentials = loadStoredCredentials()
                            }
                        },
                        Modifier.padding(12.dp)
                    ) { Text("Delete") }
                }
            }
        }
    }

    updateCheckMessage?.let { message ->
        AlertDialog(
            onDismissRequest = { updateCheckMessage = null },
            confirmButton = { TextButton(onClick = { updateCheckMessage = null }) { Text("OK") } },
            title = { Text("Credential update") },
            text = { Text(message) }
        )
    }
}

@Composable
fun CredentialDetails(credential: MobileCredential) {
    Column(Modifier.padding(horizontal = 12.dp)) {
        listOf(
            "ID" to credential.id,
            "Credential reference ID" to (credential.credentialReferenceId ?: "None"),
            "Credential bundle ID" to (credential.credentialBundleId ?: "None"),
            "Updatable" to if (credential.isUpdatable) "Yes" else "No",
            "Valid from" to credential.validityInfo.validFrom.toString(),
            "Valid until" to credential.validityInfo.validUntil.toString(),
        ).forEach { (label, value) ->
            Text(label, style = MaterialTheme.typography.labelMedium)
            Text(value, style = MaterialTheme.typography.bodySmall)
        }
    }
}

// getCredentials returns metadata only, so read each credential to display its claims
private suspend fun loadStoredCredentials(): List<MobileCredential> = withContext(Dispatchers.IO) {
    try {
        val holder = MobileCredentialHolder.getInstance()
        holder.getCredentials().mapNotNull { metadata ->
            runCatching { holder.getCredential(metadata.id, fetchUpdatedStatusList = false) }.getOrNull()
        }
    } catch (e: Exception) {
        Log.e("StoredCredentials", "Failed to load stored credentials", e)
        emptyList()
    }
}

private suspend fun deleteStoredCredential(id: String) = withContext(Dispatchers.IO) {
    try {
        MobileCredentialHolder.getInstance().deleteCredential(id)
    } catch (e: Exception) {
        Log.e("StoredCredentials", "Failed to delete credential", e)
    }
}
