package uk.gov.onelogin.libinit.sdk.internal

import androidx.activity.ComponentActivity
import dev.zacsweers.metro.createGraphFactory
import timber.log.Timber
import uk.gov.onelogin.libinit.libraries.network.AuthenticatedHttpClient
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkGraph
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkSingleton

fun createSdkGraph(
    sdkSingleton: SdkSingleton,
    authenticatedHttpClient: AuthenticatedHttpClient,
    activity: ComponentActivity,
): SdkGraph {
    Timber.d("Creating SDK dependency graph")
    return createGraphFactory<BaseSdkGraph.Factory>().create(
        baseSdkSingletonComponent = sdkSingleton.graph as BaseSdkSingletonGraph,
        activity = activity,
        authenticatedHttpClient = authenticatedHttpClient
    ) as SdkGraph
}
