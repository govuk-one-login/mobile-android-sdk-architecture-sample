package uk.gov.onelogin.libinit.sdk.api

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import uk.gov.onelogin.libinit.libraries.compose.findActivity
import uk.gov.onelogin.libinit.libraries.network.AuthenticatedHttpClient
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkSingleton
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkGraph
import uk.gov.onelogin.libinit.sdk.internal.createSdkGraph

@Composable
fun rememberSdk(
    sdkSingleton: SdkSingleton,
    authenticatedHttpClient: AuthenticatedHttpClient
): SdkGraph {
    val activity = findActivity()
    return remember {
        createSdkGraph(
            sdkSingleton = sdkSingleton,
            authenticatedHttpClient = authenticatedHttpClient,
            activity = activity
        )
    }
}