package uk.gov.onelogin.libinit.sdk.internal

import dev.zacsweers.metro.DependencyGraph
import uk.gov.onelogin.libinit.libraries.di.SdkSingletonScope
import javax.inject.Singleton

@Singleton
@DependencyGraph(SdkSingletonScope::class)
interface BaseSdkSingletonComponent {

    @DependencyGraph.Factory
    interface Factory {
        fun create(): BaseSdkSingletonComponent
    }

    fun inject(sdkSingletonImpl: SdkSingletonImpl)
}