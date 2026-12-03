# Coordinator verification notes (overrides conflicting claims)

## Play Billing and the INTERNET permission (checked 06:01 IST, 2026-11-18)
Conflict: FC1 correction 3 says "Play Billing adds no INTERNET permission"; RT6 says it does via a dependency.
Checked the real artifacts in the builder's Gradle cache:
- `com.android.billingclient:billing:7.1.1` AAR manifest declares only `com.android.vending.BILLING`.
- Its POM depends on `com.google.android.datatransport:transport-backend-cct` (3.1.8 in cache), whose AAR manifest declares `android.permission.INTERNET` and `android.permission.ACCESS_NETWORK_STATE`.
- Manifest merging therefore adds INTERNET to any app using Play Billing.
**Verdict: RT6 is right; FC1 correction 3 is wrong and must NOT be applied.** A "no INTERNET permission" app can't simply use Play Billing; options are a paid-upfront listing (no IAP), or stripping the permission with `tools:node="remove"` (untested: billing may break or Play may reject). The report should present "works offline, no account, pay once, free export" as the promise, and "no internet permission" only as an optional, untested variant.
