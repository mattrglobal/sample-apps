//
//  StoredCredentialsView.swift
//  iOS Holder Tutorial
//

import MobileCredentialHolderSDK
import SwiftUI

// Lists every credential stored by the SDK, with the identifiers and validity used by the
// Credential Update tutorials on MATTR Learn.
struct StoredCredentialsView: View {
    var viewModel: ViewModel

    var body: some View {
        ScrollView {
            VStack {
                Text("Stored Credentials")
                    .font(.title)
                Button("Check for updates") {
                    Task {
                        await viewModel.checkForUpdates()
                    }
                }
                .buttonStyle(.borderedProminent)
                .padding(.bottom)
                if viewModel.storedCredentials.isEmpty {
                    Text("No credentials stored")
                }
                ForEach(viewModel.storedCredentials, id: \.id) { credential in
                    VStack(alignment: .leading) {
                        DocumentView(viewModel: DocumentViewModel(from: credential))
                        CredentialDetailsView(credential: credential)
                        Button("Delete", role: .destructive) {
                            Task {
                                await viewModel.deleteCredential(id: credential.id)
                            }
                        }
                        .padding(.horizontal)
                    }
                    .padding(.bottom)
                }
            }
        }
        .task {
            await viewModel.loadStoredCredentials()
        }
    }
}

struct CredentialDetailsView: View {
    let credential: MobileCredential

    var body: some View {
        VStack(alignment: .leading, spacing: 4) {
            detail("ID", credential.id)
            detail("Credential reference ID", credential.credentialReferenceId ?? "None")
            detail("Credential bundle ID", credential.credentialBundleId ?? "None")
            detail("Updatable", credential.isUpdatable ? "Yes" : "No")
            detail("Valid from", credential.validityInfo.validFrom.formatted(date: .abbreviated, time: .shortened))
            detail("Valid until", credential.validityInfo.validUntil.formatted(date: .abbreviated, time: .shortened))
        }
        .font(.caption)
        .padding(.horizontal)
    }

    private func detail(_ label: String, _ value: String) -> some View {
        VStack(alignment: .leading) {
            Text(label)
                .fontWeight(.semibold)
            Text(value)
                .textSelection(.enabled)
        }
    }
}
