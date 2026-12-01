// MARK: - Constants
// Contains the pre-configured IACA (Issuing Authority Certificate Authority) root certificate
// for the Montcliff DMV test issuer (montcliff-dmv.mattrlabs.com).
// This PEM-encoded certificate is used during SDK initialization to automatically trust mDocs
// issued by this test issuer. Users can also add/remove certificates at runtime via the
// Certificate Management screen.
//
// In a production app, you would manage these certificates dynamically rather than hardcoding them.
import Foundation

enum Constants {
    // From iOS Verifier SDK v6.0.0, the SDK connects to a MATTR VII tenant through the SDK Backend. Replace these with
    // your tenant host and the Verifier Application `id` created on that tenant.
    static let tenantHost = URL(string: "https://your-tenant.vii.mattr.global")!
    static let applicationId = "<YOUR_VERIFIER_APPLICATION_ID>"

    static let montcliffPEM =
"""
    MIICrDCCAlGgAwIBAgIKSjpmfhIPwoW9sTAKBggqhkjOPQQDAjAlMQswCQYDVQQG
    EwJBVTEWMBQGA1UEAwwNTW9udGNsaWZmIERNVjAeFw0yNjExMDIwMjA5MDlaFw0z
    NjExMDIwMDAwMDBaMCUxCzAJBgNVBAYTAkFVMRYwFAYDVQQDDA1Nb250Y2xpZmYg
    RE1WMFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEsnFWwSBvzECHvuC+i5fM8VlZ
    +1M9ldwZArRI3ODKCUssaTefIAv5blXJHRnwwh8i3ep+6CqAjP/qiyOBNhO5s6OC
    AWcwggFjMB0GA1UdDgQWBBSTkXMZYizFDgDEzKQvmQf0jjZDRTAOBgNVHQ8BAf8E
    BAMCAQYwEgYDVR0TAQH/BAgwBgEB/wIBADCBgQYDVR0fBHoweDB2oHSgcoZwaHR0
    cHM6Ly9tb250Y2xpZmYtZG12LnZpaS5hdTAxLm1hdHRyLmdsb2JhbC92Mi9jcmVk
    ZW50aWFscy9tb2JpbGUvaWFjYXMvNGQxYzk2ZTEtMzNlZS00MGFlLTlkM2EtMjRl
    ODhlZGVmOWQ0L2NybDAuBgNVHRIEJzAlhiNodHRwczovL21vbnRjbGlmZi1kbXYu
    bWF0dHJsYWJzLmNvbTBqBgkrBgEEAYPgamQEXQxbaHR0cHM6Ly9tb250Y2xpZmYt
    ZG12LnZpaS5hdTAxLm1hdHRyLmdsb2JhbC92Mi9jcmVkZW50aWFscy9tb2JpbGUv
    c3RhdHVzLWxpc3RzL2Rpc3RyaWJ1dGlvbjAKBggqhkjOPQQDAgNJADBGAiEAm9q5
    1w5RITELqSfv/J0/EqtBeH9ThSZfCM5a6moTepECIQCQeeW7nNWYKqguZup5/db+
    MyfKtzltv3Yq6yI0kwRwHw==
"""
}
