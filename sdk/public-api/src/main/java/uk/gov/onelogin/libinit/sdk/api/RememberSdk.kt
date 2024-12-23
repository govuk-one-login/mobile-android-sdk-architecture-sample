package uk.gov.onelogin.libinit.sdk.api

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import uk.gov.onelogin.libinit.libraries.compose.findActivity
import uk.gov.onelogin.libinit.libraries.network.AuthenticatedHttpClient
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkSingleton
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkComponent
import uk.gov.onelogin.libinit.sdk.internal.createSdkComponent

@Composable
fun rememberSdk(
    sdkSingleton: SdkSingleton,
    authenticatedHttpClient: AuthenticatedHttpClient
): SdkComponent {
    val activity = findActivity()
    return remember {
        createSdkComponent(
            sdkSingleton = sdkSingleton,
            authenticatedHttpClient = authenticatedHttpClient,
            activity = activity
        )
    }
}