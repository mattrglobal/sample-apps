package com.example.holdertutorial

import global.mattr.mobilecredential.holder.dto.MobileCredential

// Credential Update: called after credentials are claimed. The "Update a credential with a
// pre-authorized offer" tutorial on MATTR Learn adds the logic that deletes earlier copies.
suspend fun replaceEarlierCopies(retrievedCredentials: List<MobileCredential>) {
}

// Credential Update: called by the "Check for updates" button. The "Keep credentials current with
// refresh tokens" tutorial on MATTR Learn adds the logic that checks for updates.
suspend fun checkForUpdates(): String {
    return "Checking for updates is not implemented yet."
}
