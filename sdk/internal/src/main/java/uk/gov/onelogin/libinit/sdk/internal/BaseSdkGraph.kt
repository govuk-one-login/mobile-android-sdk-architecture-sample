package uk.gov.onelogin.libinit.sdk.internal

import androidx.activity.ComponentActivity
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Includes
import dev.zacsweers.metro.Provides
import uk.gov.onelogin.libinit.libraries.di.ActivityScope
import uk.gov.onelogin.libinit.libraries.di.SdkScope
import uk.gov.onelogin.libinit.libraries.network.AuthenticatedHttpClient

@ActivityScope
@DependencyGraph(SdkScope::class)
interface BaseSdkGraph: ViewModelGraph.Factory {

    @DependencyGraph.Factory
    interface Factory {
        fun create(
            @Includes baseSdkSingletonComponent: BaseSdkSingletonGraph,
            @Provides activity: ComponentActivity,
            @Provides authenticatedHttpClient: AuthenticatedHttpClient,
        ): BaseSdkGraph
    }
}
