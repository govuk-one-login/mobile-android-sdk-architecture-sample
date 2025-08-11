package uk.gov.onelogin.libinit.sdk.internal

import androidx.activity.ComponentActivity
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Includes
import dev.zacsweers.metro.Provides
import uk.gov.onelogin.libinit.features.cleardata.api.ClearDataComponent
import uk.gov.onelogin.libinit.features.activesession.internalapi.ActiveSessionComponent
import uk.gov.onelogin.libinit.libraries.di.ActivityScope
import uk.gov.onelogin.libinit.libraries.di.SdkScope
import uk.gov.onelogin.libinit.libraries.network.AuthenticatedHttpClient

@ActivityScope
@DependencyGraph(SdkScope::class, additionalScopes = [
    ClearDataComponent::class,
    ActiveSessionComponent::class,
])
interface BaseSdkComponent {

    @DependencyGraph.Factory
    interface Factory {
        fun create(
            @Includes clearDataComponent: ClearDataComponent,
            @Includes activeSessionComponent: ActiveSessionComponent,
            @Provides activity: ComponentActivity,
            @Provides authenticatedHttpClient: AuthenticatedHttpClient,
        ): BaseSdkComponent
    }
}
