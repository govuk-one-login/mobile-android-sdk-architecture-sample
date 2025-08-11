package uk.gov.onelogin.libinit.sdk.internal

import androidx.activity.ComponentActivity
import dev.zacsweers.metro.createGraphFactory
import timber.log.Timber
import uk.gov.onelogin.libinit.features.cleardata.api.ClearDataComponent
import uk.gov.onelogin.libinit.features.activesession.internalapi.ActiveSessionComponent
import uk.gov.onelogin.libinit.libraries.network.AuthenticatedHttpClient
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkComponent
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkSingleton

fun createSdkComponent(
    sdkSingleton: SdkSingleton,
    authenticatedHttpClient: AuthenticatedHttpClient,
    activity: ComponentActivity,
): SdkComponent {
    Timber.d("Creating library component")
    val component = sdkSingleton.component
    return createGraphFactory<BaseSdkComponent.Factory>().create(
        clearDataComponent = component as ClearDataComponent,
        activeSessionComponent = component as ActiveSessionComponent,
        activity = activity,
        authenticatedHttpClient = authenticatedHttpClient
    ) as SdkComponent
}
