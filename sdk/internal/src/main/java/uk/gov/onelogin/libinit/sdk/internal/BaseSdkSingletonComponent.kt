package uk.gov.onelogin.libinit.sdk.internal

import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.SingleIn
import uk.gov.onelogin.libinit.libraries.di.SdkSingletonScope

@SingleIn(SdkSingletonScope::class)
@DependencyGraph(SdkSingletonScope::class)
interface BaseSdkSingletonComponent {

    @DependencyGraph.Factory
    interface Factory {
        fun create(): BaseSdkSingletonComponent
    }

    fun inject(sdkSingletonImpl: SdkSingletonImpl)
}